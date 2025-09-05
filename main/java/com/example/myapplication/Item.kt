import android.os.Parcelable
import java.time.LocalDate
import java.time.LocalDateTime

data class CustomData(var age: Int,
                      var drivingExperience: Int,
                      var insurance: Boolean,
                      val dailyMileageLimit: Float,
                      val payment: String,
                      val numberOfContracts : Int){}
data class Data(var model: String,
                var price: Float=0f,
                var releaseDate: LocalDate,
                var bodyType: String,
                var rentalConditions: List<CustomData>,
                var availability: List<LocalDateTime>,
                var url: String){}
