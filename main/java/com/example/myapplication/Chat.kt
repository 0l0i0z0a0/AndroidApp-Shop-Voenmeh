package com.example.myapplication

import Data
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.squareup.picasso.Picasso

class Chat : Fragment() {

    private lateinit var carList: List<Data>
    private var json: DataJson = DataJson()
    private lateinit var carListText: TextView
    private lateinit var carImage: ImageView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.chat, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        carList = json.loadAndParseJson(requireContext())
        carListText = view.findViewById(R.id.textViewDescr)
        carListText.text = carList[0].model + '\n' + carList[0].price+ '\n' +carList[0].bodyType

        carImage = view.findViewById(R.id.imageViewCar)
        Picasso.get()
            .load(carList[0].url)
            .placeholder(R.drawable.zaglushka)
            .error(R.drawable.error)
            .into(carImage)
    }
}