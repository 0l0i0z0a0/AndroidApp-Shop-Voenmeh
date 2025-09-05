package com.example.myapplication
import Data
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.squareup.picasso.Picasso

class Card: Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.card, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // получение данных, переданных через arguments
        val model = arguments?.getString("model")
        val price = arguments?.getFloat("price")
        val textRent = arguments?.getString("textRent")
        val textRentDiscr = arguments?.getString("textRentDiscr")
        val url = arguments?.getString("url")

        // отображение данных на экране
        view.findViewById<TextView>(R.id.textViewCarName).text = model
        view.findViewById<TextView>(R.id.TextViewCarPrice).text = price.toString()
        view.findViewById<TextView>(R.id.textViewRent).text = textRent
        view.findViewById<TextView>(R.id.textViewRentDiscr).text = textRentDiscr

        // загрузка изображения
        Picasso.get().load(url).into(view.findViewById<ImageView>(R.id.imageView))

        // добавление обработчика клика
        val backButton: ImageButton = view.findViewById<ImageButton>(R.id.imageButton)
        backButton.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }
    }

    // создание нового инициализированного объекта
    companion object {
        fun newInstance(car : Data): Card {
            val fragment = Card()
            val args = Bundle()
            args.putString("model", car.model)
            args.putFloat("price", car.price)
            args.putString("textRent", "Об авто: \nДата выпуска: " + car.releaseDate.toString() + '\n' + "Кузов: " +car.bodyType + '\n' +
                            "Доступные даты: " +car.availability[0].toString())
            args.putString("textRentDiscr", "Условия аренды: \nМин. возраст: " +car.rentalConditions[0].age.toString() + '\n' +
                            "Мин. стаж: " +car.rentalConditions[0].drivingExperience.toString() + '\n' +
                            "Страховка: " +car.rentalConditions[0].insurance.toString() + '\n'+
                            "Лимит пробега в день: " +car.rentalConditions[0].dailyMileageLimit.toString() + '\n'+
                            "Способ оплаты: " +car.rentalConditions[0].payment + '\n' + "К-во договоров: " +car.rentalConditions[0].numberOfContracts.toString())
            args.putString("url", car.url)
            fragment.arguments = args
            return fragment
        }
    }
}