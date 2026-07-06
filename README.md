# BlockDemo 

A simple open-source, ANDROID ONLY, app to block YouTube Shorts and Instagram Reels :)

## Description

BlockDemo block addictive short-form video content using Android Accessibility Services. When a Reel or Short is detected, the app automatically triggers a back command to exit the player.

## How it Works?

This app monitors the screen content using a custom Accessibility Service. It scans for specific UI IDs associated with short-form video players 
(e.g., `reel_recycler` on YouTube and `clips_viewer_view_pager` on Instagram). When detected, it enforces a global back action

## Installation and Configuration

To use the blocker:

1.  **Download the APK** from the 'Releases' section.
2.  **Allow installation** from unknown sources.
3.  **Launch the app** and grant the mandatory **Accessibility Service** permission via the Settings button.
4.  Use the **switches** in the main screen to enable or disable blocking for each platform.

## Useful informations

The code itself works nicely. But if you notice it stopped working it's probably because you're on a device like Xiaomi that always blocks apps that are using accessibility rights, so you're forced to always re activate it. 
It's kinda annoying but i can't do anything about that :( 
