---

## name: kaveh-project-rules description: Authoritative architecture, domain-invariant, UI/UX, Compose performance, and workflow rules for the Kaveh (کاوه) offline-first Android accounting app for metal sheet bending, cutting, and punching workshops (com.kaveh.app). Enforces Dagger Hilt, MVVM Route/Screen, Room @Transaction integrity, Persian-only RTL, Vazirmatn tnum typography, Kaveh Steel Blue Light/Dark design tokens, Jalali timezone-safe calendars, and mandatory UI states.

# Kaveh (`com.kaveh.app`) — Project Rules & Architecture Contract

This document is the single source of truth for designing, implementing, refactoring, and reviewing code in the **کاوه (Kaveh)** offline-first Android application for metal sheet bending (خم‌کاری), cutting (برش‌کاری), and punching (پانچ) workshops.

---

## 0. Precedence & Collaboration Rules

### Ask Before Assuming

* Stop and ask the user **before** proceeding whenever a requirement is ambiguous, incomplete, or introduces architectural trade-offs.
* Require explicit user confirmation before any major change to:
  * Room database schema, entity fields, indices, or migrations
  * Core financial, inventory, offsetting payment, or payroll business logic
  * Navigation graph, tab order, or locked route structure
  * Design system palette, typography, or core component contracts
* Never fabricate workshop rules, pricing formulas, tax rates, or employee wage defaults.

### Skill Precedence & Coexistence

This skill coexists with `.gemini/skills/compose-kotlin-agent-skills/SKILL.md`. On **any** conflict between generic guidelines and Kaveh rules, **`kaveh-project-rules/SKILL.md` ALWAYS wins**:

| Topic | Kaveh Project Rules (Winner) | Overridden Generic Alternative |
| :--- | :--- | :--- |
| Dependency Injection | **Dagger Hilt** (`@HiltAndroidApp`, `@HiltViewModel`) | Koin or manual Service Locator |
| Presentation Pattern | **MVVM `Route` / stateless `Screen`** with `StateFlow` | Strict MVI reducers / heavy intent buses |
| Persistence | **Room offline-first** with `@Transaction` | KMP / SQLDelight |
| Localization & Layout | **Persian-only (`fa`, RTL)** | Bilingual or multi-locale copy matrices |
| Calendar | **Jalali (Persian) calendar**, Saturday–Friday week | Gregorian / Sunday–Saturday defaults |

---

## 1. Dependency Injection: Dagger Hilt (Strict Mandate)

* Use **Dagger Hilt** exclusively across all layers. **Koin, Kodein, and manual Service Locators are strictly forbidden.**
* Required annotations:
  * `@HiltAndroidApp` on the `Application` subclass (`KavehApplication`).
  * `@AndroidEntryPoint` on `MainActivity` and any Android entry point.
  * `@HiltViewModel` + `@Inject constructor(...)` on every ViewModel.
  * `hiltViewModel()` inside navigation destination `Route` composables (never pass `ViewModel` instances down to child composables).
* Inject coroutine dispatchers via Hilt qualifiers — **never** hardcode `Dispatchers.IO` or `Dispatchers.Default` inside repositories, calculators, or ViewModels:
  * `@IoDispatcher` for Room queries, DataStore, and file/backup I/O.
  * `@DefaultDispatcher` for pure CPU-bound calculations (inventory reconciliation, payroll totals, report aggregation).
* Keep Hilt bindings cleanly grouped under `di/` (`DatabaseModule`, `RepositoryModule`, `DispatcherModule`, `DataStoreModule`).

---

## 2. Feature-First Modular Package Structure (`com.kaveh.app`)

Organize source files strictly under `com.kaveh.app`:

### Mandatory Declaration Rule: One Primary Declaration per File
* **Strict mandate:** Exactly **one primary Class, Interface, Enum, Entity, DAO, UseCase, or Repository Implementation per file**.
* Never bundle multiple domain models, entities, DAOs, or repository interfaces/implementations into a single Kotlin file.
* Each file name must match its primary declaration name (e.g., `CustomerModel.kt`, `CustomerEntity.kt`, `CustomerDao.kt`, `CustomerRepository.kt`, `CustomerRepositoryImpl.kt`).

```text
com.kaveh.app/
├── KavehApplication.kt
├── MainActivity.kt
├── di/
│   ├── DatabaseModule.kt
│   ├── DataStoreModule.kt
│   ├── DispatcherModule.kt
│   └── RepositoryModule.kt
├── core/
│   └── util/                 # Formatting, Jalali date helpers, Result/AppError wrappers
├── domain/
│   ├── model/                # Pure Kotlin immutable domain models & enums
│   ├── repository/           # Repository interfaces (returning Flow<T> / suspend Result<T>)
│   ├── calculator/           # Pure Kotlin math engines (Inventory, Invoice, Offset, Payroll)
│   └── usecase/
│       └── <feature>/        # VerbNounUseCase classes (order, inventory, voucher, invoice, finance, worker, settings)
├── data/
│   ├── local/                # Room database, DAOs, Entities, TypeConverters, migrations
│   ├── datastore/            # Preferences DataStore (theme, backup prefs, defaults)
│   └── repository/           # Concrete repository implementations + Entity↔Domain mappers
└── presentation/
    ├── common/
    │   └── extensions/       # Compose/UI helpers (e.g., tnum, Persian digit/currency formatting)
    ├── designsystem/
    │   ├── theme/            # Color, ExtendedColors, LocalKavehColors, Type (Vazirmatn), Theme
    │   └── components/       # Stateless reusable Kaveh* UI wrappers
    ├── navigation/           # Locked NavHost, typed routes, bottom bar definition
    └── feature/
        └── <feature>/        # <Feature>Route, <Feature>Screen, <Feature>ViewModel, <Feature>UiState, sub-components
```

---

## 3. Pure Kotlin Domain Layer & UseCase-Driven Logic

* Everything under `domain/**` must be **pure Kotlin**:
  * **Zero** `android.*`, `androidx.compose.*`, `androidx.room.*`, or `dagger.hilt.android.*` imports (standard `javax.inject.Inject` is permitted for UseCases/calculators).
* Every business operation lives in a dedicated UseCase named **`Verb+Noun+UseCase`** (e.g., `CreateOrderUseCase`, `ConvertRawSheetUseCase`, `IssueDeliveryVoucherUseCase`, `RecordOffsetPaymentUseCase`, `CalculateMonthlyPayrollUseCase`).
* **ViewModels inject UseCases only** — ViewModels must **never** inject or call `Repository`, `DAO`, or `DataStore` classes directly.
* Pure calculations (sheet weight/area conversion, 3-stage inventory balance check, invoice totals, 3-way offsetting impact, daily/monthly wage totals) belong in `domain/calculator/**` so they are trivially unit-testable with zero Android dependencies.

---

## 4. Kaveh Domain Invariants (Strict Financial & Inventory Integrity)

These invariants are non-negotiable. Every UseCase, Room transaction, and calculator must enforce them:

### 4.1 3-Stage Customer Inventory + Process Loss Balance

Every sheet conversion for a customer must strictly satisfy conservation of material:

```text
RAW_SHEET = FINISHED_GOOD + REUSABLE_SCRAP + PROCESS_LOSS
```

* Validate balances inside pure domain calculators **before** committing.
* **Never allow negative inventory stock** for any customer, material spec, thickness, or stage (`RAW_SHEET`, `FINISHED_GOOD`, `REUSABLE_SCRAP`). Reject invalid deductions with a typed domain error.

### 4.2 Immutable Financial & Inventory Records + Reversal Only

* **Never hard-delete** orders, delivery vouchers, invoices, ledger entries, or payments.
* Govern lifecycle strictly through explicit statuses:
  * `DRAFT`
  * `CONFIRMED`
  * `DELIVERED`
  * `CANCELLED`
* To undo or correct a confirmed financial or inventory transaction, append a **reversal ledger entry** referencing the original record ID and mark the original status as `CANCELLED` where appropriate. Preserve the full audit trail.

### 4.3 Strict Voucher vs. Invoice Separation

* **`DeliveryVoucher` (حواله خروج / رسید تحویل):** Operational copy for warehouse and driver. Contains **ZERO** prices, wages, unit rates, totals, or customer balances.
* **`Invoice` (فاکتور):** Financial record. Holds snapshotted unit, material spec, dimensions, manual wage, line totals, tax/discount (if any), paid amount, and remaining balance.
* Never leak pricing fields into voucher models, voucher UI states, or voucher print/share layouts.

### 4.4 3-Way Offsetting Payments (Multi-Destination)

* A single customer payment may split across multiple destinations:
  * `WORKSHOP_CASH` (صندوق کارگاه)
  * `WORKSHOP_BANK` (حساب بانکی کارگاه)
  * `EMPLOYEE` (پرداخت مستقیم مشتری به کارگر)
  * `THIRD_PARTY` (پرداخت مستقیم مشتری به طرف حساب / تأمین‌کننده)
* **Accounting rule:** Direct customer payments to an `EMPLOYEE` or `THIRD_PARTY` **simultaneously reduce** customer debt **and** workshop liability to that payee — **WITHOUT inflating** `WORKSHOP_CASH` or `WORKSHOP_BANK` liquidity.

### 4.5 Atomic Transactions

* Wrap all multi-table mutations in Room `@Transaction`:
  * Raw sheet → finished good / scrap / loss conversions
  * Delivery voucher issuance & stock deduction
  * Invoice issuance & customer ledger posting
  * Multi-destination / 3-way offsetting payments
  * Reversal entries and status cancellations
* Partial writes are strictly forbidden.

### 4.6 Invoice Line Snapshot

* At invoice issuance, **freeze (snapshot)** onto each invoice line:
  * Unit name
  * Material specification (نوع ورق / ضخامت)
  * Dimensions (ابعاد)
  * Manual wage / unit rate (اجرت دستی)
* Later edits to master units, material specs, or default wages must **never** retroactively alter already-issued invoices.

---

## 5. Persian-Only RTL & Zero Hardcoded Strings

* **MVP is Persian (`fa`, RTL) only.** Do not add English copy, bilingual toggles, or dual-language string matrices.
* Place **100% of user-visible display strings** in `res/values/strings.xml` (including labels, button captions, content descriptions, error messages, empty states, status chips, and dialog text).
* Zero hardcoded Persian or English display strings inside Kotlin/Compose files (string resources only via `stringResource(...)`).
* Use **directional layout APIs exclusively**:
  * `Arrangement.Start` / `Arrangement.End`
  * `Alignment.Start` / `Alignment.End`, `Alignment.CenterStart` / `Alignment.CenterEnd`
  * `padding(start = ..., end = ...)` instead of `left` / `right`
  * Keep `Icons.AutoMirrored.*` for directional icons (back, forward, arrow, send).

---

## 6. Zero Hardcoded Colors & Kaveh Design System (Light & Dark)

* **Zero hardcoded `Color(0x...)`** inside feature screens or components. Always read colors from:
  * `MaterialTheme.colorScheme.*`
  * `LocalKavehColors.current.*` (`ExtendedColors` provided by `KavehTheme`)

### 6.1 Core Palette Tokens

| Token Role | Light Mode | Dark Mode | Notes |
| :--- | :--- | :--- | :--- |
| Primary (Steel Blue) | `#1E4D6B` | `#7BB8DE` | Brand primary & active controls |
| Background / Surface Base | Theme default light | `#0F1419` | **NO pure `#000000` in Dark mode** |
| Surface Container Low | Theme tonal | `#151B22` | Cards & list sections |
| Surface Container | Theme tonal | `#1D242D` | Elevated cards, sheets, top bars |
| Surface Container High | Theme tonal | `#27303B` | Dialogs, chips, active highlights |

### 6.2 Semantic Domain Tokens (`LocalKavehColors`)

* `cashPositive` — Inflows, cash/bank balances, settled amounts
* `debtWarning` — Pending customer debt, overdue balances, workshop liabilities
* `rawSheetSteel` — `RAW_SHEET` customer inventory bucket
* `finishedTeal` — `FINISHED_GOOD` inventory bucket
* `scrapAmber` — `REUSABLE_SCRAP` inventory bucket
* `lossError` — `PROCESS_LOSS`, cancellations, negative validation alerts
* `offsetIndigo` — 3-way offsetting payments (`EMPLOYEE` / `THIRD_PARTY`)

### 6.3 Typography (`IRANSansX (FaNum)` + Tabular Numerals)

* Use **`IRANSansX (FaNum)`** across all text styles in `Typography`.
* **Mandatory `fontFeatureSettings = "tnum"`** on **every** monetary amount, weight, sheet count, balance, invoice/voucher number, percentage, date counter, and KPI figure so digits align cleanly in tables, lists, and animated updates.

### 6.4 Reusable Stateless Design System Wrappers (`presentation/designsystem/components/`)

Build and reuse stateless, themed wrappers rather than duplicating styling across features:

* `KavehTopBar` — Always-fixed top bar with title, optional back action, and pinned trailing actions
* `KavehKpiCard` — Metric card with label, `tnum` value, optional delta/status indicator
* `KavehInventoryBucketCard` — Customer inventory stage card (`rawSheetSteel`, `finishedTeal`, `scrapAmber`, `lossError`)
* `KavehBalanceBar` — Visual horizontal conservation bar (`RAW = FINISHED + SCRAP + LOSS`)
* `KavehOrderStatusChip` — Semantic chip for `DRAFT`, `CONFIRMED`, `DELIVERED`, `CANCELLED`
* `KavehPaymentImpactBanner` — Live preview showing debt, liability, and cash/bank impact (especially for 3-way offsets)
* `KavehPersianWeekStrip` — Saturday–Friday Jalali week selector (`ش` .. `ج`)
* `KavehReceiptPickerSheet` — Bottom sheet for attaching/previewing payment receipt images
* `KavehStateView` — Shared `Loading` (shimmer), `Empty` (guidance + optional CTA), and `Error` (message + Retry) container

---

## 7. Navigation Structure (Locked)

### 7.1 Bottom Navigation Bar — 5 Tabs (RTL `Start` → `End`)

1. **`داشبورد`** (Dashboard)
2. **`سفارش‌ها`** (Orders)
3. **`مشتریان و انبار`** (Customers & Inventory)
4. **`مالی`** (Finance)
5. **`کارگران`** (Workers & Attendance)

Do not add, remove, rename, or reorder bottom tabs without explicit user approval.

### 7.2 Settings (`تنظیمات`)

* Accessed via a **pinned gear icon** at the **`End`** of the always-fixed `KavehTopBar`.
* Houses:
  * Local & cloud backup / restore
  * Units & material specifications master data
  * Theme selection (System / Light / Dark)

### 7.3 Quick Order Entry

* **Dashboard (`داشبورد`):** Two prominent quick-entry buttons:
  * `سفارش فوری` (Urgent / Direct Order)
  * `سفارش انباری` (Stock / Inventory Order)
* **Orders (`سفارش‌ها`):** `Split FAB` strictly inside the Orders tab **only** (never show it on other tabs).

---

## 8. Mandatory UI States (`Content`, `Loading`, `Empty`, `Error`)

Every screen, list, KPI section, and bottom sheet must explicitly model and render **all 4 states** (e.g., via a sealed interface `UiState<out T>` or explicit state fields):

1. **`Content`:** Full interactive data rendered with `tnum` numerals and proper RTL alignment.
2. **`Loading`:** Skeleton **Shimmer** placeholders matching the target layout (no jarring blank screens or full-screen blocking spinners for routine loads).
3. **`Empty`:** Clear icon, friendly Persian guidance message, and an actionable CTA button where applicable.
4. **`Error`:** Human-readable Persian error message (from typed domain error mapping) + an explicit **Retry** (`تلاش مجدد`) button.

---

## 9. Compose Performance, Stability & Always-Fixed TopBar

* **Always-Fixed TopBar:** Pin `KavehTopBar` strictly inside `Scaffold(topBar = { ... })`. Never attach collapsing/hiding `scrollBehavior` (`enterAlways` / `exitUntilCollapsed`).
* **Lazy Lists & Grids:**
  * Always specify **both** `key = { ... }` (stable unique ID) and `contentType = { ... }` on every `items(...)` call in `LazyColumn`, `LazyRow`, and `LazyVerticalGrid`.
  * Never nest unbounded vertical/horizontal scrollable grids inside another scrolling container.
* **Data Lookup & Derived State:**
  * Pre-index lists into `Map`s via `associateBy { ... }` for O(1) lookups inside list rows (never call `.find { }` inside an `items` block).
  * Wrap expensive filtering, sorting, or scroll-threshold checks in `remember { derivedStateOf { ... } }`.
* **Stability & Recompositions:**
  * Annotate pure domain/UI models intentionally with `@Immutable` or `@Stable` (avoid wrapping unstable mutable collections).
  * Defer frequently changing state reads to the layout/draw phase using lambda modifiers (`Modifier.graphicsLayer { ... }`, `Modifier.offset { ... }`).
  * Use **`Modifier.Node`** for custom low-level modifiers — **never** use deprecated/heavy `composed { ... }`.
* **Verification Target:** Profile/benchmark critical lists and dashboard transitions on **release + R8** builds (never judge Compose smoothness on debug builds).

---

## 10. MVVM, Atomic StateFlow & Coroutine Safety

* Split every destination into:
  * **`<Feature>Route`:** Obtains `hiltViewModel()`, collects UI state with `collectAsStateWithLifecycle()`, handles navigation/snackbar one-off events, and passes state + lambdas down.
  * **`<Feature>Screen`:** Purely stateless composable receiving immutable `uiState` and callback lambdas. Must include `@Preview` annotations for **both Light and Dark mode** (RTL `fa`).
* **State updates:** Always update `MutableStateFlow` atomically using `_state.update { it.copy(...) }`. Never assign `_state.value = _state.value.copy(...)`.
* **Cold-to-Hot Flows:** Expose screen state via `.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000L), initialValue)`.
* **Strict Concurrency Bans:**
  * **NO** `GlobalScope.launch`.
  * **NO** `mutableStateListOf` / `mutableStateMapOf` inside ViewModels (use immutable `List` / `Map` inside `StateFlow`).
  * **NO** raw `Flow` parameters passed into child composables — collect at the `Route` boundary and pass plain immutable state.

---

## 11. Jalali Calendar, Timezone Safety & Attendance Rules

* Format and compute Persian calendar dates using `ULocale("fa_IR@calendar=persian")` (ICU `Calendar` / `DateFormat` wrapper in `core/util/`).
* **Timezone-safe day keys:** Normalize every calendar day anchor to **local noon (`12:00:00`)** before converting to `epochDay: Long` map keys. This prevents DST or midnight UTC offset shifts from slipping records into the previous or next Jalali day.
* Display the real **Saturday–Friday** Persian week order (`ش`, `ی`, `د`, `س`, `چ`, `پ`, `ج`).
* **Worker Attendance Rules:**
  * Default daily status is **`PRESENT` (`حاضر`)** so managers only need fast manual overrides for exceptions:
    * `ABSENT` (غایب)
    * `LEAVE_PAID` (مرخصی با حقوق)
    * `LEAVE_UNPAID` (مرخصی بدون حقوق)
    * `HOLIDAY` (تعطیل رسمی)
  * Explicitly distinguish worker wage types in payroll calculation and UI:
    * **`DAILY` (روزمزد)** — paid per eligible attended/paid day
    * **`MONTHLY` (ماهانه)** — fixed monthly salary adjusted by unpaid absences/leaves

---

## 12. Edge-to-Edge, Accessibility, Testing, Security & Git Workflow

### 12.1 Edge-to-Edge & WindowInsets

* Enable edge-to-edge in `MainActivity` and respect `WindowInsets` (`safeDrawing`, `systemBars`, `navigationBars`, and `imePadding()` on forms/sheets). Never clip bottom buttons or inputs behind the keyboard or gesture bar.

### 12.2 Accessibility

* Minimum touch target size: **`48.dp × 48.dp`** for all interactive icons, chips, and buttons.
* Provide meaningful Persian `contentDescription` (from `strings.xml`) on icons/images, and `null` on purely decorative visuals.
* Apply `Modifier.semantics(mergeDescendants = true)` on multi-line summary/KPI cards so TalkBack reads them as one cohesive announcement.
* Maintain **WCAG AA contrast ratio ≥ 4.5:1** for body text and ≥ 3:1 for large text/icons across both Light and Dark themes.

### 12.3 Testing

* **Unit tests (Pure Kotlin):** Write JUnit + Turbine + Fake-repository tests covering:
  * 3-stage inventory conservation & negative-stock rejection
  * Immutable record reversal logic
  * Voucher zero-price guarantee & Invoice snapshot immutability
  * 3-way offsetting payments (debt ↓, liability ↓, cash/bank unchanged)
  * Jalali `epochDay` noon-anchored mapping & Saturday–Friday week bounds
  * `DAILY` vs. `MONTHLY` attendance & payroll calculators
* **UI tests:** Write Compose UI tests using **semantics matchers** (content descriptions, test tags, text from resources) — avoid fragile pixel/position assertions.

### 12.4 Security & Privacy

* **Never** log PII, customer phone numbers, bank/card numbers, invoice amounts, or balances via `Log.*` in release builds.
* **Validate backup/restore inputs** thoroughly (schema version, file size, JSON/DB integrity, checksum/structure) before replacing or merging local Room data.
* **Zero hardcoded secrets**, API keys, or tokens in source code or `strings.xml`.

### 12.5 Code Style & Git Workflow

* Write all **code comments, KDoc, identifiers, and commit messages in English**.
* Keep verification fast using targeted analysis (e.g., `analyze_file`, focused unit tests) before broader builds.
* **Never** run `git add` or `git commit` automatically — leave staging and committing to the user unless explicitly requested.

---

## 13. REVIEW MODE & Banned Anti-Patterns Quick Table

When the user asks for a **code review / audit**, report every issue using this exact format:

* **File & Line:** `path/to/File.kt:42`
* **Violated Rule:** `Section X.Y — Rule Title`
* **Severity:** `CRITICAL` | `HIGH` | `MEDIUM` | `LOW`
* **Fix (Before → After):** Short, idiomatic Kotlin/Compose diff snippet.

### Banned Anti-Patterns Quick Table

| Banned Anti-Pattern | Severity | Required Replacement |
| :--- | :--- | :--- |
| Koin / Service Locator | `CRITICAL` | Dagger Hilt (`@HiltViewModel`, `@Inject`) |
| Hard-deleting orders, vouchers, invoices, or payments | `CRITICAL` | Status change (`CANCELLED`) + reversal ledger entry |
| Allowing negative customer inventory stock | `CRITICAL` | Reject inside pure calculator + `@Transaction` |
| Prices / wages inside `DeliveryVoucher` | `CRITICAL` | Strip pricing; keep pricing strictly in snapshotted `Invoice` |
| Direct `EMPLOYEE`/`THIRD_PARTY` payment inflating cash/bank | `CRITICAL` | 3-way offset: reduce customer debt & payee liability only |
| Multi-table financial/stock write without `@Transaction` | `CRITICAL` | Wrap atomically in Room `@Transaction` |
| ViewModel injecting `Repository` / `DAO` / `DataStore` | `HIGH` | Inject `Verb+Noun+UseCase` only |
| `android.*` / `androidx.compose.*` imports in `domain/**` | `HIGH` | Pure Kotlin only in `domain/**` |
| Hardcoded `Color(0x...)` or pure `#000000` Dark surface | `HIGH` | `MaterialTheme.colorScheme` / `LocalKavehColors` (`#0F1419`–`#27303B`) |
| Hardcoded UI strings in Kotlin/Compose | `HIGH` | `res/values/strings.xml` + `stringResource(...)` |
| Amounts/weights/IDs without `fontFeatureSettings = "tnum"` | `MEDIUM` | Apply `tnum` with `Vazirmatn` |
| `GlobalScope.launch` / `mutableStateListOf` in ViewModel | `HIGH` | `viewModelScope` + `_state.update { it.copy(...) }` |
| Passing raw `Flow` or `ViewModel` to child composables | `HIGH` | Collect in `Route` via `collectAsStateWithLifecycle()` |
| Missing `key` or `contentType` in `LazyColumn`/`LazyRow` | `MEDIUM` | Always pass both `key` and `contentType` |
| Collapsing/hiding `TopBar` | `MEDIUM` | Always-fixed `KavehTopBar` in `Scaffold(topBar = ...)` |
| `composed { ... }` modifier | `MEDIUM` | `Modifier.Node` |
| Logging PII / amounts in release builds | `HIGH` | Remove sensitive fields or guard strictly for debug |
| Auto `git add` / `git commit` | `HIGH` | Leave staging/committing to the user |