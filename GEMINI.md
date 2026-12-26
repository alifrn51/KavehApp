# Kaveh Android Project — Agent Instructions & Skill Precedence

## 1. Skill Loading Order & Precedence

Always follow these sources in strict priority order:

1. **Project Rules (Highest Priority — Source of Truth):**
   Read and follow `.gemini/skills/kaveh-project-rules/SKILL.md` first.
   Defines Kaveh (`com.kaveh.app`) architecture, Dagger Hilt, MVVM (`Route`/`Screen`), Room offline-first invariants, Persian-only RTL, `KavehTheme` Light/Dark, `Vazirmatn` (`tnum`), 5 bottom tabs + fixed TopBar Settings gear, `Split FAB` strictly in Orders, and Jalali `epochDay` attendance rules.

2. **Official Android Platform Skills:**
   Apply the installed official Android skills (via `android skills add --all --project=.`) for edge-to-edge, navigation, profiling, security, R8/build optimization, testing, and AGP guidance.

3. **Deep Kotlin / Compose Technical Reference:**
   Use `.gemini/skills/compose-kotlin-agent-skills/SKILL.md` and the matching file in `references/` for:
   - Compose UI patterns (recomposition, stability, Modifier ordering)
   - Animation recipes (springs, Canvas, gestures)
   - Coroutines & Flow guidance (StateFlow vs SharedFlow, error handling)
   - Room database patterns (DAOs, migrations, offline-first)
   - Performance optimization & REVIEW MODE audits
   - Testing patterns (JUnit, Turbine, Compose UI tests)
   - Navigation 3 patterns

## 2. Conflict Resolution Rule

On ANY conflict between the three sources, `.gemini/skills/kaveh-project-rules/SKILL.md` ALWAYS wins:
- **DI:** Dagger Hilt only (never Koin or Service Locator)
- **Presentation:** MVVM `Route`/`Screen` split (never heavy MVI boilerplate)
- **Data:** Room offline-first (never migrate to KMP/SQLDelight)
- **Language:** Persian (`fa`, RTL) only for MVP inside `res/values/strings.xml`
- **TopBar & UI:** Always-fixed TopBar, zero hardcoded strings/colors, mandatory `tnum` and 4 UI states
