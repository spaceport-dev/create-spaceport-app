import spaceport.Spaceport
import spaceport.bridge.Command
import spaceport.personnel.ClientDocument

Command.with {

    printBox("""
    This migration will create a Spaceport administrator
    in the 'users' database, or promote an existing user.
    """)

    // Ensure the 'users' database exists — migrations run before the app
    // initializes, so ClientRegistry may not have created it yet.
    Spaceport.main_memory_core.createDatabaseIfNotExists('users')

    def username = promptInput('Enter a new username (default: administrator)')
    if (!username) username = 'administrator'

    // Check if the user already exists
    def existing = ClientDocument.getClientDocument(username)
    if (existing) {
        if (existing.hasPermission('administrator')) {
            success("User ${username} already exists and is already an administrator.")
            return
        }

        error("User already exists. Promote instead?")
        def promote = promptInput('Promote user to administrator? (y/(n))')

        if (promote == 'y' || promote == 'Y') {
            existing.addPermission('administrator')
            existing.save()
            success("User ${username} promoted to administrator.")
            return
        } else {
            error("User already exists. Exiting.")
            return
        }
    }

    // Prompt for password
    def password = ''
    while (!password) {
        password = promptInput('Enter a new password')
        if (password != promptInput('Re-enter password to confirm')) {
            error('Passwords do not match. Please try again.')
            password = ''
        }
    }

    // Create the administrator
    def user = ClientDocument.createNewClientDocument(username, password)
    if (user) {
        user.addPermission('administrator')
        user.fields.role = 'administrator'
        user.save()
        success("Created new administrator: ${username}")
    } else {
        error("Failed to create administrator.")
    }
}
