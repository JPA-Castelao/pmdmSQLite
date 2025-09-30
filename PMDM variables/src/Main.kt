import jdk.incubator.vector.Float16.add
import java.lang.Math
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun concatenacionDeCadenas(){
    var numberOfAdults="20"
   var numberOfAdultsInt=numberOfAdults.toInt()
    var numberOfKids="30"
  var numberOfKidsInt= numberOfKids.toInt()

    var total=numberOfAdultsInt+numberOfKidsInt
    println("The full size is $total")
}


fun formatoDeMensajes(){
    val baseSalary = 5000
    val bonusAmount = 1000
    val totalSalary = "$baseSalary + $bonusAmount"
    println("Congratulations for your bonus! You will receive a total of $totalSalary (additional bonus).")

}

fun operacionesMatematicas(){
    val firstNumber = 10.0
    val secondNumber = 5.0
    val result= firstNumber+secondNumber
    println("$firstNumber + $secondNumber = ${result.toInt()}")

}

fun displayAlertMessage(operatingSystem: String="Uknown OS",emailID:String){

    println("There's a new sign-in request on $operatingSystem for your Google Account $emailID.\n")

}

fun PedometerStepsToCalories(NumberOfSteps: Int): Double {
    val CaloriesBurnesforEachStep = 0.04
    val TotalCaloriesBurned = NumberOfSteps * CaloriesBurnesforEachStep
    return TotalCaloriesBurned
}



fun main() {
concatenacionDeCadenas()
formatoDeMensajes()
    operacionesMatematicas()
displayAlertMessage(emailID = "adasdasd@gmail")
displayAlertMessage(operatingSystem = "Capybara", emailID = "adasdasd@gmail")

    var Steps = 4000
    var caloriesBurned = PedometerStepsToCalories(Steps);
    println("Walking $Steps steps burns $caloriesBurned calories")





}