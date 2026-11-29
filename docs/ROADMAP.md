# ROADMAP

Status legend:

- `new`
- `spec`
- `plan`
- `tasks`
- `implement`
- `review`
- `done`

| ID     | Name                                      | Objective                                                                                                      | Status    | Finished |
| ------ | ----------------------------------------- | -------------------------------------------------------------------------------------------------------------- | --------- | -------- |
| EPIC0  | First product epic                        | Establish the project constitution, initial specs, architecture, roadmap, and SDD execution foundation.       | review    |          |
| EPIC1  | Foundations, CI/CD and Walking Skeleton   | Deliver a 60 FPS executable skeleton with a movable mech, strict MVC structure, passing CI tests, and UML.     | new       |          |
| EPIC2  | Core combat and wave system               | Add automatic shooting, pursuing enemies, collisions, and game-over behavior.                                  | new       |          |
| EPIC3  | Visual identity, UI/FXML and base art     | Add the FXML main menu and the first AI-generated sprites ready for view integration. This epic may run in parallel. | new |          |
| EPIC4  | Basic mechanics and initial map           | Add reactor heat via State and an interactive initial map.                                                     | new       |          |
| EPIC5  | In-game progression and tactical HUD      | Add level progression, FXML upgrade cards, and a real-time tactical HUD.                                      | new       |          |
| EPIC6  | Gameplay variety                          | Add selectable mechas via Factory, audio and particles via Observer, more maps, upgrades, and chassis.         | new       |          |
| EPIC7  | Roguelike expansion                       | Extend the core gameplay with roguelike mechanics, more enemies, mechas, maps, and progression features.      | new       |          |

## Notes

- `EPIC0` is the default epic for each SDD project needed to start normal SDD.
- Each epic should live in `specs/EPICX/` with its own focused docs.
- `EPIC0` ships scaffolded and starts in `implement`.
- Keep roadmap entries short and actionable.
- EPIC3 is a parallel visual/UI epic that does not block EPIC1 or EPIC2.
- EPIC7 is reserved for future roguelike and core gameplay expansion after
  the earlier epics are defined and prioritized.

