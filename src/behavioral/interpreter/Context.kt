package behavioral.interpreter

// Context of the pattern
class Context {
    private val map: MutableMap<String, Int> = mutableMapOf()

    fun put(x: String, y:Int){
        map[x] = y
    }

    fun get(x: String) : Int = map[x] ?: 0
}