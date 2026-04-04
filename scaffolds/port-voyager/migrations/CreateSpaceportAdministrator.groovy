import spaceport.bridge.Migration
import spaceport.Spaceport
import spaceport.personnel.ClientDocument

class CreateSpaceportAdministrator extends Migration {

    void run() {
        Spaceport.main_memory_core.createDatabaseIfNotExists('{{database_name}}')

        if (!ClientDocument.exists('administrator', '{{database_name}}')) {
            def admin = ClientDocument.getNew('{{database_name}}')
            admin._id = 'administrator'
            admin.fields.username = 'admin'
            admin.fields.role = 'administrator'
            admin.setPassword('changeme')
            admin.save()
            println "Created administrator account (username: admin, password: changeme)"
            println "IMPORTANT: Change the default password after first login"
        } else {
            println "Administrator account already exists, skipping"
        }
    }
}
