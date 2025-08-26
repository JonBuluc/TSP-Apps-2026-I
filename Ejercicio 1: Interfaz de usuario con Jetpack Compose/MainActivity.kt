package com.example.clase19agosto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clase19agosto.ui.theme.Clase19agostoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Clase19agostoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificatingCourse(
                        name = "Jon",
                        modifier = Modifier.padding(innerPadding),
                        number = 2,
                        course = "Basic Kotlin"
                    )
                }
            }
        }
    }
}

@Composable
fun CertificatingCourse(name: String, number : Int, course : String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.escudofi_rojo),
                contentDescription = "Left Shield",
                modifier = modifier.size(50.dp, 50.dp)
            )
            Text(
                text = "Jon Bakery",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Image(
                painter = painterResource(id = R.drawable.escudounam_negro),
                contentDescription = "Right Shield",
                modifier = modifier.size(50.dp, 50.dp)
            )
        }

        Spacer(modifier = modifier.height(20.dp))

        Text(
            text = "This certificate is presented to:",
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = modifier.height(20.dp))

        Box(
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter =
                    painterResource(
                        id = R.drawable.logo),
                contentDescription = null,
                modifier = modifier.fillMaxWidth(),
                alpha = 0.1F
            )
            Text(
                text = name,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = modifier.height(20.dp))


        Text(
            text = "has completed a $number hours course on",
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = modifier.height(10.dp))


        Text(
            text = course,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = modifier.height(40.dp))


        Row(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.narf_signature),
                    contentDescription = null,
                    modifier = modifier.size(55.dp)
                )
                Text(text = "Ing. Snoopy")
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.chris_hemsworth_signature),
                    contentDescription = null,
                    modifier = modifier.size(55.dp)
                )
                Text(text = "Mtro. Charlie Brown")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Clase19agostoTheme {
        CertificatingCourse("Jon",2,"Basic Kotlin")
    }
}