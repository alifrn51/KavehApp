# Phase R1 Implementation Plan — Dashboard & Main Shell Redesign

Redesigning the Kaveh Workshop Android application dashboard and main shell according to Hi-Fi specifications and project rules (`kaveh-project-rules/SKILL.md`).

## User Review Required

- **Scope**: Modifying Dashboard UI state, ViewModel, backup banner, dashboard screen layout, and ensuring TopBar settings icon and Split FAB behave correctly.
- **Invariants Maintained**: No changes to Entities, DAOs, UseCases, or `strings.xml`. All text uses string resources and `tnum` typography. Persian RTL layout.

## Open Questions

- None. All specifications match the provided Hi-Fi design and project requirements.

## Proposed Changes

### Dashboard Feature

#### [MODIFY] [DashboardUiState.kt](file:///C:/Users/Feri/AndroidStudioProjects/KavehApp/app/src/main/java/com/kaveh/app/presentation/feature/dashboard/DashboardUiState.kt)
- Add fields for backup size (`backupSizeText`), KPI metrics (`cashAndBankAmount`, `pendingDemandAmount`, `activeOrdersCount`), and recent workshop activities (`recentActivities`).

#### [MODIFY] [DashboardViewModel.kt](file:///C:/Users/Feri/AndroidStudioProjects/KavehApp/app/src/main/java/com/kaveh/app/presentation/feature/dashboard/DashboardViewModel.kt)
- Update `combine` flow to compute backup size, KPI figures, and recent activity items from repositories (`WorkOrderRepository`, `InvoiceRepository`, `BackupLogRepository`, etc.).

#### [MODIFY] [DashboardBackupBanner.kt](file:///C:/Users/Feri/AndroidStudioProjects/KavehApp/app/src/main/java/com/kaveh/app/presentation/feature/dashboard/DashboardBackupBanner.kt)
- Redesign backup banner to display backup size (e.g. `MB ۱۲.۴`) and secure backup status badge with `tnum`.

#### [MODIFY] [DashboardScreen.kt](file:///C:/Users/Feri/AndroidStudioProjects/KavehApp/app/src/main/java/com/kaveh/app/presentation/feature/dashboard/DashboardScreen.kt)
- Implement Hi-Fi layout:
  - Backup banner with size badge
  - 3 colored KPI cards (`صندوق و بانک`, `مطالبات`, `سفارش فعال`)
  - 2 quick order buttons (`سفارش فوری / نقدی`, `سفارش انباری`)
  - "فعالیت‌های اخیر کارگاه" recent activities card

### Navigation & Design System Shell

#### [MODIFY] [KavehTopBar.kt](file:///C:/Users/Feri/AndroidStudioProjects/KavehApp/app/src/main/java/com/kaveh/app/presentation/designsystem/components/KavehTopBar.kt)
- Ensure settings gear is pinned at the `End` (left in RTL).

#### [MODIFY] [KavehMainScreen.kt](file:///C:/Users/Feri/AndroidStudioProjects/KavehApp/app/src/main/java/com/kaveh/app/presentation/navigation/KavehMainScreen.kt)
- Ensure Split FAB is displayed strictly in the Orders tab (`currentRoute == KavehDestination.Orders.route`).

## Verification Plan

### Automated Tests
- Run `:app:compileDebugKotlin` to verify compilation and static type correctness.
- Check that all modified files are non-empty and adhere to Kotlin/Compose standards.

### Manual Verification
- Review generated UI states and layout consistency against Hi-Fi screenshots (Light and Dark mode).
