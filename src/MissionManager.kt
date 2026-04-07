fun manageMission(missionList: ArrayList<Mission>, marineList: ArrayList<SpaceMarine>) {
    while (true) {
        println("\n=== MANAGE MISSION ===")
        println("1. Add Mission")
        println("2. List Mission")
        println("3. Edit Mission")
        println("4. Delete Mission")
        println("5. Show Mission Detail")
        println("0. Back")
        print("Choose: ")

        val choice = readLine().toString()
        when (choice) {
            "1" -> addMission(missionList, marineList)
            "2" -> listMission(missionList)
            "3" -> editMission(missionList)
            "4" -> deleteMission(missionList)
            "5" -> showMissionDetail(missionList)
            "0" -> break
            else -> println("Invalid choice! Please try again.")
        }
    }
}

fun addMission(missionList: ArrayList<Mission>, marineList: ArrayList<SpaceMarine>) {
    val maxIdNum = missionList.map { it.missionID.replace("M-", "").toIntOrNull() ?: 0 }.maxOrNull() ?: 0
    val newId = "M-${maxIdNum + 1}"

    print("Insert mission name: ")
    val newName = readLine().toString()
    if (newName.isEmpty()) {
        println("Name is empty! Please try again.")
        return
    }

    print("Insert mission description (press enter if classified): ")
    val inputDesc = readLine()
    val newDesc: String? = if (inputDesc.isNullOrEmpty()) {
        null
    } else {
        inputDesc
    }

    print("Insert mission difficulty (Minimal/Average/Substantial/Ruthless/Lethal/Absolute): ")
    val newDiff = readLine().toString()
    try {
        val newMission = Mission(newId, newName, newDesc, newDiff, marineList)
        missionList.add(newMission)
        println("The new mission has been added.")
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }
}

fun editMission(missionList: ArrayList<Mission>) {
    print("\nEdit mission ID: ")
    val id = readLine().toString()

    val mission = missionList.find { it.missionID == id }
    if (mission == null) {
        println("Invalid id! Please try again.")
    } else {
        while (true){
            println("\nEditing mission ID: ${id}. What do you want to edit?")
            println("1. Status")
            println("2. Required Personnel")
            println("3. Assigned Personnel")
            println("0. Cancel")
            print("Choose: ")

            val choice = readLine().toString()
            when (choice) {
                "1" -> editMissionStatus(mission)
                "2" -> editRequiredPersonnel(mission)
                "3" -> editAssignedPersonnel(mission)
                "0" -> break
                else -> println("Invalid choice! Please try again.")
            }
        }
    }
}

fun editRequiredPersonnel(mission: Mission) {
    print("\nInsert new Required Personnel: ")
    val inputReqPersonnel = readLine()
    val newReqPersonnel: Int = when {
        inputReqPersonnel.isNullOrEmpty() -> {
            println("Required Personnel cannot be empty!")
            return
        }
        inputReqPersonnel.toIntOrNull() != null -> inputReqPersonnel.toInt()
        else -> {
            println("Invalid Input!")
            return
        }
    }

    try {
        mission.requiredPersonnel = newReqPersonnel
        println("The required personnel has been updated to $newReqPersonnel")
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }
}

fun editMissionStatus(mission: Mission) {
    print("\nInsert new mission status (Recruiting, Deployment, On Going, Successful, Failure): ")
    val newStatus = readLine().toString()

    if (newStatus.isEmpty()) {
        println("Status given is empty! Please try again.")
        return
    }

    try {
        mission.missionStatus = newStatus
        println("The mission has been updated to $newStatus")
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }
}

fun editAssignedPersonnel(mission: Mission) {
    println("\nAssigned Personnel: ${mission.assignedPersonnel}")
    print("Assign marine ID separated by coma (press enter to clear): ")
    val input = readLine()

    if (input.isNullOrEmpty()) {
        mission.assignedPersonnel = null
        println("Assigned Personnel has been cleared.")
    } else {
        val idList = input.split(",").map { it.trim() }

        try {
            mission.assignedPersonnel = idList
            println("The marines has been assigned.")
        } catch (e: IllegalArgumentException) {
            println(e.message)
        }
    }
}

fun listMission(missionList: ArrayList<Mission>) {
    println("\n=== MISSIONS ===")
    println("Mission ID".padEnd(13) + "Mission Name".padEnd(23) + "Mission Difficulty".padEnd(23) + "Mission Status")
    for (mission in missionList) {
        println(mission.missionID.padEnd(13) + mission.missionName.padEnd(23) + mission.missionDiff.padEnd(23) + mission.missionStatus)
    }
}

fun deleteMission(missionList: ArrayList<Mission>) {
    print("Delete mission ID: ")
    val id = readLine().toString()

    val remove = missionList.removeIf { it.missionID == id }

    if (remove) {
        println("The mission with the ID ${id} has been removed.")
    } else {
        println("The id ${id} is not in the list.")
    }
}

fun showMissionDetail(missionList: ArrayList<Mission>) {
    print("Mission ID: ")
    val id = readLine().toString()

    val mission = missionList.find { it.missionID == id }
    if (mission != null) {
        println("\n=== Mission DETAIL ===")
        println("Mission ID         : ${mission.missionID}")
        println("Mission Name       : ${mission.missionName}")
        println("Mission Desc       : ${mission.missionDesc ?: "Classified"}")
        println("Mission Diff       : ${mission.missionDiff}")
        println("Mission Status     : ${mission.missionStatus}")
        println("Required Personnel : ${mission.requiredPersonnel}")
        println("Assigned Personnel : ${mission.assignedPersonnel ?: "Empty"}")
    } else {
        println("The mission with the id ${id} is not in the list.")
    }
}