package com.example.pertemuan11.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pertemuan11.modeldata.DetailSiswa
import com.example.pertemuan11.modeldata.UIStateSiswa
import com.example.pertemuan11.modeldata.toDataSiswa
import com.example.pertemuan11.repositori.RepositoryDataSiswa
import retrofit2.Response

class EntryViewModel(
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    /* Fungsi untuk menyimpan data yang di-entry */
    suspend fun addSiswa(): Boolean {
        if (!validasiInput()) return false

        val sip: Response<Void> =
            repositoryDataSiswa.postDataSiswa(uiStateSiswa.detailSiswa.toDataSiswa())

        return if (sip.isSuccessful) {
            println("Sukses Tambah Data : ${sip.message()}")
            true
        } else {
            println("Gagal tambah data : ${sip.errorBody()}")
            false
        }
    }
}
