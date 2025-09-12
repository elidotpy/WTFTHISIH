import java.io.File


val box = hashMapOf<String, Variable>()
val floor = hashMapOf<String, LiteralToken>()
var line = 0

val cats = hashMapOf<String, Int>()

fun main() {
    val file = File("main.what")
    val tokens = tokenize(file.readText())

    execute(tokens)
}