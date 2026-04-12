import spaceport.Spaceport
import spaceport.bridge.Command
import spaceport.computer.memory.physical.ViewDocument

Command.with {

    printBox("""
    This migration registers the 'all_users' view in the 'users' database
    for the admin user management panel.

    Note: The 'users' database itself is created automatically by Spaceport.
    """)

    // Register a view for listing all users in the admin panel
    ViewDocument.get('views', 'users').setViewIfNeeded('all_users', '''
        function(doc) {
            if (doc.fields && doc.fields.username) {
                emit(doc.fields.username, {
                    email: doc.fields.email || null,
                    role:  doc.fields.role  || null
                });
            }
        }
    ''')

    success("User views registered.")
}
