import android.util.Log
import com.senac.travelapp.data.model.Livro
import com.senac.travelapp.data.api.RetrofitInstance

class LivroRepository {

    suspend fun getLivros(): List<Livro> {
        val response = RetrofitInstance.api.getLivros()

        Log.d("API_TESTE", "Resposta: $response")

        return response
    }
}