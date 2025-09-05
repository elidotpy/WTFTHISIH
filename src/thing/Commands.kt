package thing

import box
import getValue

sealed class Command(val name: String, val lambda: (args: List<String>) -> Unit)

class Meow : Command(
    "meow",
    lambda@{

    }
)