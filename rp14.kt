import kotlinx.coroutines.*

suspend fun verifierDisponibilite(){
    delay(2000)
    println("vérification des ingrédients")
}
suspend fun preparerCommande(){
    delay(5000)
    println("la commande est preparer")
}
suspend fun livrerRepas(){
    delay(3000)
    println("repas est livrer")

}

fun main(){
    runBlocking {
        verifierDisponibilite()
        preparerCommande()
        launch (Dispatchers.IO){
            livrerRepas()
        }
    }
}