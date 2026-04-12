# Spaceport Agentic

Bootstrap a new Spaceport project with AI-assisted development tooling.

## What You Get

- A scaffolded Spaceport project tailored to your needs
- Six Claude Code subagents that understand Spaceport's APIs, your database, and your dev server
- Full framework documentation available locally for agent reference
- Three living documents: `CLAUDE.md` (AI guide), `README.md` (project overview), `PRODUCT.md` (product spec)

## Prerequisites

- [Claude Code](https://claude.ai/claude-code) installed
- [CouchDB](https://couchdb.apache.org/) running locally (default: `127.0.0.1:5984`, user `admin`, password `password`)
- Java 11+ (for running Spaceport)
- `spaceport.jar` downloaded separately

## Quick Start

1. Clone this repo:
   ```bash
   git clone https://github.com/spaceport-dev/create-spaceport-app my-project
   cd my-project
   ```

2. Open Claude Code in the project directory

3. Paste the contents of `BOOTSTRAP.md` into Claude Code

4. Answer the questions -- your project will be scaffolded automatically

## Scaffold Levels

| Level | Description |
|---|---|
| **port-bouey** | Minimal/backend-only. API endpoints, CouchDB operations, no UI. |
| **port-voyager** | Public-facing site with a single authenticated backend route. |
| **port-enterprise** | Marketing lander + SaaS app frontend + admin backend. |
| **Custom** | Multi-tenant, teams, bespoke -- additional questions tailor the scaffold. |

## What Happens During Bootstrap

The bootstrap prompt asks about your project, then:
- Scaffolds project files based on your chosen level
- Generates `config.spaceport` with your environment settings
- Creates `CLAUDE.md`, `README.md`, and `PRODUCT.md` tailored to your project
- Installs six subagents in `.claude/agents/` configured for your setup
- Cleans up bootstrap files (templates/, scaffolds/, BOOTSTRAP.md)

After bootstrap, this repo IS your project.

## The Six Agents

| Agent | Type | Purpose |
|---|---|---|
| Spaceport Consultant | Advisory | Framework authority -- validates code and plans against documentation |
| Routing | Advisory | `@Alert` patterns, route creation, middleware |
| Launchpad | Advisory | `.ghtml` templates, server elements, transmissions |
| Data Modeling | Advisory | Documents, migrations, CouchDB views |
| CouchDB Probe | Operational | Direct HTTP calls to verify database state |
| Spaceport Dev Probe | Operational | Screen session access to dev server logs |

## Learn More

- [Spaceport Documentation](https://spaceport.dev) (also available locally in `documentation/` after clone)
