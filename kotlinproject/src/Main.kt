package topics

fun main() {
    println("Write your weight")
    val weight = readLine()?.toIntOrNull()
    println("Write your height")
    val height = readLine()?.toIntOrNull()
    println("Write your age")
    val age  = readLine()?.toIntOrNull()
    if (weight != null && height != null && age != null) {
        val avgCalories = recommendCalories(weight, height, age)
        println("Your Daily calories is $avgCalories "  )
    }

    val meal = mutableListOf<Recipe>()
    repeat(3) {
        println("Name: ")
        var name = readLine()?.toString()
        println("Calories: ")
        var calories = readLine()?.toInt()
        if (name != null && calories != null) {
            var r = Recipe(name, calories)
            r.printInfo()
            meal.add(r)
        }

    }
    println("Spicok blyd: $meal")

}

fun recommendCalories(weight: Int, height: Int, age: Int): Double {
    return (weight * 10.0) + (6.25 * height) - (5 * age) - 161
}

class Recipe(val name: String, val calories: Int ) {
    fun printInfo() {
        println("Meal: $name, Calories: $calories")
    }
    override fun toString(): String {
        return "Meal: $name, Calories: $calories "
    }
}