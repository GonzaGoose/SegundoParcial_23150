package com.example.studyenough.componentes

class ModelList {
    fun getstuff():List<Model>{
        var beautifulList=mutableListOf<Model>()
        beautifulList.add(Model(nombre = "Gonzalo", carrera = "Muerto"))

        return beautifulList
    }
}