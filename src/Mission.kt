class Mission(val missionID: String, val missionName: String, val missionDesc: String?, val missionDiff: String, val spaceMarine: ArrayList<SpaceMarine>) {
    init {
        val validDiff = listOf("Minimal", "Average", "Substantial", "Ruthless", "Lethal", "Absolute")
        require(missionDiff in validDiff){
            "Invalid mission diff: $missionDiff"
        }
    }

    var missionStatus: String = "Recruiting"
        set(value) {
            val validStatus = listOf("Recruiting", "Deployment", "On Going", "Successful", "Failure")
            require(value in validStatus){
                "Invalid mission status: $value"
            }

            var currentIndex = validStatus.indexOf(field)
            var newIndex = validStatus.indexOf(value)
            require(newIndex > currentIndex){
                "Invalid mission status, can not go back to previous status."
            }

            field = value
        }

    var requiredPersonnel: Int = 1
        set(value) {
            require(value in 1..4){
                "Invalid required personnel. Must be between 1 and 4!"
            }

            field = value
        }

    var assignedPersonnel: List<String>? = null
        set(value) {
            if (value != null) {
                require(value.size <= requiredPersonnel){
                    "The assigned personnel cannot exceed ${requiredPersonnel}!"
                }

                for (id in value){
                    require(spaceMarine.any(){it.id == id}) {
                        "Assigned personnel $id does not exist!"
                    }
                }
            }
            field = value
        }
    }