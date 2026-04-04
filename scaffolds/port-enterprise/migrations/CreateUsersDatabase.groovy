import spaceport.bridge.Migration
import spaceport.Spaceport
import spaceport.computer.memory.physical.ViewDocument

class CreateUsersDatabase extends Migration {

    void run() {
        Spaceport.main_memory_core.createDatabaseIfNotExists('{{database_name}}-users')

        ViewDocument.get('views', '{{database_name}}-users').setViewIfNeeded('all_users', '''
            function(doc) {
                if (doc.fields && doc.fields.username) {
                    emit(doc.fields.username, null);
                }
            }
        ''')

        println "Users database and views created"
    }
}
