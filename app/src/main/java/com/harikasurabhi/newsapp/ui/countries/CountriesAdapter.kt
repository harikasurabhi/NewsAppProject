package com.harikasurabhi.newsapp.ui.countries

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.harikasurabhi.newsapp.R
import com.harikasurabhi.newsapp.data.model.Countries

class CountriesAdapter(private val countriesList: List<Countries>) :
    RecyclerView.Adapter<CountriesAdapter.CountriesRecyclerViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CountriesRecyclerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_view_countries, parent, false)
        return CountriesRecyclerViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CountriesRecyclerViewHolder,
        position: Int
    ) {
        holder.itemView.findViewById<TextView>(R.id.countryId).text =
            countriesList[position].countryName
    }

    override fun getItemCount(): Int {
        return countriesList.size
    }

    class CountriesRecyclerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)
}