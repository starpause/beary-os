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

## Interface proposals

- Show quota status on the home screen. Test whether it competes with Beary Gal for attention.
- Present agent status and selectable replies as cards. Compare a layer over the existing terminal with a replacement terminal app. Decide how to handle free-form input and unfamiliar prompts.

## Assumptions to test

- A1. A still pose can convey companionship without movement. Compare silent grayscale sketches at actual size and ask what Beary Gal seems to be doing.
- A2. The [first test phone](Q0.md) can run the inherited binary. Check its ABI and API against [lab constraints](L0.md).
- A3. The existing terminal can support the agent workflow behind a different interface. Walk through login, prompt, cancellation and return with two different CLIs before promising parity.
- A4. Agents expose enough usage and reset data to schedule work. Compare reported limits with observed availability. Distinguish unknown usage from zero remaining quota.

See [open questions](Q0.md) and [one proposed experiment](D1.md).
