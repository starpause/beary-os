---
status: captured
---
# Product intent | pocket muse charm

Source is the founder's Phase 0 brief and [discovery answers](Q0.md), 2026-12-17. These requirements describe direction. Compatibility and acceptance thresholds remain open.

## Confirmed

- R1. BearyOS is an independent Berrry OS fork. At rest Beary Gal is hanging out, looking chill. Carrying the device should feel like having a little companion nearby.
- R2. Aim for a cozy, hand-drawn watercolor look that remains beautiful on grayscale e-ink.
- R3. Give discarded hardware another use. Start with an old Android phone. Keep e-ink viable through Berrry.
- R4. Aim to work with any terminal agent, including OpenAI, Anthropic, Google and Grok. No vendor should define the experience.
- R5. Reimagine the interface and interaction model freely, retaining useful underlying capabilities. A full UI rewrite is allowed. Its extent is undecided.
- R6. Keep requirements, decisions, progress and reproducible evidence in Git. Preserve upstream instructions, source structure and selective updates. Phase 0 ends at agreement before application changes.
- R7. Replace the Android launcher so the phone feels like a dedicated companion. Keep native Android apps reachable. A quick visit should support weather, timers, launching either kind of app, checking work and answering a waiting agent.
- R8. Resolve a request in order. Try an existing Berrry app, then search installed Android apps, then research Play Store candidates. If research is needed, show the owner the options and ask. Make **Create app** (Berrry) primary and **Install Android app** secondary. Retain useful findings as design references for a later build.
- R9. Make ongoing agent work a core feature. Maintain a backlog of apps and coordinate installed agents to use available hourly, weekly and monthly quotas for useful work before they reset. Let the owner inspect progress and respond to requests for input.
- R10. Apply ICM to each requested app. Capture intent, clarify gaps, agree on acceptance criteria and keep decisions and validation with the build.
- R11. Let [unattended app builds](D2.md) run tests, commit locally, switch providers when quota runs out and pick up the next ready item. Different agents can own successive ICM steps.
- R12. Maintain a list of all available models and their strengths. Match each step to a suitable model or run a deterministic procedure without one. See [proposed quota selection](D2.md).
- R13. Beary Gal communicates primarily through expression and movement. She feels soft, calm and comforting. She has an ambitious younger sister’s eagerness and a doting mother’s instinct to care for people. She wants to be counted on. She embodies the active agent and manages subagents when present. She has no independent daily agenda by default. Her usual work is helping prioritize and build the owner's app list.
- R14. Active conversation and understanding user intent always come first, then due reminders and recurring jobs, then background builds. Preserve progress for resumption. Concurrent agents may keep working if they do not compromise responsiveness.
- R15. Keep home mostly artwork with controls revealed on demand. The scene responds to time, weather and location. Use animation on capable displays and a readable still per state on e-ink. Day and night scenes work on both display types. Make pending input obvious even with controls hidden.
- R16. Support typing and voice input. Allow direct interaction with Beary Gal. Reserve rubbing or petting as an Easter egg. Tap to type, hold to talk and tap a waiting question to respond. See [D3](D3.md).
- R17. Start with terminal agents running on the phone. Guide the owner through connecting one early in onboarding. Remote agents can come later. Calls and messaging are low priority for a secondary device.
- R18. Give the owner control over sensitive access and ask about secrets. Request Android permissions when needed and present agent approval options through the friendly terminal UI. Respect normal screen timeout on battery. Support extended ambient display while plugged in for debugging. Battery optimization is secondary.

## Interface proposals

- [Review pose variations and pending counts](D5.md) and compare local solar timing with always-dark styling.
- Bundle Beary Gal with the OS and keep optional characters in separate versioned repositories for customization, sharing and backup. Review rights before distribution.
- Show quota status on the home screen. Test whether it competes with Beary Gal for attention.
- Present agent status and selectable replies as cards. Compare a layer over the existing terminal with a replacement terminal app. Decide how to handle free-form input and unfamiliar prompts.

## Assumptions to test

- A1. A still pose can convey companionship without movement. Compare silent grayscale sketches at actual size and ask what Beary Gal seems to be doing.
- A2. The [first test phone](Q0.md) can run the inherited binary. Check its ABI and API against [lab constraints](L0.md).
- A3. The existing terminal can support the agent workflow behind a different interface. Walk through login, prompt, cancellation and return with two different CLIs before promising parity.
- A4. Agents expose enough usage and reset data to schedule work. Compare reported limits with observed availability. Distinguish unknown usage from zero remaining quota.

See [open questions](Q0.md) and [one proposed experiment](D1.md).
