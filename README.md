# WHATEVER THE FUCK THIS IS HONESTLY
#### the best language ever

## FEATURES
* TURING COMPLETENESS
* ASSEMBLY LOOKING SYNTAX
* VARIABLES
* CATS
* BOXES (incredible)
* COMMENTS
## HOW TO USE

`NOTE` is a comment.
```
NOTE this is a comment!
```

### VARIABLES!

`VARIABLE` is a *dynamic* variable.

```
VARIABLE name value
```

that means its type can change whenever you want.

```
NOTE type: "WOOL"
VARIABLE name value

NOTE type: "PURR"
VARIABLE name 123
```

`PURR` is a variable of type PURR.
PURR is literally just Int.

```PURR name 512512```

`WOOL` is a variable of type WOOL.
which is, string.

```WOOL name "Bob"```

now, you don't really need the ", but it is recommended. just for readability.

```WOOL name Bob```
these are equivalent.

oh, btw, you can't have spaces in strings lol

you can put values of other variables inside variables with $.

```
WOOL name Bob
WOOl sameName $name
```

## HOW IT WORKS

now, the interpreter is a cat in a box. Please, don't put too many variables in the box.
It doesn't have a lot of space in there.

Because of that, you can only have 10 variables in the box.
When a variable is created, it is automatically put in the box.

To remove it from the box, use `FLOOR`.

`FLOOR name`

now, the variable is on the floor!
But, the cats can't reach the variable when it's on the floor, so, to use it, you have to put it back in the box.

`BOX name`.

## VARIABLE NAMING

it can be LITERALLY anything, as long as it doesn't contain spaces.

```
VARIABLE lmao,this-is_totally=valid 123
```

this is possible due to the fact that the interpreter tokenizes based on... spaces.

## Printing things!

`PRINT` prints a line with the VALUE of a variable.
```
PRINT name
-> Bob(\n)
```

`MEOW` prints a line with whatever is in front of it. No exceptions.

```
MEOW i love printing things $name
-> i love printing things $name(\n)
```

to make it NOT print a line, just use the "no_nl" modifier.

```
MEOW no_nl i love printing things $name
-> i love printing things
```

```
PRINT no_nl name
-> Bob
```

## GOING TO PLACES or something idk

`CAT` places a cat in a specific line. by placing a cat, you can go and `PET` it later, returning to that line, and continuing from there.

You can create loops from that.

```
CAT start_loop
MEOW im in a loop help
PET start_loop
-> im in a loop help
im in a loop help
im in a loop help...
```

## CONDITION
- without an s, because there's only "if"

`IF` this one is... complex.

```
IF variable1 = variable2 MEOW THEY'RE EQUAL!
```

operators you can use:

`=`- check equality

`>`- check if bigger

`<`- check if smaller

`>=` - check if bigger or equality

`<=` - check if smaller or equality

if variable1 is equal to variable2, then "THEY'RE EQUAL!" will be outputted.

## ADDING

`ADD variable1 variable2 outputvariable`

this adds variable1 and variable2 and puts it on outputvariable.
there's not much to talk about here.

## Errors
* `"THE CATS IN THE BOX HAVEN'T BEEN ABLE TO FIND THE VARIABLE '[variable]'. NOW THEY'RE SAD. YOU MONSTER."`

That means that you have passed a variable that doesn't exist, and now the cats are sad. You're a monster.

How could you.

You told them to get a variable that doesn't exist?

Even when knowing that they love getting variables?

You're a sadistic freak.

(Or maybe you just forgot how it's written. In that case, it's fine.)

(Still, it's on you for creating the variable `this,is,a,very,fun,variable-that-i-!TOTALLY-won't-forget-how-to,write` and forgetting how to write it.)

* `"VARIABLE [variable] IS NOT OF TYPE PURR."`

How the HELL do you expect the cat to add a fucking string?