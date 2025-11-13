package com.example.weatherapp.features.weather.presentation.adapter

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.weatherapp.R
import com.example.weatherapp.databinding.ItemWeatherBinding
import com.example.weatherapp.features.weather.domain.model.Weather
import com.example.weatherapp.features.weather.domain.model.WeatherCondition

class WeatherAdapter(
    private val onItemClick: (Weather) -> Unit
) : ListAdapter<Weather, WeatherAdapter.WeatherViewHolder>(WeatherDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeatherViewHolder {
        val binding = ItemWeatherBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WeatherViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WeatherViewHolder, position: Int) {
        val weather = getItem(position)
        holder.bind(weather)
        holder.itemView.setOnClickListener { onItemClick(weather) }
    }

    class WeatherViewHolder(
        private val binding: ItemWeatherBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(weather: Weather) {
            binding.apply {
                tvDate.text = weather.date
                tvTemperature.text = "${weather.temperature}°C"
                tvDescription.text = weather.description
                tvFeelsLike.text = "Ощущается как ${weather.feelsLike}°C"

                // val iconRes = getWeatherIcon(weather.condition)
                // ivWeatherIcon.setImageResource(iconRes)

                val cardColor = getTemperatureColor(weather.temperature)
                val gradient = GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    intArrayOf(
                        ContextCompat.getColor(root.context, cardColor.first),
                        ContextCompat.getColor(root.context, cardColor.second)
                    )
                )
                gradient.cornerRadius = root.context.resources.getDimension(R.dimen.card_corner_radius)
                cardView.background = gradient
            }
        }

        private fun getWeatherIcon(condition: WeatherCondition): Int {
            return when (condition) {
                WeatherCondition.CLEAR -> R.drawable.ic_sunny
                WeatherCondition.CLOUDS -> R.drawable.ic_cloudy
                WeatherCondition.RAIN -> R.drawable.ic_rainy
                WeatherCondition.SNOW -> R.drawable.ic_snowy
                WeatherCondition.THUNDERSTORM -> R.drawable.ic_thunderstorm
                WeatherCondition.DRIZZLE -> R.drawable.ic_drizzle
                WeatherCondition.MIST -> R.drawable.ic_mist
            }
        }

        private fun getTemperatureColor(temperature: Int): Pair<Int, Int> {
            return when {
                temperature > 25 -> Pair(R.color.weather_hot, R.color.weather_warm)
                temperature > 15 -> Pair(R.color.gradient_cloudy_start, R.color.gradient_cloudy_end)
                temperature > 5 -> Pair(R.color.gradient_rainy_start, R.color.gradient_rainy_end)
                else -> Pair(R.color.gradient_snowy_start, R.color.gradient_snowy_end)
            }
        }
    }

    object WeatherDiffCallback : DiffUtil.ItemCallback<Weather>() {
        override fun areItemsTheSame(oldItem: Weather, newItem: Weather): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Weather, newItem: Weather): Boolean {
            return oldItem == newItem
        }
    }
}