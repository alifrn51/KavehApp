package com.kaveh.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "material_spec",
    indices = [Index(value = ["materialType", "thicknessMm"], unique = true, name = "idx_material_type_thickness")]
)
data class MaterialSpecEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val materialType: String,
    val thicknessMm: Double,
    val densityGcm3: Double = 7.85
)
