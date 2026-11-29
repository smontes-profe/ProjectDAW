# ProjectDAW

[![Java 21](https://img.shields.io/badge/Java-21_LTS-orange.svg)](https://openjdk.org/projects/jdk/21/)
[![JavaFX](https://img.shields.io/badge/JavaFX-21.0.2-blue.svg)](https://openjfx.io/)
[![Maven](https://img.shields.io/badge/Maven-Enabled-red.svg)](https://maven.apache.org/)
[![CI](https://github.com/smontes-profe/ProjectDAW/actions/workflows/ci.yml/badge.svg)](https://github.com/smontes-profe/ProjectDAW/actions/workflows/ci.yml)

**Project D.A.W.** (Defense & Assault Walker) is a Java desktop mecha
bullet-heaven/roguelite reference project for first-year DAW students.

The current EPIC1 walking skeleton starts a 800 x 600 JavaFX window, renders a
geometric mecha on a Canvas, and accepts keyboard movement. The implementation
follows a strict Model-View-Controller architecture and keeps the `model`
package independent from JavaFX.

## Features

- JavaFX desktop application.
- 800 x 600 playable window.
- Geometric mecha placeholder.
- Java 21 model with boundary-aware movement.
- Arrow-key and WASD controls.
- JavaFX `AnimationTimer` targeting 60 FPS.
- JUnit 5 and AssertJ unit tests.
- JaCoCo model coverage requirement of at least 80%.
- Checkstyle and Maven quality validation.
- GitHub Actions continuous integration.

## Requirements

- Java 21 LTS.
- Maven.
- Windows, for the included `launch.bat` launcher.

## Launch the Game

From Windows, run the launcher from the repository root:

```bat
launch.bat
```

The launcher executes:

```bat
mvn javafx:run
```

You can also launch it directly from a terminal:

```bat
mvn javafx:run
```

Use the arrow keys or `W`, `A`, `S`, and `D` to move the mecha.

## Quality and Tests

Run the complete Maven verification:

```bat
mvn verify
```

This executes JUnit 5 tests, JaCoCo's model coverage check, and Checkstyle.

Test and validation execution requires human review and approval.

## Project Structure

```text
src/
  main/java/projectdaw/
    ProjectDawApplication.java
    model/
    view/
  test/java/projectdaw/
docs/
specs/
.github/workflows/
launch.bat
pom.xml
```

## Documentation

- [Roadmap](docs/ROADMAP.md)
- [Architecture](docs/ARCHITECTURE.md)
- [EPIC1 specification](specs/EPIC1/EPIC1.md)
- [EPIC1 plan](specs/EPIC1/PLAN.md)
- [EPIC1 tasks](specs/EPIC1/TASKS.md)
