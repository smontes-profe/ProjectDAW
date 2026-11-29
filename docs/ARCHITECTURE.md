# Architecture

## Purpose

Rogue D.A.W. is a Java desktop mecha bullet-heaven/roguelite built as a
reference project for first-year DAW students. The architecture makes model,
view, collaboration, testing, automation, and delivery concepts visible in a
single maintainable system.

## Technology Stack

- Java 21 LTS.
- JavaFX.
- FXML and CSS for menus, selection screens, HUD, and upgrade cards.
- A dedicated JavaFX Canvas for the 60 FPS real-time render loop.
- JUnit 5 and AssertJ for unit tests.
- JaCoCo for model coverage, with an 80% minimum.
- Checkstyle for code quality.
- GitHub Actions for continuous integration.
- `jpackage` for native installable releases.
- Local JSON persistence for records or unlocks.

Unity, Unreal, LibGDX, online services, and external rigid-body physics engines
are outside the architecture.

## Core Design

- Strict Model-View-Controller separation.
- The `model` package contains 100% Java logic and must not import `javafx.*`.
- The model does not depend on resolution, sound, or keyboard input.
- The view uses FXML/CSS and the Canvas placeholder-first strategy.
- Observer coordinates event-driven communication.
- State represents reactor heat behavior.
- Strategy represents automatic targeting behavior.
- Factory assembles mecha configurations.
- Object Pool manages projectile reuse.
- Collisions use efficient AABB or circle geometry implemented in the model.
- Markdown and Mermaid are the documentation formats.
- Specs are separated by epic and functionality.
- Docs are the source of truth.
- Verification happens in the implementation workflow.
- Git operations are restricted to human developers.
- AI agents may edit project files and create tests, but humans execute tests
  and validate results.

## EPIC1 Walking Skeleton

The initial executable is a 800 x 600 JavaFX application. The application
creates a framework-independent `Mecha` model, binds its position to a Canvas
view, and starts an `AnimationTimer` that targets 60 FPS.

```mermaid
flowchart TD
    MAIN[ProjectDawApplication main] --> STAGE[JavaFX Stage]
    STAGE --> SCENE[800 x 600 Scene]
    SCENE --> VIEW[MechaView]
    VIEW --> CANVAS[JavaFX Canvas]
    VIEW --> TIMER[AnimationTimer]
    MODEL[Mecha] --> VIEW
    MODEL -->|clamped position| CANVAS
```

### MVC Boundaries

```mermaid
flowchart LR
    subgraph MODEL["Model"]
        MECHA[Mecha]
    end

    subgraph VIEW["View"]
        MECHAVIEW[MechaView]
        CANVAS[Canvas]
    end

    subgraph CONTROLLER["Controller/Application"]
        APP[ProjectDawApplication]
    end

    APP -->|creates| MECHA
    APP -->|creates| MECHAVIEW
    APP -->|keyboard events| MECHA
    MECHA -->|position| MECHAVIEW
    MECHAVIEW --> CANVAS
```

### Keyboard and Rendering Flow

```mermaid
sequenceDiagram
    participant User
    participant Scene
    participant App as ProjectDawApplication
    participant Mecha
    participant View as MechaView

    User->>Scene: Arrow or WASD key
    Scene->>App: KeyCode
    App->>Mecha: move(deltaX, deltaY)
    Mecha->>Mecha: clamp position
    Mecha-->>View: getX(), getY()
    View->>View: render 40 x 40 square
```

## Repository Layers

- `AGENTS.md`: constitution and navigation rules for agents.
- `docs/`: architecture and roadmap.
- `specs/`: project-wide specs plus per-epic specs, plans, and tasks.
- `skills/`: optional reusable agent helpers, kept small.
- MCP integrations: optional tools for external systems.

## Workflow Model

```mermaid
flowchart LR
  A[Spec] --> B[Plan]
  B[Plan] --> C[Tasks]
  C[Tasks] --> D[Implement]
  D[Implement] --> E[Review]
  E[Review] --> F[Update docs]
  F[Update docs] --> A
```

### Phase Contract

- `Spec`: define the problem, the goal, and the user stories.
- `Plan`: order the user stories and record delivery decisions.
- `Tasks`: split each user story into small, trackable tasks.
- `Implement`: build the smallest useful change and verify it as you go.
- `Review`: check the result against the docs and close the epic when it is ready.

Each phase leaves enough context for the next one to continue without guessing.

## Governance

- Developers own Git flow and release decisions.
- Agents can assist with planning, implementation, verification, and review.
- Any meaningful scope or behavior change must be reflected in docs first.
