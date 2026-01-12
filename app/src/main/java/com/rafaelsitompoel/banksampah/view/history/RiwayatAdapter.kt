package com.rafaelsitompoel.banksampah.view.history

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.rafaelsitompoel.banksampah.R
import com.rafaelsitompoel.banksampah.model.ModelDatabase
import com.rafaelsitompoel.banksampah.utils.FunctionHelper.rupiahFormat

class RiwayatAdapter(
    private var mContext: Context,
    modelInputList: MutableList<ModelDatabase>,
    private var mAdapterCallback: RiwayatAdapterCallback
) : RecyclerView.Adapter<RiwayatAdapter.ViewHolder>() {

    private var modelDatabase: MutableList<ModelDatabase> = modelInputList

    fun setDataAdapter(items: List<ModelDatabase>) {
        modelDatabase.clear()
        modelDatabase.addAll(items)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_riwayat, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data: ModelDatabase = modelDatabase[position]

        holder.tvNama.text = data.namaPengguna
        holder.tvDate.text = data.tanggal
        holder.tvKategori.text = "Sampah " + data.jenisSampah
        holder.tvBerat.text = "Berat : " + data.berat.toString() + " Kg"
        holder.tvSaldo.text = "Pendapatan : " + rupiahFormat(data.harga)

        if (data.berat < 5) {
            holder.tvStatus.setTextColor(ContextCompat.getColor(mContext, R.color.red))
            holder.tvStatus.text = "Masih dalam proses"
        } else {
            holder.tvStatus.setTextColor(ContextCompat.getColor(mContext, R.color.colorPrimary))
            holder.tvStatus.text = "Sudah di konfirmasi"
        }

        holder.imageDelete.setOnClickListener {
            mAdapterCallback.onDelete(data)
        }
    }

    override fun getItemCount(): Int {
        return modelDatabase.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvNama: TextView = itemView.findViewById(R.id.tvNama)
        var tvDate: TextView = itemView.findViewById(R.id.tvDate)
        var tvKategori: TextView = itemView.findViewById(R.id.tvKategori)
        var tvBerat: TextView = itemView.findViewById(R.id.tvBerat)
        var tvSaldo: TextView = itemView.findViewById(R.id.tvSaldo)
        var tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        var imageDelete: ImageView = itemView.findViewById(R.id.imageDelete)
    }

    interface RiwayatAdapterCallback {
        fun onDelete(modelDatabase: ModelDatabase?)
    }

}
