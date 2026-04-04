import spaceport.computer.alerts.Alert
import spaceport.computer.alerts.results.HttpResult
import spaceport.computer.memory.physical.View

class Admin {

    @Alert('on /admin hit')
    static _adminRoot(HttpResult r) {
        r.setRedirectUrl('/admin/overview.html')
    }

    @Alert('on /admin/overview.html hit')
    static _overview(HttpResult r) {
        App.launchpad.assemble(['admin/overview.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /admin/users.html hit')
    static _users(HttpResult r) {
        App.launchpad.assemble(['admin/users.ghtml']).launch(r, 'wrapper.ghtml')
    }
}
