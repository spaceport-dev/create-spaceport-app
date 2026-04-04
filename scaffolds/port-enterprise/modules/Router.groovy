import spaceport.computer.alerts.Alert
import spaceport.computer.alerts.results.HttpResult

class Router {

    @Alert(value = 'on page hit', priority = 100)
    static _securityHeaders(HttpResult r) {
        r.addResponseHeader('X-Frame-Options', 'DENY')
        r.addResponseHeader('X-Content-Type-Options', 'nosniff')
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
