fun manageMarines(marineList: ArrayList<SpaceMarine>) {
    while (true) {
        println("\n=== MANAGE SPACE MARINES ===")
        println("1. Add Marines")
        println("2. List Marines")
        println("3. Edit Marines")
        println("4. Delete Marines")
        println("5. Show Marine Detail")
        println("0. Back")
        print("Choose: ")

        val choice = readLine().toString()
        when (choice) {
            "1" -> addMarines(marineList)
            "2" -> listMarines(marineList)
            "3" -> editMarines(marineList)
            "4" -> deleteMarines(marineList)
            "5" -> showMarineDetail(marineList)
            "0" -> break
            else -> println("Invalid choice! Please try again.")
        }
    }
}

fun addMarines(marineList: ArrayList<SpaceMarine>) {
    listMarines(marineList)

    val maxIdNum = marineList.map { it.id.replace("SM-", "").toIntOrNull() ?: 0 }.maxOrNull() ?: 0 //buat dapat angka saja dari ID unik
    val newId = "SM-${maxIdNum + 1}" //otomatis bikin id dengan format unik dari maximum angka yang ada di list

    print("Insert marine name: ")
    val newName = readLine().toString()
    if (newName.isEmpty()) {
        println("Name is empty! Please try again.")
        return
    }

    print("Insert marine age (press enter if unknown): ")
    val inputAge = readLine()
    val newAge: Int? = when {
        inputAge.isNullOrEmpty() -> null //kalau inputAge null atau kosong keluarannya null
        inputAge.toIntOrNull() != null -> inputAge.toInt() //kalau inputAge nya integer dan bukan null jadi nilai newAge
        else -> {
            println("Invalid Age Input!")
            return
        }
    }

    print("Insert marine rank: ")
    val newRank = readLine().toString()
    if (newRank.isEmpty()) {
        println("Rank is empty! Please try again.")
        return
    }

    print("Insert marine chapter: ")
    val newChapter = readLine().toString()
    if (newChapter.isEmpty()) {
        println("Chapter is empty! Please try again.")
        return
    }

    val newMarine = SpaceMarine(newId, newName, newAge, newRank, newChapter)
    marineList.add(newMarine)
    println("The new marine has been added.")
}

fun listMarines(marineList: ArrayList<SpaceMarine>) {
    println("\n=== SPACE MARINES ===")
    println("Marine ID".padEnd(13) + "Marine Name".padEnd(23) + "Marine Age".padEnd(15) + "Marine Rank".padEnd(20) + "Marine Chapter")
    for (marine in marineList) {
        println(marine.id.padEnd(13) + marine.name.padEnd(23) + (marine.age?.toString() ?: "Unknonw").padEnd(15) + marine.rank.padEnd(20) + marine.chapter)
    }
}

fun editMarines(marineList: ArrayList<SpaceMarine>) {
    print("\nEdit marine ID: ")
    val id = readLine().toString()

    val marine = marineList.find { it.id == id }
    if (marine == null) {
        println("Invalid id! Please try again.")
    } else {
        while (true){
            println("Editing marine ID: ${id}. What do you want to edit?")
            println("1. Age")
            println("2. Rank")
            println("0. Cancel")
            print("Choose: ")

            val choice = readLine().toString()
            when (choice) {
                "1" -> editMarineAge(marine)
                "2" -> editMarineRank(marine)
                "0" -> break
                else -> println("Invalid choice! Please try again.")
            }
        }
    }
}

fun editMarineAge(marine: SpaceMarine) {
    print("\nInsert new marine age (press enter if unknown): ")
    val inputAge = readLine()
    val newAge: Int? = when {
        inputAge.isNullOrEmpty() -> null
        inputAge.toIntOrNull() != null -> inputAge.toInt()
        else -> {
            println("Invalid Age Input!")
            return
        }
    }

    marine.age = newAge
    println("The marine's age has been edited.")
}

fun editMarineRank(marine: SpaceMarine) {
    print("\nInsert new marine rank: ")
    val newRank = readLine().toString()

    if (newRank.isEmpty()) {
        println("Rank is empty! Please try again.")
        return
    }

    marine.rank = newRank
    println("The marine's rank has been edited.")
}

fun deleteMarines(marineList: ArrayList<SpaceMarine>) {
    print("\nDelete marine ID: ")
    val id = readLine().toString()

    val remove = marineList.removeIf { it.id == id }

    if (remove) {
        println("The marine with the ID ${id} has been removed.")
    } else {
        println("The id ${id} is not in the list.")
    }
}

fun showMarineDetail(marineList: ArrayList<SpaceMarine>) {
    print("\nMarine ID: ")
    val id = readLine().toString()

    val marine = marineList.find { it.id == id }
    if (marine != null) {
        println("\n=== MARINE DETAIL ===")
        println("Marine ID      : ${marine.id}")
        println("Marine Name    : ${marine.name}")
        println("Marine Age     : ${marine.age ?: "Unknonw"}")
        println("Marine Rank    : ${marine.rank}")
        println("Marine Chapter : ${marine.chapter}")
    } else {
        println("The marine with the id ${id} is not in the list.")
    }
}