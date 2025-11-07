import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File
import java.util.Locale.getDefault
import kotlin.text.*

@Serializable
data class Objects(val words: List<String>)

fun draw_hangman(attempts: Int) : String
{
    val stages = arrayOf(
        """
        +---+
        |   |
            |
            |
            |
            |
        =========
        """,

        """
        +---+
        |   |
        O   |
            |
            |
            |
        =========
        """,

        """
        +---+
        |   |
        O   |
        |   |
            |
            |
        =========
        """,

        """
        +---+
        |   |
        O   |
       /|   |
            |
            |
        =========
        """,

        """
        +---+
        |   |
        O   |
       /|\  |
            |
            |
        =========
        """,

        """
        +---+
        |   |
        O   |
       /|\  |
       /    |
            |
        =========
        """,

        """
        +---+
        |   |
        O   |
       /|\  |
       / \  |
            |
        =========
        """
    )

    return stages[attempts]
}

fun play(word: String) {
    val maxAttempts = 6
    var attempts = 0
    val guessedLetters = mutableSetOf<Char>()
    val hiddenWord = word.lowercase(getDefault())

    println("Добро пожаловать в игру 'Угадай слово'!")
    println("Слово: ${getDisplayWord(hiddenWord, guessedLetters)}")

    while (attempts < maxAttempts) {
        print("Введите букву: ")
        val input = readlnOrNull()?.trim()

        if (input.isNullOrEmpty()) {
            println("Пожалуйста, введите букву!")
            continue
        }

        if (input.length != 1) {
            println("Пожалуйста, введите только одну букву!")
            continue
        }

        val choiceWord = input[0].lowercaseChar()

        if (choiceWord in guessedLetters) {
            println("Вы уже вводили эту букву!")
            continue
        }

        guessedLetters.add(choiceWord)

        if (choiceWord in hiddenWord) {
            println("Правильно! Буква '$choiceWord' есть в слове.")
        } else {
            attempts++
            println("Неправильно! Буквы '$choiceWord' нет в слове. Осталось попыток: ${maxAttempts - attempts}")
            println(draw_hangman(attempts))
        }

        val currentDisplay = getDisplayWord(hiddenWord, guessedLetters)
        println("Слово: $currentDisplay")

        if (!currentDisplay.contains('_')) {
            println("Поздравляем! Вы угадали слово: $word")
            return
        }

        println("Использованные буквы: ${guessedLetters.sorted().joinToString(", ")}")
        println()
    }

    println("Игра окончена! Вы проиграли. Загаданное слово было: $word")
    println(draw_hangman(attempts))
}

private fun getDisplayWord(word: String, guessedLetters: Set<Char>): String {
    return word.map { char ->
        if (char in guessedLetters) char else '_'
    }.joinToString(" ")
}

fun main() {
    print(
        """
        Выберите тему:
        1. Животные.
        2. Природа.
        3. Еда.
        4. Города.
        5. Страны.
        6. Случайные.
    """.trimIndent()
    )
    println()
    val choice = readln()
    val jsonString: String

    when (choice) {
        "1" -> {
            jsonString = File("src/main/JSON/animals.json").readText()
            val animals = Json.decodeFromString<Objects>(jsonString)
            val animalsList: List<String> = animals.words

            val word = animalsList.random()

            play(word)
        }

        "2" -> {
            jsonString = File("src/main/JSON/nature.json").readText()
            val nature = Json.decodeFromString<Objects>(jsonString)
            val natureList: List<String> = nature.words

            val word = natureList.random()

            play(word)
        }

        "3" -> {
            jsonString = File("src/main/JSON/foods.json").readText()
            val foods = Json.decodeFromString<Objects>(jsonString)
            val foodsList: List<String> = foods.words

            val word = foodsList.random()

            play(word)
        }

        "4" -> {
            jsonString = File("src/main/JSON/cities.json").readText()
            val cities = Json.decodeFromString<Objects>(jsonString)
            val citiesList: List<String> = cities.words

            val word = citiesList.random()

            play(word)
        }

        "5" -> {
            jsonString = File("src/main/JSON/countries.json").readText()
            val countries = Json.decodeFromString<Objects>(jsonString)
            val countriesList: List<String> = countries.words

            val word = countriesList.random()

            play(word)
        }

        "6" -> {
            jsonString = File("src/main/JSON/random.json").readText()
            val random = Json.decodeFromString<Objects>(jsonString)
            val randomList: List<String> = random.words

            val word = randomList.random()

            play(word)
        }

        else -> {
            println("Неверный выбор темы. Игра завершена.")
        }
    }
}
