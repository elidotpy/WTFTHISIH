import thing.*
import java.io.File
import kotlin.system.exitProcess


var box = hashMapOf<String, Token>(
    "TRUE" to IntToken(0),
    "FALSE" to IntToken(1)
)

var checkpoints = hashMapOf<String, Int>()

var floor = HashMap<String, Token>()

var lineIndex = -1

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

fun processCommand(opcode: String, args: List<String>) {
    when (opcode) {
        "variable" -> {
            if (box.keys.size == 10) {
                throw Exception("THE BOX IS FULL. PLEASE, DON'T DO THIS TO THE CATS. IT'S VERY CLUTTERED IN THERE.")
            }
            box[args[0]] = toToken(args[1])
        }
        "purr" -> {
            box[args[0]] = IntToken(args[1].toInt())
        }
        "wool" -> {
            box[args[0]] = StringToken(args[1])
        }
        "floor" -> {
            floor[args[0]] = box[args[0]]!!
            box.remove(args[0])
        }
        "box" -> {
            box[args[0]] = floor[args[0]]!!
            floor.remove(args[0])
        }
        "note" -> {
            // absolutely breathtaking implementation right here
        }
        "cat" -> {

        }
        "add" -> {
            if (!box.contains(args[0])) {
                throw ToyNotFoundException("THE CATS IN THE BOX HAVEN'T BEEN ABLE TO FIND THE VARIABLE '${args[0]}'. NOW THEY'RE SAD. YOU MONSTER.")
            }

            if (!box.contains(args[1])) {
                throw ToyNotFoundException("THE CATS IN THE BOX HAVEN'T BEEN ABLE TO FIND THE VARIABLE '${args[1]}'. NOW THEY'RE SAD. YOU MONSTER.")
            }

            if (box[args[0]] !is IntToken) {
                throw IncorrectTypeException("VARIABLE ${args[1]} IS NOT OF TYPE PURR.")
            }

            if (box[args[1]] !is IntToken) {
                throw IncorrectTypeException("VARIABLE ${args[1]} IS NOT OF TYPE PURR.")
            }

            box[args[2]] = toToken(
                (getValue<Int>(box[args[0]])!! + getValue<Int>(box[args[1]])!!).toString()
            )
        }
        "print" -> {
            when (args[0]) {
                "no_nl" -> {
                    print(getValue<Any>(box[args.drop(1)[1]]))
                }
                else -> {
                    println(getValue<Any>(box[args[0]]))
                }
            }
        }
        "meow" -> {
            when (args[0]) {
                "GOODBYE" -> {
                    exitProcess(0)
                }
                "no_nl" -> {
                    print(args.drop(1).joinToString(" "))
                }
                else -> {
                    println(args.drop(0).joinToString(" "))
                }
            }
        }
        "if" -> {
            val toCompare = box[args[2]]!!.value
            val beingCompare = box[args[0]]!!.value
            if (toCompare is Int && beingCompare is Int){
                if(
                    when (args[1]) {
                        "=" -> {
                            beingCompare == toCompare
                        }
                        ">" -> {
                            beingCompare > toCompare
                        }
                        "<" -> {
                            beingCompare < toCompare
                        }
                        ">=" -> {
                            beingCompare >= toCompare
                        }
                        "<=" -> {
                            beingCompare <= toCompare
                        }
                        else -> false
                    }
                    )
                {
                    processCommand(args[3], args.drop(4))
                }
            }
        }
        "pet" -> {
            lineIndex = checkpoints[args[0]]!!
        }
    }
}

fun main() {
    val file = File("main.what")
    file.bufferedReader().useLines { lines ->
        val lines = lines.toList()

        for (line in lines.withIndex()) {
            if (line.value.split(" ")[0].lowercase() == "cat") {
                checkpoints[line.value.trim().split(" ")[1]] = line.index - 1
            }
        }

        while (lineIndex < lines.size - 1) {
            lineIndex += 1

            val line = lines[lineIndex].trim().split(" ")

            processCommand(line[0].lowercase(), line.drop(1))

        }
    }
}