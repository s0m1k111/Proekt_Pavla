import kotlin.random.Random

fun main() {
    println("Данную мини-рпг игру написал Pavel github: s0m1k111")
    println("Выберите сложность: 1 - Легкая, 2 - Средняя, 3 - Projeuko")

    val vibor = readLine()

    if (vibor == "1") {
        legkaya()
    } else if (vibor == "2") {
        srednyaya()
    } else if (vibor == "3") {
        projeuko()
    } else {
        println("Неверный выбор")
    }
}

fun legkaya() {
    var hpIgrok = 100
    var uronIgrok = 20

    val skeletHp = 30
    val skeletUron = 5

    val zombiHp = 40
    val zombiUron = 7

    val goblinHp = 25
    val goblinUron = 8

    println("Легкая сложность! У вас $hpIgrok HP")

    println("Вы встретили Скелета")
    var tekushiyVragHp = skeletHp
    while (tekushiyVragHp > 0 && hpIgrok > 0) {
        println("Ваш ход (атака - 1)")
        val hod = readLine()
        if (hod == "1") {
            tekushiyVragHp -= uronIgrok
            println("Вы нанесли $uronIgrok урона!")
        }
        if (tekushiyVragHp > 0) {
            hpIgrok -= skeletUron
            println("Скелет атакует! У вас осталось $hpIgrok HP")
        }
    }

    if (hpIgrok <= 0) {
        println("Вы проиграли! попуск")
        return
    } else {
        println("Скелет проиграл!")
    }

    println("Вы встретили Зомби")
    tekushiyVragHp = zombiHp
    while (tekushiyVragHp > 0 && hpIgrok > 0) {
        println("Ваш ход (атака - 1)")
        val hod = readLine()
        if (hod == "1") {
            tekushiyVragHp -= uronIgrok
            println("Вы нанесли $uronIgrok урона!")
        }
        if (tekushiyVragHp > 0) {
            hpIgrok -= zombiUron
            println("Зомби атакует! У вас осталось $hpIgrok HP")
        }
    }

    if (hpIgrok <= 0) {
        println("Вы проиграли! попуск")
        return
    } else {
        println("Зомби проиграл!")
    }

    println("Вы встретили Гоблина")
    tekushiyVragHp = goblinHp
    while (tekushiyVragHp > 0 && hpIgrok > 0) {
        println("Ваш ход (атака - 1)")
        val hod = readLine()
        if (hod == "1") {
            tekushiyVragHp -= uronIgrok
            println("Вы нанесли $uronIgrok урона!")
        }
        if (tekushiyVragHp > 0) {
            hpIgrok -= goblinUron
            println("Гоблин атакует! У вас осталось $hpIgrok HP")
        }
    }

    if (hpIgrok <= 0) {
        println("Вы проиграли!")
    } else {
        println("Поздравляем! Вы прошли игру!")
    }
}

fun srednyaya() {
    var hpIgrok = 100
    var uronIgrok = 20

    val varvarHp = 50
    val varvarUron = 10

    val megacripHp = 60
    val megacripUron = 12

    val chupapiHp = 45
    val chupapiUron = 15

    println("Средняя сложность! У вас $hpIgrok HP")

    println("Вы встретили Варвар")
    var tekushiyVragHp = varvarHp
    while (tekushiyVragHp > 0 && hpIgrok > 0) {
        println("Ваш ход (атака - 1)")
        val hod = readLine()
        if (hod == "1") {
            tekushiyVragHp -= uronIgrok
            println("Вы нанесли $uronIgrok урона!")
        }
        if (tekushiyVragHp > 0) {
            val sluchay = Random.nextInt(1, 101)
            var uronVraga = varvarUron
            if (sluchay <= 30) {
                uronVraga = (varvarUron * 1.3).toInt()
                tekushiyVragHp -= 10
                println("Варвар использует мега удар!")
            }
            hpIgrok -= uronVraga
            println("Варвар атакует! У вас осталось $hpIgrok HP")
        }
    }

    if (hpIgrok <= 0) {
        println("Вы проиграли! попуск")
        return
    } else {
        println("Варвар проиграл!")
    }

    println("Вы встретили Мегакрип")
    tekushiyVragHp = megacripHp
    while (tekushiyVragHp > 0 && hpIgrok > 0) {
        println("Ваш ход (атака - 1)")
        val hod = readLine()
        if (hod == "1") {
            tekushiyVragHp -= uronIgrok
            println("Вы нанесли $uronIgrok урона!")
        }
        if (tekushiyVragHp > 0) {
            val sluchay = Random.nextInt(1, 101)
            var uronVraga = megacripUron
            if (sluchay <= 30) {
                uronVraga = (megacripUron * 1.3).toInt()
                tekushiyVragHp -= 10
                println("Мегакрип использует мега удар!")
            }
            hpIgrok -= uronVraga
            println("Мегакрип атакует! У вас осталось $hpIgrok HP")
        }
    }

    if (hpIgrok <= 0) {
        println("Вы проиграли! Попуск")
        return
    } else {
        println("Мегакрип проиграл!")
    }

    println("Вы встретили Чупапи")
    tekushiyVragHp = chupapiHp
    while (tekushiyVragHp > 0 && hpIgrok > 0) {
        println("Ваш ход (атака - 1)")
        val hod = readLine()
        if (hod == "1") {
            tekushiyVragHp -= uronIgrok
            println("Вы нанесли $uronIgrok урона!")
        }
        if (tekushiyVragHp > 0) {
            val sluchay = Random.nextInt(1, 101)
            var uronVraga = chupapiUron
            if (sluchay <= 30) {
                uronVraga = (chupapiUron * 1.3).toInt()
                tekushiyVragHp -= 10
                println("Чупапи использует мега удар!")
            }
            hpIgrok -= uronVraga
            println("Чупапи атакует! У вас осталось $hpIgrok HP")
        }
    }

    if (hpIgrok <= 0) {
        println("Вы проиграли! попуск")
    } else {
        println("Поздравляем! Вы прошли игру!")
    }
}

fun projeuko() {
    println("Projeuko сложность! Рулетка начинается...")

    val sluchay = Random.nextInt(1, 3)

    if (sluchay == 1) {
        println("Вы сразу умираете! Игра окончена.")
    } else {
        println("Вы делаете одну атаку и умираете!")
        println("Вы нанесли 999 урона!")
        println("Вы умерли! Игра окончена.")
    }
}