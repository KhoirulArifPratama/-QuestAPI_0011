package com.example.pertemuan11.uicontroller.route

import com.example.pertemuan11.R

object DestinasiEdit: DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArgs = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArgs}"
}