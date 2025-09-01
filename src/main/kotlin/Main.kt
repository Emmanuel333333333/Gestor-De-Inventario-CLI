package inventario

fun main() {
    // 2. Crea una lista de al menos 5 empleados
    val empleados = listOf(
        Empleado("Lina", 25, 5300.0, "Ventas"),
        Empleado("Pepe", 40, 2780.0, "TI"),
        Empleado("Cristian", 25, 4150.0, "Ventas"),
        Empleado("Nicole", 22, 3400.0, "Marketing"),
        Empleado("Sergio", 35, 3250.0, "TI")
    )

    println("📋 Lista completa de empleados:")
    empleados.forEach { println(it) }

    // 3. Filtrar mayores de 30 años
    val mayores30 = empleados.filter { it.edad > 30 }
    println("\n🔎 3. Filtrar mayores de 30 años:")
    mayores30.forEach { println(it) }

    // 4. Agrupar por departamento
    val porDepartamento = empleados.groupBy { it.departamento }
    println("\n📂 4. Agrupar por departamento:")
    porDepartamento.forEach { (depto, lista) ->
        println("Departamento: $depto")
        lista.forEach { println(" - ${it.nombre}, ${it.edad} años") }
    }

    // 5. Calcular salario promedio por departamento
    println("\n💰 5. Salario promedio por departamento:")
    porDepartamento.forEach { (depto, lista) ->
        val promedio = lista.map { it.salario }.average()
        println("Departamento: $depto → Promedio: $promedio")
    }

    // 6. Convertir lista en mapa nombre → salario
    val mapaNombreSalario = empleados.associate { it.nombre to it.salario }
    println("\n🗺️ 6. Convertir lista en mapa nombre → salario:")
    println(mapaNombreSalario)
}