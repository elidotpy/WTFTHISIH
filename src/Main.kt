import thing.*
import java.io.File


var box = hashMapOf<String, Token>(
    "TRUE" to IntToken(0),
    "FALSE" to IntToken(1)
)

var floor = hashMapOf<String, Token>(

)

fun toToken(what: String?): Token {
    if (what == null) {
        return IntToken(0)
    }

    if (what.startsWith("$")) {
        return box[what] ?: IntToken(0)
    }

    if (what.startsWith("\"") && what.endsWith("\"")) {
        return StringToken(what.drop(1).dropLast(1))
    }

    try {
        return IntToken(what.toInt())
    } catch (e: Exception) {

    }

    return StringToken(what)
}

inline fun <reified T: Any> getValue(what: Token?): T? {
    if (what == null) {
        return null
    }
    return (what.value as T)
}

fun main() {
    val file = File("main.what")

    file.bufferedReader().useLines { lines ->

        lines.forEach { line ->

            val things = line.split(" ").toMutableList()
            when (things[0].lowercase()) {
                "variable" -> {
                    if (box.keys.size > 10) {
                        throw Exception("THE BOX IS FULL. PLEASE, DON'T DO THIS TO THE CATS. IT'S VERY CLUTTERED IN THERE.")
                    }
                    box[things[1]] = toToken(things[2])
                }
                "purr" -> {
                    box[things[1]] = IntToken(things[2].toInt())
                }
                "wool" -> {
                    box[things[1]] = StringToken(things[2])
                }
                "floor" -> {
                    floor[things[1]] = box[things[1]]!!
                    box.remove(things[1])
                }
                "box" -> {
                    box[things[1]] = floor[things[1]]!!
                    floor.remove(things[1])
                }
                "note" -> {
                    // absolutely breathtaking implementation right here
                }
                "add" -> {
                    if (!box.contains(things[1])) {
                        throw ToyNotFoundException("THE CATS IN THE BOX HAVEN'T BEEN ABLE TO FIND THE TOY '${things[1]}'. NOW THEY'RE SAD. YOU MONSTER.")
                    }

                    if (!box.contains(things[2])) {
                        throw ToyNotFoundException("THE CATS IN THE BOX HAVEN'T BEEN ABLE TO FIND THE TOY '${things[2]}'. NOW THEY'RE SAD. YOU MONSTER.")
                    }

                    if (box[things[1]] !is IntToken) {
                        throw IncorrectTypeException("VARIABLE ${things[2]} IS NOT OF TYPE PURR.")
                    }

                    if (box[things[2]] !is IntToken) {
                        throw IncorrectTypeException("VARIABLE ${things[2]} IS NOT OF TYPE PURR.")
                    }

                    box[things[3]] = toToken(
                        (getValue<Int>(box[things[1]])!! + getValue<Int>(box[things[2]])!!).toString()
                    )
                }
                "print" -> {
                    when (things[1]) {
                        "no_nl" -> {
                            print(getValue<Any>(box[things.drop(1)[1]]))
                        }
                        else -> {
                            println(getValue<Any>(box[things[1]]))
                        }
                    }
                }
                "meow" -> {
                    when (things[1]) {
                        "GOODBYE" -> {
                            return@useLines
                        }
                        "no_nl" -> {
                            print(things.drop(2).joinToString(" "))
                        }
                        else -> {
                            println(things.drop(1).joinToString(" "))
                        }
                    }
                }
            }
        }
    }
}