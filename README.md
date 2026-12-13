# Shared element transitions that move the element between containers don't work with predictive back
This repository contains an example app with a shared element transition between two fragments. The image moves to a different position in a different container on the destination fragment. When you start a predictive back gesture the image doesn't follow the gesture. It stays where it is until you let go and only then moves back.

## Steps to recreate the problem
1. Tap the image. It moves to its new position on the next screen.
2. Start a predictive back gesture, hold it partway, then let go to complete the back.

The image doesn't move while you drag. It only moves back after you let go.
