fun main() {
    println("КОГДА БЫЛ(А) В СЕТИ")
    while (true) {
        println("\nВведите количество секунд (или 'выход' для завершения):")
        val input = readln()
        if (input.equals("выход", ignoreCase = true)) {
            println("Программа завершена. До свидания!")
            break
        }
        val seconds = input.toIntOrNull()
        if (seconds == null) {
            println("Ошибка: пожалуйста, введите число!")
            continue
        }
        if (seconds < 0) {
            println("Ошибка: время не может быть отрицательным!")
            continue
        }
        val result = agoToText(seconds)
        println("$result")
        when {
            seconds < 60 -> println("Меньше минуты назад")
            seconds < 3600 -> println("Меньше часа назад")
            seconds < 86400 -> println("Меньше суток назад")
            else -> println("Больше суток назад")
        }
    }
}
fun agoToText(seconds: Int): String {
    return when {
        seconds < 60 -> "был(а) только что"
        seconds < 60 * 60 -> {
            val minutes = seconds / 60
            val minuteWord = when {
                minutes == 1 -> "минуту"
                minutes == 2 || minutes == 3 || minutes == 4 -> "минуты"
                else -> "минут"
            }
            "был(а) в сети $minutes $minuteWord назад"
        }
        seconds < 24 * 60 * 60 -> {
            val hours = seconds / 3600
            val hourWord = when {
                hours == 1 -> "час"
                hours == 2 || hours == 3 || hours == 4 -> "часа"
                else -> "часов"
            }
            "был(а) в сети $hours $hourWord назад"
        }
        seconds < 2 * 24 * 60 * 60 -> "был(а) в сети вчера"
        seconds < 3 * 24 * 60 * 60 -> "был(а) в сети позавчера"
        else -> "был(а) в сети давно"
    }
}