package com.example.amena

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class AnimalAdapter(
    private val context: Context,
    private val items: List<Animal>,
    private var demandes: List<String>
) : BaseAdapter() {

    override fun getCount() = items.size
    override fun getItem(position: Int) = items[position]
    override fun getItemId(position: Int) = position.toLong()

    fun update(nouvellesDemandes: List<String>) {
        demandes = nouvellesDemandes
        notifyDataSetChanged()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_ligne, parent, false)

        val animal = items[position]
        view.findViewById<ImageView>(R.id.imgLigne).setImageResource(R.drawable.ic_patte)
        view.findViewById<TextView>(R.id.tvTitre).text = animal.nom
        view.findViewById<TextView>(R.id.tvDetail).text =
            context.getString(R.string.animal_detail, animal.espece, animal.age, animal.association)
        view.findViewById<TextView>(R.id.tvInfo).text = context.getString(
            if (animal.nom in demandes) R.string.deja_demande else R.string.adopter
        )
        return view
    }
}
