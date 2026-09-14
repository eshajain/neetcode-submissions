class Solution {

    fun encode(strs: List<String>): String {
        if (strs.size == 0) return ""
        val l = StringBuilder()
        return strs.map{
            l.append(it)
            it.length
        }.joinToString(",")+"#"+l.toString()
    }

    fun decode(str: String): List<String> {
        if (str.length==0) return emptyList()
        val parts = str.split("#", limit=2)
        val sizes = parts[0].split(",")
        var i = 0
        val l = mutableListOf<String>()
        for (size in sizes) {
            l.add(parts[1].substring(i, size.toInt()+i))
            i += size.toInt()
        }
        return l
    }
}
