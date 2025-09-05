import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.Card
import com.example.myapplication.R
import com.squareup.picasso.Picasso

class CarAdapter(private var carList: List<Data>,
                 private val activity: FragmentActivity,
                 private val onCarClick: (Data) -> Unit) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {
    // инициализацияя
    class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val carImageView: ImageView = itemView.findViewById(R.id.carImageView)
        val modelTextView: TextView = itemView.findViewById(R.id.modelTextView)
        val priceTextView: TextView = itemView.findViewById(R.id.priceTextView)
    }

    // перегрузка recyclerView метода для вызова нового объекта
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_car, parent, false)
        return CarViewHolder(view)
    }

    // перегрузка recyclerView метода для отображения данных в указанном месте
    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = carList[position]
        holder.modelTextView.text = car.model
        holder.priceTextView.text = "Price: ${car.price}"

        // загрузка изображения с помощью Picasso
        Picasso.get()
            .load(car.url)
            .placeholder(R.drawable.zaglushka)
            .error(R.drawable.error)
            .into(holder.carImageView)

        // установка обработчика клика для элемента
        holder.itemView.setOnClickListener {
            val detailFragment = Card.newInstance(car)
            activity.supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, detailFragment)
                .addToBackStack(null)
                .commit()
        }
    }

    // перегрузка recyclerView метода для вычисления к-ва элементов
    override fun getItemCount(): Int = carList.size

    // обновление данных в списке
    fun updateData(newCarList: List<Data>) {
        carList = newCarList
        notifyDataSetChanged()
    }
}

