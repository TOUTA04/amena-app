package com.example.amena

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

/** Adaptateur personnalisé : image + nom + détails + tarif. */
class GardienAdapter(
    private val context: Context,
    private val items: List<Gardien>
) : BaseAdapter() {

    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_ligne, parent, false)

        val gardien = items[position]
        view.findViewById<ImageView>(R.id.imgLigne).setImageResource(R.drawable.ic_gardien)
        view.findViewById<TextView>(R.id.tvTitre).text =
            if (gardien.verifie) context.getString(R.string.gardien_verifie, gardien.nom) else gardien.nom
        view.findViewById<TextView>(R.id.tvDetail).text =
            context.getString(R.string.gardien_detail, gardien.ville, gardien.especes)
        view.findViewById<TextView>(R.id.tvInfo).text =
            context.getString(R.string.tarif_jour, gardien.tarif)
        return view
    }
}
