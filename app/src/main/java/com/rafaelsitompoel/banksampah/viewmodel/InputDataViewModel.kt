package com.rafaelsitompoel.banksampah.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.rafaelsitompoel.banksampah.database.DatabaseClient.Companion.getInstance
import com.rafaelsitompoel.banksampah.database.dao.DatabaseDao
import com.rafaelsitompoel.banksampah.model.ModelDatabase
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.schedulers.Schedulers


class InputDataViewModel(application: Application) : AndroidViewModel(application) {

    private var databaseDao: DatabaseDao? = getInstance(application)?.appDatabase?.databaseDao()

    fun addDataSampah(
        namaPengguna: String,
        jenisSampah: String,
        berat: Int,
        harga: Int,
        tanggal: String,
        alamat: String,
        catatan: String
    ) {
        Completable.fromAction {
            val modelDatabase = ModelDatabase(
                namaPengguna = namaPengguna,
                jenisSampah = jenisSampah,
                berat = berat,
                harga = harga,
                tanggal = tanggal,
                alamat = alamat,
                catatan = catatan
            )
            databaseDao?.insertData(modelDatabase)
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe()
    }

}
