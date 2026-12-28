package com.kaveh.app.di

import android.content.Context
import androidx.room.Room
import com.kaveh.app.data.local.KavehDatabase
import com.kaveh.app.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideKavehDatabase(
        @ApplicationContext context: Context
    ): KavehDatabase {
        return Room.databaseBuilder(
            context,
            KavehDatabase::class.java,
            "kaveh_database.db"
        ).fallbackToDestructiveMigration(dropAllTables = true).build()
    }

    @Provides
    fun provideCustomerDao(db: KavehDatabase): CustomerDao = db.customerDao()

    @Provides
    fun provideThirdPartyDao(db: KavehDatabase): ThirdPartyDao = db.thirdPartyDao()

    @Provides
    fun provideMasterDataDao(db: KavehDatabase): MasterDataDao = db.masterDataDao()

    @Provides
    fun provideInventoryDao(db: KavehDatabase): InventoryDao = db.inventoryDao()

    @Provides
    fun provideWorkOrderDao(db: KavehDatabase): WorkOrderDao = db.workOrderDao()

    @Provides
    fun provideVoucherDao(db: KavehDatabase): VoucherDao = db.voucherDao()

    @Provides
    fun provideInvoiceDao(db: KavehDatabase): InvoiceDao = db.invoiceDao()

    @Provides
    fun providePaymentDao(db: KavehDatabase): PaymentDao = db.paymentDao()

    @Provides
    fun provideLedgerDao(db: KavehDatabase): LedgerDao = db.ledgerDao()

    @Provides
    fun provideEmployeeDao(db: KavehDatabase): EmployeeDao = db.employeeDao()

    @Provides
    fun provideAttendanceDao(db: KavehDatabase): AttendanceDao = db.attendanceDao()

    @Provides
    fun providePayrollDao(db: KavehDatabase): PayrollDao = db.payrollDao()

    @Provides
    fun provideExpenseDao(db: KavehDatabase): ExpenseDao = db.expenseDao()

    @Provides
    fun provideAssetDao(db: KavehDatabase): AssetDao = db.assetDao()

    @Provides
    fun provideBackupLogDao(db: KavehDatabase): BackupLogDao = db.backupLogDao()
}
