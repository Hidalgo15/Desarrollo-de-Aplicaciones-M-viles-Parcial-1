package com.example.primerparcialentregable


//"Emmanuel Perez Ramirez" "Matricula : 2023-1003"
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.primerparcialentregable.ui.theme.PrimerParcialEntregableTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimerParcialEntregableTheme {

                MainApp()
            }
        }
    }
}

//"Emmanuel Perez Ramirez" "Matricula : 2023-1003"


@Composable
fun MainApp(){
    var currentScreem by remember {mutableIntStateOf(1)}

    Scaffold(
        bottomBar = {
            NavigationBar() {
                NavigationBarItem(
                    selected = currentScreem == 1,
                    onClick = {currentScreem = 1},
                    icon = {Icon(Icons.Default.Person, contentDescription = null )},
                    label = {Text ("Inicio")}
                )

                NavigationBarItem(
                    selected = currentScreem == 2,
                    onClick = {currentScreem = 2},
                    icon = {Icon(Icons.Default.Person, contentDescription = null )},
                    label = {Text ("Tabla")}
                )

                NavigationBarItem(
                    selected = currentScreem == 3,
                    onClick = {currentScreem = 3},
                    icon = {Icon(Icons.Default.Person, contentDescription = null )},
                    label = {Text ("Calculo")}
                )
            }


        }


    )
    {paddingValues ->
        Box (modifier = Modifier.padding(paddingValues)){
            when (currentScreem){
                1->VistaPresentacion()
                2-> VistaTabla ()
                3-> VistaCalculos()
            }

        }
    }
}


@Composable
fun VistaPresentacion(){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        //verticalArrangement = Alignment.Center
    )

    {
        Image(
            painter = painterResource(id = R.drawable.foto_perfil),
            contentDescription = "Foto de perfil",
            modifier = Modifier.size(150.dp).clip(CircleShape)
        )
        Text(text = "Emmanuel Perez Ramirez", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Matricula : 2023-1003")

    }

}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

//"Emmanuel Perez Ramirez" "Matricula : 2023-1003"

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PrimerParcialEntregableTheme {
        Greeting("Android")
    }
}

//"Emmanuel Perez Ramirez" "Matricula : 2023-1003"

@Composable
fun VistaTabla (){
    var numero by remember {mutableStateOf("")}
    val num = numero.toIntOrNull() ?: 0

    Column(modifier = Modifier.padding(16.dp))
    {
        TextField(value= numero, onValueChange = {numero = it},
            label = {Text ("Introduce un numero")}
        )
    }

    LazyColumn {
        items ( (1 ..14).toList()){
            i ->
            Text ("$num X $i = ${num * i}",
            modifier = Modifier.padding(8.dp))
        }

    }
}


@Composable
fun VistaCalculos(){
    var n1 by remember {mutableStateOf("")}
    var n2 by remember {mutableStateOf("")}
    var n3 by remember {mutableStateOf("")}

    val lista = listOfNotNull(n1.toDoubleOrNull(),
        n2.toDoubleOrNull() , n3.toDoubleOrNull())


    Column(modifier = Modifier.padding(16.dp))
    {
        TextField(value = n1, onValueChange = { n1 = it }, label = { Text("Numero 1") })
        TextField(value = n2, onValueChange = { n2 = it }, label = { Text("Numero 2") })
        TextField(value = n3, onValueChange = { n3 = it }, label = { Text("Numero 3") })

        if (lista.size==3)
        {
            Text ("Mayor : ${lista.maxOrNull()}")
            Text ("Menor : ${lista.minOrNull()}")
            Text ("Promedio : ${lista.average()}")
        }
    }
}

