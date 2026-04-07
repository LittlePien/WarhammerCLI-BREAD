class MainManager(){
    val marineList: ArrayList<SpaceMarine> = ArrayList()
    val missionList: ArrayList<Mission> = ArrayList()

    fun runProgram(){
        initializeData()
        showInitialData()
        mainMenu()
    }

    fun initializeData(){
        marineList.add(SpaceMarine("SM-1", "Varren Tane", 84, "Battle-Brother", "Ultramarines"))
        marineList.add(SpaceMarine("SM-2", "Balthazar Thorne", 310, "Captain", "Blood Angels"))
        marineList.add(SpaceMarine("SM-3", "Malachai Voss", 540, "Chaplain", "Imperial Fists"))
        marineList.add(SpaceMarine("SM-4", "Bjorn Stormwolf", 180, "Neophyte", "Space Wolves"))
        marineList.add(SpaceMarine("SM-5", "Castor Lucian", 110, "Sergeant", "Ultramarines"))
        marineList.add(SpaceMarine("SM-6", "Dante Valerius", 250, "Lieutenant", "Blood Angels"))

        missionList.add(Mission("M-1", "Operation Iron Veil", "Secure a \"Null-Core\" from a silent Mechanicus station before Necron harvesters reach it.", "Ruthless", marineList))
        missionList.add(Mission("M-2", "Siren's Silence", "Silence a heretical vox-relay broadcasting warp-tainted scrapcode across the sub-sector.", "Average", marineList))
    }

    fun showInitialData(){
        println("=== SPACE MARINES ===")
        println("Marine ID".padEnd(13) + "Marine Name".padEnd(23) + "Marine Age".padEnd(15) + "Marine Rank".padEnd(20) + "Marine Chapter")
        for (marine in marineList) {
            println(marine.id.padEnd(13) + marine.name.padEnd(23) + (marine.age?.toString() ?: "Unknown").padEnd(15) + marine.rank.padEnd(20) + marine.chapter)
        }

        println("\n=== MISSIONS ===")
        println("Mission ID".padEnd(13) + "Mission Name".padEnd(23) + "Mission Difficulty".padEnd(23) + "Mission Status")
        for (mission in missionList) {
            println(mission.missionID.padEnd(13) + mission.missionName.padEnd(23) + mission.missionDiff.padEnd(23) + mission.missionStatus)
        }
    }

    fun mainMenu(){
        while (true) {
            println("\n=== MAIN MENU ===")
            println("1. Manage Space Marines")
            println("2. Manage Missions")
            println("0. Exit")
            print("Choose: ")

            val choice = readLine().toString()
            when (choice) {
                "1" -> manageMarines(marineList)
                "2" -> manageMission(missionList, marineList)
                "0" -> break
                else -> println("Invalid choice! Please try again.")
            }
        }
    }
}