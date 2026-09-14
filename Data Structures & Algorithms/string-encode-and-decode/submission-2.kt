class Solution {

    fun encode(strs: List<String>): String {
        val l = strs.map{
            it.length.toString()
        }.toList()
        return l.joinToString(",") + "#" + strs.joinToString("")
    }

    fun decode(str: String): List<String> {
        if (str.isEmpty()) return emptyList()

        val parts = str.split("#", limit = 2)
        val sizes = parts[0].split(",")
        val res = mutableListOf<String>()
        var i = 0
        for (sz in sizes) {
            if (sz.isEmpty()) continue
            val length = sz.toInt()
            res.add(parts[1].substring(i, i+length))
            i+=length
        }

        return res
    }
}
