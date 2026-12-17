# BearyOS interface guide | Phase 0 proposal

## Actions

| Role | Treatment | Examples |
|---|---|---|
| Primary | One filled cocoa button for the next step, with an explicit verb and target | Use Codex, Set up an agent, Build an app |
| Secondary | Quiet outlined alternative or selection row. Pair selected color with a check mark. | Customize BearyOS, Lora, Gaegu |
| Tertiary | Centered plain text beside related actions. No underline or border. Separate two adjacent actions with a short vertical rule. | Setup help and Skip for now, Maybe later |
| Home shortcuts | Icon and label together. A soft highlight on hover or press. | Apps, Workshop |

Maintain visible keyboard focus. Keep a generous touch area even for short labels. Test at least 48 dp square on Android, with spacing between targets. On ink, use solid black and white contrast for meaning. For sensitive approvals, show the scope and original choices. Never preselect permission to proceed.

## Typography

Use the selected family throughout BearyOS, including the picker dialog, settings paths, buttons, prompts and status labels. The two type specimens are the exception. Each font name always demonstrates its own family. Choose regular for reading and bold for emphasis. Size for comparable apparent height and measure wrapping with the actual face. Use monospace for terminal output, commands, code, literal paths and identifiers someone needs to copy. Keep ordinary navigation such as BearyOS Settings → Appearance in the chosen face. Use a fallback for missing glyphs. Reserve a separate sans-serif style for specific legibility problems demonstrated by testing.

The study includes unmodified Lora and Gaegu regular and bold TTF pairs with their [Lora](Lora-OFL.txt) and [Gaegu](Gaegu-OFL.txt) licenses. For native work package these same pairs and license notices in the app asset pipeline. Check [the raster loader](../../../engine/raster.c), text measurement, reload, fallback and the separate mono face. The current Android build has no BearyOS font integration.

## First agent

- Inventory the shared terminal tools and available launchers in the active installation. Prefer an explicitly saved provider, then a valid last-used provider, then the sole installed agent. If several are present with no preference, ask the user to choose. Agent presence and authentication are separate states.
- The [installed example](connect.png) models the owner's last-used AGY. The [empty example](empty.png) starts with Set up an agent. All three providers have equal placement. Add another agent explains the manual route. Omit unsupported providers until a path exists.
- A JS prototype inside the current Berrry host can use its terminal environment. Separate sessions can share tools. A distinct Android package has its own [sandbox](https://source.android.com/docs/security/app-sandbox). Do not assume access to another installation's binaries or credentials. The inherited paths also contain com.vibe.os. Review them before changing package identity.
- Use one required outcome question. Offer examples, likes, dislikes and a sketch in one collapsed section. Ask before sending private material or querying a store. The demo keeps the image local and temporary.

## From brief to build

Proposed on-phone ICM sequence under [D2](../../records/D2.md). Save the approved goal, optional references and observable outcome in an app-specific workspace. Plan a small change, check each step, keep revision and test evidence, then show the result for acceptance. Use deterministic commands when possible. A provider may still process requests remotely. The [walkthrough](index.html#pixel) stops at the brief.

## Reading a brief

Use bold labels, regular answers and vertical space. Keep outcomes, permissions and pending questions full contrast. On LCD a slightly muted color can distinguish optional hints, provided they remain readable. Use black on white for meaningful ink text. No additional italic or light faces are needed for this pass.

Give the optional references row a disclosure triangle, a bold action and a quieter optional label. Reveal removal only when a photo is present. The browser uses a temporary object URL. Selecting a file does not send it to a model or save it in the brief on disk. For native work keep media app-private and separate from Git. Show the destination provider and attachment before sending, and allow a text-only path.

[Codex CLI](https://learn.chatgpt.com/docs/codex/cli) documents --image for files. [Antigravity CLI](https://antigravity.google/docs/cheatsheet/) documents clipboard image paste. Verify each Android build and terminal separately with a nonsensitive fixture. Avoid assuming a file path in ordinary text transmits an image.

## Finding help

Keep Tutorial in Apps, pinned until explicit completion. Skipping agent setup is independent of tutorial completion. When Workshop has no connection, make agent setup the direct primary action. Never require the tutorial first. Show an existing installation when available. Keep Tutorial available for later review.

## Pixel review · 2026-12-17

Keep Gaegu and Lora. Avoid contractions in authored interface copy and rephrase awkward possessives when possible. Preserve user input verbatim. Use hover decoration only on devices with hover support.

Label the back arrow with the previous step. Android Back follows that same route after the keyboard closes. Keep the selected agent when returning to Choose. After a successful connection return to Workshop instead of replaying authentication. Home and Skip remain explicit exits.
