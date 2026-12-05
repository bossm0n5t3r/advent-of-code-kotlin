plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktfmt)
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(libs.kotlin.test.junit5)
    testImplementation(libs.junit.jupiter.api)
    testImplementation(libs.junit.jupiter.engine)
    testImplementation(libs.assertj.core)
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(
        libs.versions.jdk.version.get().toInt(),
    )
}

ktfmt {
    kotlinLangStyle()
}

tasks.register("newDay") {
    group = "aoc"
    description =
        "Creates DayNN.kt, DayNN.txt, and DayNNTest.kt. Usage: ./gradlew newDay -Pyear=2025 -Pday=7"

    val yearProperty = providers.gradleProperty("year")
    val dayProperty = providers.gradleProperty("day")
    val root = layout.projectDirectory

    doLast {
        val usage = "Usage: ./gradlew newDay -Pyear=2025 -Pday=7"
        val year =
            requireNotNull(yearProperty.orNull?.toIntOrNull()) {
                "Missing or invalid -Pyear. $usage"
            }
        val day =
            requireNotNull(dayProperty.orNull?.toIntOrNull()) { "Missing or invalid -Pday. $usage" }
        require(day in 1..25) { "-Pday must be between 1 and 25, but was $day" }

        val name = "Day${day.toString().padStart(2, '0')}"
        val pkg = "aoc$year"
        val solution = root.file("src/main/kotlin/$pkg/$name.kt").asFile
        val input = root.file("src/main/resources/$pkg/$name.txt").asFile
        val test = root.file("src/test/kotlin/$pkg/${name}Test.kt").asFile

        listOf(solution, input, test).forEach {
            check(!it.exists()) { "Already exists: ${it.relativeTo(root.asFile)}" }
        }

        solution.parentFile.mkdirs()
        solution.writeText(
            """
            |package $pkg
            |
            |import utils.Problem
            |import utils.runProblem
            |
            |/** --- Day $day: TODO --- */
            |object $name : Problem<Int, Int> {
            |    override val year = $year
            |    override val day = $day
            |
            |    override fun part1(input: List<String>): Int = TODO()
            |
            |    override fun part2(input: List<String>): Int = TODO()
            |}
            |
            |fun main() {
            |    $name.runProblem(0, 0)
            |}
            |"""
                .trimMargin(),
        )

        input.parentFile.mkdirs()
        input.writeText("")

        test.parentFile.mkdirs()
        test.writeText(
            """
            |package $pkg
            |
            |import kotlin.test.Test
            |import kotlin.test.assertEquals
            |import utils.part1
            |import utils.part2
            |
            |class ${name}Test {
            |    @Test
            |    fun part1() {
            |        assertEquals(0, $name.part1())
            |    }
            |
            |    @Test
            |    fun part2() {
            |        assertEquals(0, $name.part2())
            |    }
            |}
            |"""
                .trimMargin(),
        )

        println("Created ${solution.relativeTo(root.asFile)}")
        println("Created ${input.relativeTo(root.asFile)}")
        println("Created ${test.relativeTo(root.asFile)}")
    }
}
