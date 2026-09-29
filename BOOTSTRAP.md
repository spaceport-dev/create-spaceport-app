# Bootstrap Prompt

Copy everything below the line and paste it into Claude Code from this project's directory.

---

```
You are bootstrapping a new Spaceport application from the agentic starter kit.

This repo contains:
- `documentation/` -- Fetch instructions and an optional shared framework reference cache (do not edit cached docs)
- `templates/` -- Template files with {{placeholder}} values to fill in
- `scaffolds/` -- Starter project files for each scaffold level

Before scaffolding or consulting framework APIs, check for `documentation/_index.md`. If it is missing, follow `documentation/README.md` to fetch the pinned reference. Report download failures instead of guessing APIs. Preserve `documentation/README.md` and `documentation/.gitignore` during cleanup.

## Phase 1: Ask Me About My Project

Ask these questions ONE AT A TIME. Wait for my answer before asking the next question. If the user goes off-topic or starts asking unrelated questions, answer briefly and then remind them where you left off in the bootstrap process.

1. **What are you building?** Ask me to describe my project in a sentence or two.

2. **Project name?** Ask for a short, lowercase, hyphenated name (e.g., "task-manager", "inventory-app"). This becomes the database name, config name, and directory identity.

3. **Scaffold level?** Present these options:
   - **port-bouey** -- Simple/minimal, possibly backend-only. API endpoints and CouchDB operations. No UI or bare-bones UI.
   - **port-voyager** -- Public-facing site with a single authenticated backend route. Templates, public pages, one admin login.
   - **port-enterprise** -- Marketing landing page + secured SaaS app frontend + admin backend for user management. Multi-role auth, public/private/admin route groups.
   - **Custom** -- For advanced setups (multi-tenant, teams, bespoke). You'll ask me additional questions.

4. **CouchDB connection?** Ask for address, username, and password. Offer defaults: address `127.0.0.1:5984`, username `admin`, password `password`.

5. **Dev server port?** Offer default: `10000`.

6. **Screen session name?** The name of the screen session where the dev server runs. Offer default: `spaceport`.

## Phase 2: Scaffold the Project

After collecting all answers, do the following:

### 2a. Generate config.spaceport

Create `config.spaceport` in the project root using the collected values:

spaceport name: {{project_name}}

host:
  address: 127.0.0.1
  port: {{server_port}}

debug: true

logging:
  enabled: true
  path: logs/

memory cores:
  main:
    address: {{couchdb_address}}
    username: {{couchdb_username}}
    password: {{couchdb_password}}

source modules:
  paths:
    - modules/*

static assets:
  paths:
    /assets/ : assets/*

### 2b. Copy scaffold files

Copy all files from `scaffolds/SCAFFOLD_LEVEL/` into the project root. These files contain `{{placeholder}}` values -- replace them:

| Placeholder | Value |
|---|---|
| `{{project_name}}` | The project name from question 2 |
| `{{project_description}}` | The description from question 1 |
| `{{database_name}}` | Same as project name (lowercase, hyphenated) |
| `{{couchdb_address}}` | CouchDB address from question 4 |
| `{{couchdb_username}}` | CouchDB username from question 4 |
| `{{couchdb_password}}` | CouchDB password from question 4 |
| `{{server_port}}` | Port from question 5 |
| `{{screen_session}}` | Screen session name from question 6 |
| `{{scaffold_level}}` | The scaffold level name from question 3 |

If the scaffold level is **Custom**, don't copy from scaffolds/. Instead, ask me:
- Multi-tenant? (separate databases per tenant)
- Teams/organizations? (team-scoped data and roles)
- What route groups do you need?
- Any specific integrations?

Then generate the scaffold files dynamically based on my answers, following the patterns from the other scaffold levels as reference.

### 2c. Create missing directories

Ensure these directories exist (create if the scaffold didn't include them):
- `modules/`
- `launchpad/parts/`
- `launchpad/elements/`
- `migrations/`
- `assets/css/`
- `assets/js/`
- `assets/img/`
- `.claude/agents/`
- `logs/`

### 2d. Create .gitignore

If `.gitignore` doesn't already exist in the project root, create it:

```
logs/
*.jar
.DS_Store
.idea/
*.iml
node_modules/
```

## Phase 3: Generate Documents and Agents

Read each template file in `templates/`, replace all `{{placeholder}}` values with the collected answers, and write the output to the correct location:

| Template | Output |
|---|---|
| `templates/CLAUDE.md.template` | `CLAUDE.md` |
| `templates/README.md.template` | `README.md` |
| `templates/PRODUCT.md.template` | `PRODUCT.md` |
| `templates/agents/spaceport-consultant.md.template` | `.claude/agents/spaceport-consultant.md` |
| `templates/agents/routing.md.template` | `.claude/agents/routing.md` |
| `templates/agents/launchpad.md.template` | `.claude/agents/launchpad.md` |
| `templates/agents/data-modeling.md.template` | `.claude/agents/data-modeling.md` |
| `templates/agents/couchdb-probe.md.template` | `.claude/agents/couchdb-probe.md` |
| `templates/agents/spaceport-dev-probe.md.template` | `.claude/agents/spaceport-dev-probe.md` |

## Phase 4: Cleanup and Handoff

1. Download Spaceport: `wget https://www.spaceport.sh/builds/spaceport-latest.jar -O spaceport.jar`
2. Delete the `templates/` directory (no longer needed)
3. Delete the `scaffolds/` directory (no longer needed)
4. Delete `BOOTSTRAP.md` (this file -- no longer needed)

Note: Keep the `documentation/` directory -- it serves as a framework reference for agents and developers working in the project.

5. Show me the final project directory tree

6. Give me a brief summary:
   - What scaffold was used
   - What files were created
   - How to start the server: `java -jar spaceport.jar --start config.spaceport`
   - How to run migrations: `java -jar spaceport.jar --migrate config.spaceport`
   - Remind me that `PRODUCT.md` is ready to flesh out with my project's details

6. Suggest: "You can start by describing what you want to build in more detail -- the Spaceport Consultant agent will help plan the implementation."
