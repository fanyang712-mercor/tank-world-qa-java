# Test Summary

## What this project validates
- score increments by fixed value
- health decreases and never goes below zero
- destroyed player triggers game over state
- walls block movement and bullets
- spawn positions remain inside arena boundaries

## Notes for interviews
This project intentionally separates the game implementation from the QA automation repo. That mirrors real teams where the test suite and the product code are often maintained separately but validated together in CI.
