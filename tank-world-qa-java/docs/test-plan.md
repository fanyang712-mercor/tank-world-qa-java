# Test Plan

## Objective
Validate the most important gameplay rules in Tank World so that core behavior remains stable after code changes.

## Scope
- score calculation
- damage and health tracking
- game state transitions
- collision rules
- spawn coordinate validation

## Test Types
- automated unit/regression tests in Java
- manual smoke tests for gameplay flow
- exploratory testing for movement and feel

## Risks
- UI behavior in Godot may diverge from core logic if not kept aligned
- collision edge cases near obstacle corners may still require manual testing
