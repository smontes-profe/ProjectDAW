# EPIC1 Tasks

## Status

`closed`

## US1 - Playable executable skeleton

- [x] [T1] Prepare the JavaFX application entry point and game window.
- [x] [T2] Implement the mech movement model in framework-independent Java and add focused model unit tests. **Depends on:** T5.
- [x] [T3] Implement the Canvas view and 60 FPS-targeted render loop with a geometric mech. **Depends on:** T1, T2.
- [x] [T4] Implement keyboard controls and integrate movement within the playable area. **Depends on:** T2, T3.
- [x] [T9] Complete the professional README and document the Windows launch workflow with `launch.bat`.
- [x] [T10] Support simultaneous keyboard inputs and allow diagonal mecha movement. **Depends on:** T4.

## US2 - Automated quality foundation

- [>] [T5] Configure JUnit 5 and AssertJ, and add a GitHub Actions workflow to run tests for relevant changes and pull requests to `master`.
- [>] [T6] Configure JaCoCo to enforce at least 80% coverage for `model`. **Depends on:** T2, T5.
- [>] [T7] Configure Checkstyle as an automated quality check and include it in the pull-request workflow. **Depends on:** T5.

## US3 - Traceable architecture

- [x] [T8] Create Mermaid diagrams under `docs/` for the executable skeleton, MVC boundaries, and primary model-view communication. **Depends on:** T1, T2, T3, T4.

## Validation Note

Tests and quality checks must be executed and approved by a human before the epic is considered complete.
US2 review was reopened after CI reported Checkstyle violations; the corrected
build requires human validation.
