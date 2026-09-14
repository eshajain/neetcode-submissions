class Solution {

    fun encode(strs: List<String>): String {
         val l = strs.map{
            it.length.toString()
        }.toList()
        return l.joinToString(",") + "#" + strs.joinToString("")
    }

    fun decode(str: String): List<String> {
        if (str.isEmpty()) return emptyList()
        val parts = str.split("#",limit = 2)
        val sizes = parts[0].split(",")
        val ans = mutableListOf<String>()
        var i = 0
        for (size in sizes) {
            if (size.isEmpty()) continue
            val length = size.toInt()
            ans.add(parts[1].substring(i, i+length))
            i+=length
        }

        return ans
    }
}
