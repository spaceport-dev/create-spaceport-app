import spaceport.computer.alerts.Alert
import spaceport.computer.alerts.results.HttpResult
import spaceport.personnel.Client
import spaceport.personnel.ClientDocument

class Auth {

    static Closure userAuthPlug = { HttpResult r ->
        if (!r.context.client?.document) {
            def returnUrl = r.context.target ?: '/app'
            r.setRedirectUrl("/auth/login.html?return=${returnUrl}")
            return false
        }
        return true
    }

    static Closure adminAuthPlug = { HttpResult r ->
        if (!r.context.client?.document || !r.context.client.document.hasPermission('administrator')) {
            r.setRedirectUrl('/admin/login.html')
            return false
        }
        return true
    }

    // --- User auth routes ---

    @Alert('on /auth/login.html hit')
    static _userLoginPage(HttpResult r) {
        App.launchpad.assemble(['auth/login.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /auth/login.html POST')
    static _userLoginPost(HttpResult r) {
        def username = r.context.data.username?.toString()?.clean()
        def password = r.context.data.password?.toString()
        def client = Client.getAuthenticatedClient(username, password)
        if (client) {
            client.attachCookie(r.context.cookies.'spaceport-uuid')
            def returnUrl = r.context.data.return ?: '/app'
            r.setRedirectUrl(returnUrl)
        } else {
            App.launchpad.assemble(['auth/login.ghtml'], [error: 'Invalid credentials']).launch(r, 'wrapper.ghtml')
        }
    }

    @Alert('on /auth/register.html hit')
    static _registerPage(HttpResult r) {
        App.launchpad.assemble(['auth/register.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /auth/register.html POST')
    static _registerPost(HttpResult r) {
        def username = r.context.data.username?.toString()?.clean()
        def password = r.context.data.password?.toString()
        def email = r.context.data.email?.toString()?.clean()

        def user = ClientDocument.createNewClientDocument(username, password)
        if (!user) {
            App.launchpad.assemble(['auth/register.ghtml'], [error: 'Username already taken']).launch(r, 'wrapper.ghtml')
            return
        }

        user.fields.email = email
        user.fields.role = 'user'
        user.save()

        // Log the new user in
        def client = Client.getAuthenticatedClient(username, password)
        if (client) {
            client.attachCookie(r.context.cookies.'spaceport-uuid')
        }
        r.setRedirectUrl('/app')
    }

    @Alert('on /logout hit')
    static _logout(HttpResult r) {
        def client = r.context.client
        if (client?.authenticated) {
            client.removeCookie(r.context.cookies.'spaceport-uuid')
        }
        r.setRedirectUrl('/')
    }

    // --- Admin auth routes ---

    @Alert('on /admin/login.html hit')
    static _adminLoginPage(HttpResult r) {
        App.launchpad.assemble(['admin/login.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /admin/login.html POST')
    static _adminLoginPost(HttpResult r) {
        def username = r.context.data.username?.toString()?.clean()
        def password = r.context.data.password?.toString()
        def client = Client.getAuthenticatedClient(username, password)
        if (client && client.document?.hasPermission('administrator')) {
            client.attachCookie(r.context.cookies.'spaceport-uuid')
            r.setRedirectUrl('/admin')
        } else {
            App.launchpad.assemble(['admin/login.ghtml'], [error: 'Invalid credentials']).launch(r, 'wrapper.ghtml')
        }
    }

    // --- Protected route gates ---

    @Alert(value = '~on /app/(.*) hit', priority = 50)
    static _appGate(HttpResult r) {
        r.authorize(userAuthPlug)
    }

    @Alert(value = '~on /admin/(.*) hit', priority = 50)
    static _adminGate(HttpResult r) {
        if (r.context.target == '/admin/login.html') return
        r.authorize(adminAuthPlug)
    }
}
