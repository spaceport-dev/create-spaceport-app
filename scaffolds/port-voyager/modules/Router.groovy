import spaceport.computer.alerts.Alert
import spaceport.computer.alerts.results.HttpResult
import spaceport.personnel.Client

class Router {

    static Closure administratorAuthPlug = { HttpResult r ->
        if (!r.context.client?.document) {
            def returnUrl = r.context.target ?: '/'
            r.setRedirectUrl("/login.html?return=${returnUrl}")
            return false
        }
        return true
    }

    @Alert(value = 'on page hit', priority = 100)
    static _securityHeaders(HttpResult r) {
        r.addResponseHeader('X-Frame-Options', 'DENY')
        r.addResponseHeader('X-Content-Type-Options', 'nosniff')
    }

    @Alert('on /login.html hit')
    static _loginPage(HttpResult r) {
        App.launchpad.assemble(['login.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /login.html POST')
    static _loginPost(HttpResult r) {
        def username = r.context.data.username?.toString()?.clean()
        def password = r.context.data.password?.toString()
        def client = Client.getAuthenticatedClient(username, password)
        if (client) {
            client.attachCookie(r.context.cookies.'spaceport-uuid')
            def returnUrl = r.context.data.return ?: '/'
            r.setRedirectUrl(returnUrl)
        } else {
            App.launchpad.assemble(['login.ghtml'], [error: 'Invalid credentials']).launch(r, 'wrapper.ghtml')
        }
    }

    @Alert('on /logout hit')
    static _logout(HttpResult r) {
        def client = r.context.client
        if (client?.authenticated) {
            client.removeCookie(r.context.cookies.'spaceport-uuid')
        }
        r.setRedirectUrl('/')
    }

    @Alert('on /error/4XX hit')
    static _error4xx(HttpResult r) {
        App.launchpad.assemble(['error-pages/4XX.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /error/5XX hit')
    static _error5xx(HttpResult r) {
        App.launchpad.assemble(['error-pages/5XX.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /favicon.ico hit')
    static _favicon(HttpResult r) {
        r.setStatus(204)
    }
}
