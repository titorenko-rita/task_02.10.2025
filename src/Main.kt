fun main() {
    while (true) {
        println("\nВыберите задание (1-19) или 0 для выхода:")
        println("1. Сумма чисел в диапазоне")
        println("2. Поиск максимального элемента")
        println("3. Подсчет гласных букв")
        println("4. Проверка палиндрома")
        println("5. Фильтрация четных чисел")
        println("6. Конвертер температуры")
        println("7. Таблица умножения")
        println("8. Подсчет слов")
        println("9. Поиск простых чисел")
        println("10. Частота символов")
        println("11. Реверс строки")
        println("12. Поиск отсутствующего числа")
        println("13. Проверка анаграммы")
        println("14. Сумма цифр числа")
        println("15. Числа Фибоначчи")
        println("16. Поиск дубликатов")
        println("17. Форматирование времени")
        println("18. Проверка совершенного числа")
        println("19. Валидатор email")

        print("Ваш выбор: ")
        val choice = readLine()?.toIntOrNull() ?: continue

        when (choice) {
            0 -> return
            1 -> println(sumInRange(10))
            2 -> println(findMax(listOf(1, 5, 9, 2)))
            3 -> println(countVowels("Привет, мир"))
            4 -> println(isPalindrome("топот"))
            5 -> println(filterEvenNumbers(listOf(1, 2, 3, 4, 5, 6)))
            6 -> println(celsiusToFahrenheit(36.6))
            7 -> printMultiplicationTable(5)
            8 -> println(countWords("Привет как дела"))
            9 -> println(findPrimesUpTo(20))
            10 -> println(charFrequency("hello"))
            11 -> println(reverseString("Kotlin"))
            12 -> println(findMissingNumber(listOf(1, 2, 4, 5)))
            13 -> println(areAnagrams("listen", "silent"))
            14 -> println(sumOfDigits(1234))
            15 -> println(fibonacci(10))
            16 -> println(findDuplicates(listOf(1, 2, 2, 3, 4, 4, 5)))
            17 -> println(formatTime(3661))
            18 -> println(isPerfectNumber(28))
            19 -> println(isValidEmail("test@example.com"))
            else -> println("Неверный выбор!")
        }
    }
}

// 1
fun sumInRange(n: Int): Int {
    var sum = 0
    for (i in 1..n) sum += i
    return sum
}

// 2
fun findMax(numbers: List<Int>): Int = numbers.maxOrNull() ?: 0

// 3
fun countVowels(text: String): Int {
    val vowels = "аеёиоуыэюяaeiou"
    return text.lowercase().count { it in vowels }
}

// 4
fun isPalindrome(text: String): Boolean {
    val clean = text.lowercase().replace(" ", "")
    return clean == clean.reversed()
}

// 5
fun filterEvenNumbers(numbers: List<Int>): List<Int> =
    numbers.filter { it % 2 == 0 }

// 6
fun celsiusToFahrenheit(celsius: Double): Double =
    celsius * 9 / 5 + 32

// 7
fun printMultiplicationTable(n: Int) {
    for (i in 1..10) {
        println("$n x $i = ${n * i}")
    }
}

// 8
fun countWords(text: String): Int =
    text.trim().split("\\s+".toRegex()).size

// 9
fun findPrimesUpTo(n: Int): List<Int> {
    val primes = mutableListOf<Int>()
    for (i in 2..n) {
        if ((2 until i).all { i % it != 0 }) primes.add(i)
    }
    return primes
}

// 10
fun charFrequency(text: String): Map<Char, Int> {
    val map = mutableMapOf<Char, Int>()
    for (ch in text) {
        map[ch] = map.getOrDefault(ch, 0) + 1
    }
    return map
}

// 11
fun reverseString(text: String): String = text.reversed()

// 12
fun findMissingNumber(numbers: List<Int>): Int {
    val n = numbers.size + 1
    val expectedSum = n * (n + 1) / 2
    val actualSum = numbers.sum()
    return expectedSum - actualSum
}

// 13
fun areAnagrams(text1: String, text2: String): Boolean =
    text1.lowercase().toCharArray().sorted() ==
            text2.lowercase().toCharArray().sorted()

// 14
fun sumOfDigits(number: Int): Int {
    var num = number
    var sum = 0
    while (num > 0) {
        sum += num % 10
        num /= 10
    }
    return sum
}

// 15
fun fibonacci(n: Int): Int {
    if (n <= 1) return n
    var a = 0
    var b = 1
    var result = 0
    for (i in 2..n) {
        result = a + b
        a = b
        b = result
    }
    return result
}

// 16
fun findDuplicates(numbers: List<Int>): List<Int> {
    return numbers.groupBy { it }
        .filter { it.value.size > 1 }
        .keys.toList()
}

// 17
fun formatTime(seconds: Int): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return "%02d:%02d:%02d".format(h, m, s)
}

// 18
fun isPerfectNumber(n: Int): Boolean {
    val divisors = (1 until n).filter { n % it == 0 }
    return divisors.sum() == n
}

// 19
fun isValidEmail(email: String): Boolean {
    return email.contains("@") && email.contains(".")
}
