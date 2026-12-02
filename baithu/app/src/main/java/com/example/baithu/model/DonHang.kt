package com.example.baithu.model



data class DonHang (
    val maDon_2304: String,
    val tenKhach_2304: String,
    val soLuong_2304: Int,
    val tenVietTat_2304: String,
    val nhomPhanLoai_2304: String
)

fun String.chuanHoaTen_2304(): String = this.trim()

fun String.tenVietTat_2304(): String =
    this.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        .joinToString(""){it.first().uppercase()}
object QuyTacDon_2304{
    fun taoMaDon_2304(soThuTu: Int): String = "D$soThuTu"
    fun phanLoai_2304(soLuong: Int): String = when (soLuong){
        in 1..3 ->"Đơn nhỏ"
        in 4..6 ->"Đơn vừa"
        in 7..9 ->"Đơn lớn"
        else -> "Không hợp lệ"
    }
}