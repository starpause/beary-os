# Proposed working agreement

Use an ICM record library. The unit of work is a question or change that someone can review independently. The library sits under icm-workspace/ so the parent's instructions, docs and source layout stay intact. For this reason entry is explicit from the checkout. No migration or generated index is needed for this small shelf.

## From intent to evidence

1. Read [the current milestone](records/P0.md) and the relevant [intent](records/VISION.md). Record unknowns as questions. Preserve the original question when answered and link its disposition.
2. Follow the [record contract](records/CONTEXT.md) for each decision. Only the product owner can accept a proposal or change a requirement. Record who agreed, when, why and the rejected alternative. For a reversal add a new record and cross-link the superseded one.
3. Before implementation agree on observable outcomes and scope. Use a focused branch such as codex/D1-ambient. Include requirement and decision IDs in commits. Link code paths, revision and validation back into the record in a follow-up commit. Keep secrets, user data and raw sessions out of evidence.
4. At handoff update the milestone with the next action and blockers. Find open work with `git grep -n '^status: ' -- icm-workspace/records`. Review history with `git log --follow -p -- icm-workspace/records/VISION.md`. Human review checks meaning and links before closing.

## Commit messages

Keep each commit independently reviewable. Use a short imperative subject that names the change. In the body explain why it matters, what changed and any limits a reviewer should know. Cite applicable requirement and decision IDs. State which checks ran and what remains untested. For a pure rename, identify the old and new paths and verify content stayed identical.

Before pushing, review the outgoing history with `git log --reverse --format=full origin/main..HEAD` and inspect each diff with `git show SHA`. A reviewer should be able to follow the decisions without chat history.

## Selective upstream updates

Keep [the original baseline](records/L0.md) immutable. From a clean checkout fetch with `git fetch upstream main`, record FETCH_HEAD as a full SHA and inspect `git log --oneline BASE..FETCH_HEAD` and `git diff --stat BASE FETCH_HEAD` with BASE set to that baseline. Check prior picks in records and Git history. Review prerequisites, licenses, security and UI coupling. On a dedicated integration branch cherry-pick approved independent commits with `git cherry-pick -x SHA` in dependency order. Abort on unresolved conflicts. For mixed changes propose a scoped port with attribution. Record source and resulting SHAs, skipped dependencies, conflicts and regression results. Recheck ambient entry, Back, terminal and Rescue before merging. Keep branding and UI commits separate from portable fixes.
