import kotlin.concurrent.thread

fun main() {
    // main thread

    println("Thread : ${Thread.currentThread().name}")

    thread {
        println("Thread : ${Thread.currentThread().name}")
        Thread.sleep(1000)
        println("After Thread : ${Thread.currentThread().name}")

    }


    println("Main Thread end : ${Thread.currentThread().name}")

}