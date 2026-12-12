# kotlin-demo

A small Kotlin program with a bug on purpose: VIP customers get far too much discount, and an
unknown coupon fails without saying which one. It uses data classes, an `object`, an extension
function, `when`, `map` and `let`.

    kotlinc -jvm-target 17 -d out src/Main.kt
    java -cp out:$KOTLIN_HOME/lib/kotlin-stdlib.jar demo.MainKt

Watch it through Lupa by putting `lupa run` in front of the `java` command. File-level functions
live in the class `demo.MainKt`.
