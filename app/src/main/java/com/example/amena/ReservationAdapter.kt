package com.example.amena

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView

class ReservationAdapter(
    private val context: Context,
    private var items: List<Reservation>,
    private val onChangerJours: (Reservation, Int) -> Unit
) : BaseAdapter() {

    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = items[position].id

    fun update(newItems: List<Reservation>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_reservation, parent, false)

        val r = items[position]
        view.findViewById<TextView>(R.id.tvGardien).text = r.gardien
        view.findViewById<TextView>(R.id.tvPrix).text =
            context.getString(R.string.reservation_prix, r.tarif, r.total)
        view.findViewById<TextView>(R.id.tvJours).text =
            context.resources.getQuantityString(R.plurals.jours, r.jours, r.jours)
        view.findViewById<Button>(R.id.btnMoins).setOnClickListener { onChangerJours(r, r.jours - 1) }
        view.findViewById<Button>(R.id.btnPlus).setOnClickListener { onChangerJours(r, r.jours + 1) }
        return view
    }
}
