package com.example.mdi2_101_challenges2

fun main() {
//    val fruits = listOf<String>("Apple", "Banana", "Orange", "Banan")
//
//    println(fruits)
//    println("First fruit: ${fruits[0]}")
//    println("Second fruit: ${fruits[1]}")
//
//    val subjects = setOf<String>("Math", "Django", "Databases", "Django")
//
//    println(subjects)
//
//    val colors = setOf<String>("Red", "Green", "Blue", "Red")
//
//    println("Unique colors: $colors")
//    println("Total unique colors: ${colors.size}")

    // Challenge 1
    // A Set is a useful here because it automatically removes duplicate values
    println("----Challenge 1----")

    val hobbies = setOf<String>(
        "play videogames",
        "cooking",
        "cooking",
        "watch movies",
        "watch movies",
        "coding"
    )

    // Print the set
    println(hobbies)

    // Print total number of unique hobbies
    println("Total unique hobbies: ${hobbies.size}")

//    // Map example
//    val student = mapOf(
//        "name" to "Chris",
//        "age" to 21,
//        "major" to "software engineering"
//    )
//
//    println(student)
//    println("Student name: ${student["name"]}")
//    println("Student major: ${student["major"]}")

    // Challenge 2
    println("\n----Challenge 2----")

    val countries = mapOf(
        "Mexico" to "Mexico City",
        "USA" to "Washington D.C.",
        "France" to "Paris",
        "Japan" to "Tokio"
    )

    // Print the whole map
    println("Countries and capitals: $countries")
    // Print the capital of one country
    println("Capital of Mexico: ${countries["Mexico"]}")
    // Loop through the map
    print("List of countries and capitals: ")
    for((country, capital) in countries) {
        print("$country -> $capital ")
    }
    println()

    // Challenge 3
    println("\n----Challenge 3----")

    // List of favorite maps
    val favoriteApps = listOf<String>("YouTube", "Facebook", "Reddit", "Messenger", "WhatsApp")

    // Set of hobbies (with duplicates)
    val hobbies2 = setOf<String>(
        "play videogames",
        "cooking",
        "cooking",
        "watch movies",
        "coding",
        "coding",
    )

    // Map with personal profile information
    val profile = mapOf(
        "name" to "Chris",
        "age" to 21,
        "city" to "Tecate",
        "major" to "software engineering"
    )

    // Print everything clearly
    println("---Favorite Apps---")
    for(app in favoriteApps) {
        print("$app ")
    }
    println()

    println("---Hobbies (Unique)---")
    for(hobby in hobbies2) {
        print("$hobby ")
    }
    println()
    println("Total unique hobbies: ${hobbies2.size}")

    println("---Profile---")
    for((key, value) in profile) {
        print("$key -> $value ")
    }
    println()

//    // Immutable List Example
//    val fruits2 = listOf<String>("Apple", "Banana", "Orange")
//
//    println(fruits2)
//    println("First fruit: ${fruits2[0]}")
//    println("Second fruit: ${fruits2[1]}")
//
//    // Another Immutable List Example
//    val months = listOf<String>("January", "February", "March", "April")
//
//    for(month in months) {
//        println(month)
//    }

    // Challenge 4
    println("\n----Challenge 4----")

    val movies = listOf<String>(
        "The Super Mario Bros Movie",
        "Five Nights At Freddy's",
        "Scary Movie",
        "Spirited Away",
        "Grave of the Fireflies"
    )

    println(movies[0])
    println(movies[4])
    for(movie in movies) {
        print("$movie ")
    }
    println()

//    // Mutable Example
//    val cars = mutableListOf<String>("Toyota", "Honda")
//    // Adding items
//    cars.add("Kia")
//    println(cars)
//    // Removing items
//    cars.remove("Toyota")
//    println(cars)
//    // Updating items
//    cars[1] = "Chevrolet"
//    println(cars)

    // Challenge 5
    println("\n----Challenge 5----")
    val favoriteFoods = mutableListOf<String>("Pizza", "Hamburger", "Tacos")
    println("Original: $favoriteFoods")
    favoriteFoods.add("Pasta")
    println("Adding: $favoriteFoods")
    favoriteFoods.remove("Hamburger")
    println("Removing: $favoriteFoods")
    favoriteFoods[1] = "Corn"
    println("Updating: $favoriteFoods")

//    sayHello()
//    greetUser("Chris")
//    var result = addNumbers(5, 3)
//    println(result)

    // Challenge 6
    println("\n----Challenge 6----")
    myFavoriteMovie()
    gretting("Chris")
    println(multiplyNumbers(10, 5))
}

fun sayHello() {
    println("Hello!")
}

fun greetUser(name: String) {
    println("Hello, $name")
}

fun addNumbers(a: Int, b: Int): Int {
    return a + b
}

// Challenge 6
fun myFavoriteMovie() {
    println("I don't have a favorite movie")
}

fun gretting(name: String) {
    println("Good morning, $name")
}

fun multiplyNumbers(a: Int, b: Int): Int {
    return a * b
}