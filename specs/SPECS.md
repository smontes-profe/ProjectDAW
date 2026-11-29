# Project Specs

## What We Are Building

Rogue D.A.W. is a bullet-heaven/roguelite tactical mecha game in Java.
The game targets desktop Windows, Linux, and macOS, and provides short
single-player survival sessions against enemy waves with strategic weapon and
heat management.

## Why

In the first year of DAW, students often learn version control, CI/CD, UML,
unit testing, object-oriented programming, design patterns, and MVC through
isolated exercises disconnected from a real project workflow.

Rogue D.A.W. is a reference project that makes those concepts visible in a
complete, maintainable, and automatable game. It helps students understand
decoupling, architecture, collaboration, and project maintenance through a
playable result.

Primary users are first-year DAW students. The secondary audience includes
teachers and AI agents that use the repository specifications as a technical
contract. The final user is a desktop player seeking fast arcade action.

## How

Use Java 21 LTS and JavaFX.

- FXML and CSS provide menus, chassis selection, the tactical HUD, and upgrade
  cards.
- A dedicated Canvas render loop targets 60 FPS for real-time gameplay.
- The `model` package uses strict MVC separation, is 100% Java, and never
  imports `javafx.*` or depends on screen resolution, sound, or keyboard input.
- The project applies MVC, events/Observer, State for reactor heat, Strategy for
  automatic aiming, Factory for mecha assembly, and Object Pool for projectiles.

Development follows an Agile SDD workflow with documentation, specifications,
epics, user stories, and tasks in Markdown and their corresponding traceability
in GitHub Projects.

GitHub workflows use:

- Gitflow with protected `master` and `dev` branches.
- Issues, feature branches, and Conventional Commits.
- GitHub Actions running JUnit 5 and AssertJ tests, JaCoCo coverage with a
  minimum of 80% in the `model` package, and Checkstyle.
- `jpackage` for native installable releases. GitHub Releases retain only the
  `latest-release` archive to reduce repository storage.

## Non-Goals

- Network multiplayer, servers, sockets, or online synchronization.
- Unity, Unreal, LibGDX, or other heavy game engines.
- Complex external rigid-body physics; collisions use AABB or circle geometry
  implemented in the model.
- External 3D engines.
- Microtransactions, user analytics, telemetry, or cloud saves.
- Cloud persistence. Persistence is limited to a simple local JSON format for
  records or unlocks.

## Operating Principles

- **Strict model decoupling:** the model is framework-independent Java and must
  not import JavaFX or know about presentation or input details.
- **Docs-as-Code:** structural model changes must update the Mermaid diagrams
  under `docs/`.
- **Verifiable quality:** Pull Requests to `master` must pass unit tests in a
  headless environment and meet the required coverage threshold.
- **Placeholder first:** implement and validate mechanics with Canvas primitives
  before integrating final art.
- **Didactic traceability:** Issues solve concrete problems, commits follow
  Conventional Commits, and code prioritizes clarity and readability.
- **Agile increments:** deliver a small playable skeleton first and iterate
  with mechanics, enemies, features, and final art.
- **Git access:** only humans read or manipulate Git. AI agents may modify
  project files but must ask a human to perform Git operations or repository
  queries.
- **Human validation:** AI agents may create and inspect tests and quality
  checks, but only humans execute and approve test/validation results.

