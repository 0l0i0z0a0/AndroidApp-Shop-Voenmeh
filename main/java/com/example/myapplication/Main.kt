package com.example.myapplication

import CarAdapter
import Data
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CarFragment : Fragment() {

    private lateinit var carAdapter: CarAdapter
    private lateinit var carList: List<Data>
    private var json: DataJson = DataJson()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.car_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // инициализация объектов
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        val searchView = view.findViewById<SearchView>(R.id.searchView)

        // загрузка данных из JSON
        carList = json.loadAndParseJson(requireContext())

        // настройка RecyclerView
        carAdapter = CarAdapter(carList,requireActivity()) {car ->
            openCard(car)
        }
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = carAdapter

        // настройка поиска по модели автомобиля
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                val filteredList = carList.filter { car ->
                    car.model.contains(newText ?: "", ignoreCase = true)
                }
                carAdapter.updateData(filteredList)
                return true
            }
        })
    }

    // открытие экрана карточки автомобиля
    private fun openCard(car: Data) {
        val fragment = Card.newInstance(car)

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

}