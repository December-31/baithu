package com.example.baithu

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.baithu.model.DonHang

class DonHangAdpter (
    private val ds: List<DonHang>,
    private val onClick: (DonHang) -> Unit
) : RecyclerView.Adapter<DonHangAdpter.VH>() {
    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val txt: TextView = v.findViewById(R.id.txtDong)
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_don_hang, p, false))

    override fun getItemCount() = ds.size
    override fun onBindViewHolder(holder: VH, i: Int) {
        val d = ds[i]
        val tien = "%,d".format(d.soLuong_2304 * 10000).replace(',', '.')
        h.txt.text = "${d.maDon_2304} · ${d.tenKhach_2304} · ${d.soLuong_2304} ly · ${tien}đ"
        h.itemView.setOnClickListener { onClick(d) }
    }
}