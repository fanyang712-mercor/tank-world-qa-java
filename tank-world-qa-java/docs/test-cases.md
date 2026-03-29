# Test Cases

| Test Case ID | Scenario | Preconditions | Test Steps | Expected Result | Priority |
|---|---|---|---|---|---|
| TC-001 | Start game from menu | App launched | Click Start Game | Main gameplay scene loads | High |
| TC-002 | Player takes damage | Game started | Enemy bullet hits player | HP decreases by 1 | High |
| TC-003 | Enemy destroyed updates score | Game started | Shoot enemy until HP reaches 0 | Score increases by 100 | High |
| TC-004 | Bullet hits wall | Game started | Fire at obstacle | Bullet disappears | High |
| TC-005 | Player blocked by wall | Game started | Move into obstacle | Player cannot pass through wall | High |
| TC-006 | Game over state | Player HP low | Take final hit | Game over panel appears | High |
| TC-007 | Restart after game over | Game over shown | Press R | Scene reloads | Medium |
| TC-008 | Return to menu | Game over shown | Press Esc | Menu scene loads | Medium |
