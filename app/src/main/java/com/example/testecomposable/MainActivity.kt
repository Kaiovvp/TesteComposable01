import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import kotlin.math.min


val poppins = FontFamily(
    Font(resId=R.font.poppins_regular, weight=FontWeight.Normal),
    Font(resId=R.font.poppins_bold, weight=FontWeight.Bold),
    Font(resId=R.font.poppins_semibold,
        weight=FontWeight.SemiBold),
    Font(resId=R.font.poppins_thin, weight=FontWeight.Thin),
    Font(resId=R.font.poppins_medium, weight=FontWeight.Medium)
)



fun main() {
    @Preview(showBackground = true)
    @Composable
    fun Macajones(nomePrato: String, Descricao: String, drawableId = R.drawable.macarrao, drawableId = R.drawable.reduzir, drawableId = R.drawable.somar, preco: Double) {
        var preco = 7.50
        var qnt = 1
        preco = minOf(7.50)
        qnt = minOf(1)
        Row() {
            Modifier.padding(start = 30.dp)
            Image(
                painter = painterResource(id = R.drawable.macarrao),
                contentDescription = "Macarrão",
                Modifier.size(100.dp),
            )
            Column() {
                Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                Text(
                    text = "Macarrão",
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp,
                    fontFamily = poppins
                )
                Text(
                    text = "com camarão, ovos e porco.",
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    fontFamily = poppins
                )
            }
            Modifier.padding(horizontal = 30.dp, vertical = 10.dp)
            Text(
                text = "$preco",
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                fontSize = 18.sp,
                fontFamily = poppins,
            )
            Row() {
                Button(onClick = {qnt--
                preco++}) {
                    Modifier.size(24.dp)
                    Image(
                        painter = painterResource(id = R.drawable.somar),
                        contentDescription = "soma",
                        Modifier.fillMaxSize()
                    )
                }
                Modifier.padding(horizontal = 10.dp)
                Text(
                    text = "$qnt",
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp,
                    fontFamily = poppins,)
                Modifier.padding(horizontal = 10.dp)
                Button(onClick = {qnt--
                    preco--
                }) {
                    Modifier.size(24.dp)
                    Image(
                        painter = painterResource(id = R.drawable.reduzir),
                        contentDescription = "reduzir",
                        Modifier.fillMaxSize(),

                    )
                }
            }
        }

    }
}