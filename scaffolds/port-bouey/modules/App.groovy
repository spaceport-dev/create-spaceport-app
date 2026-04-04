import spaceport.Spaceport
import spaceport.computer.alerts.Alert
import spaceport.computer.alerts.results.HttpResult
import spaceport.computer.alerts.results.Result

class App {

    @Alert('on initialized')
    static _init(Result r) {
        Spaceport.main_memory_core.createDatabaseIfNotExists('{{database_name}}')
        println "{{project_name}} initialized"
    }

    @Alert('on / hit')
    static _root(HttpResult r) {
        r.writeToClient([status: 'ok', app: '{{project_name}}'])
    }

    // Add your API routes below:

    // @Alert('on /api/example GET')
    // static _exampleGet(HttpResult r) {
    //     r.writeToClient([message: 'hello from {{project_name}}'])
    // }

    // @Alert('on /api/example POST')
    // static _examplePost(HttpResult r) {
    //     def payload = r.context.data
    //     r.writeToClient([received: payload])
    // }
}
