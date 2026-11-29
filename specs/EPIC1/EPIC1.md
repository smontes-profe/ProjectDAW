# EPIC1 - Foundations, CI/CD and Walking Skeleton

## Status

`closed`

## Objective

Deliver a basic executable JavaFX application that starts, renders a mecha
placeholder at 60 FPS, accepts keyboard movement, follows a strict MVC
structure, and establishes automated build and quality validation.

## User Stories

### US1 - Playable executable skeleton

As a student or player, I want to start the game and move a square mecha across
a Canvas at 60 FPS, so I can verify that the executable and real-time render
loop work.

**Acceptance criteria**

- The application starts on the supported desktop environments.
- A square or geometric primitive represents the mecha.
- Keyboard input moves the mecha within the playable area.
- The render loop targets 60 FPS.
- The implementation uses MVC separation.
- The `model` package remains framework-independent Java and does not import
  `javafx.*`.

### US2 - Automated quality foundation

As a developer or PM, I want every relevant change to run tests and quality
checks in GitHub Actions, so I can detect regressions before merging.

**Acceptance criteria**

- GitHub Actions executes JUnit 5 and AssertJ tests.
- JaCoCo is configured for the `model` package with an 80% minimum threshold.
- Checkstyle is executed as a quality check.
- The CI configuration validates the protected-branch workflow.
- Tests and validation are only considered complete after human execution and
  approval, as agents cannot run or approve project tests.

### US3 - Traceable architecture

As a student or maintainer, I want synchronized UML/Mermaid diagrams for the
initial skeleton, so I can study the MVC and model-view interactions.

**Acceptance criteria**

- The initial architecture is represented by Mermaid diagrams under `docs/`.
- Diagrams describe the executable skeleton, MVC boundaries, and primary
  model-view communication.
- Structural changes to the model update the relevant diagrams.

## Non-Goals

- Enemies or enemy waves.
- Automatic or manual shooting.
- FXML menus.
- Interactive or final maps.
- Audio.
- Persistence or JSON saves.
- Final art and generated sprites.
- In-game progression or upgrade cards.
- HUD or status panels.
- Multiple mechas or factory-based selection.

## Dependencies

- Java 21 LTS.
- JavaFX.
- GitHub Actions.
- JUnit 5, AssertJ, JaCoCo, and Checkstyle.
- Human-controlled Git operations.
