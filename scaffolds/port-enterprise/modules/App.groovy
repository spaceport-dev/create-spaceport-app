import spaceport.Spaceport
import spaceport.computer.alerts.Alert
import spaceport.computer.alerts.results.HttpResult
import spaceport.computer.alerts.results.Result
import spaceport.launchpad.Launchpad

class App {

    static Launchpad launchpad = new Launchpad()

    @Alert('on initialized')
    static _init(Result r) {
        Spaceport.main_memory_core.createDatabaseIfNotExists('{{database_name}}')
        Spaceport.main_memory_core.createDatabaseIfNotExists('{{database_name}}-users')
        println "{{project_name}} initialized"
    }

    @Alert('on / hit')
    static _root(HttpResult r) {
        r.setRedirectUrl('/index.html')
    }

    @Alert('on /index.html hit')
    static _index(HttpResult r) {
        launchpad.assemble(['public/index.ghtml']).launch(r, 'wrapper.ghtml')
    }

    @Alert('on /features hit')
    static _features(HttpResult r) {
        launchpad.assemble(['public/features.ghtml']).launch(r, 'wrapper.ghtml')
    }
}
