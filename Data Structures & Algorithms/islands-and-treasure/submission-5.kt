class Solution {
    val dirs = listOf(1 to 0, -1 to 0, 0 to 1, 0 to -1)
    fun islandsAndTreasure(mat: Array<IntArray>) {
        val rows = mat.size
        val cols = mat[0].size
        val q = ArrayDeque<Pair<Int, Int>>()

        for (row in 0 until rows) {
            for (col in 0 until cols) {
                if (mat[row][col]==0) {
                    q.addLast(row to col)
                }
            }
        }

        while (q.isNotEmpty()) {
            val node = q.removeFirst()

            for (dir in dirs) {
                val nRow = node.first + dir.first
                val nCol = node.second + dir.second

                if (nRow in 0..rows-1 && nCol in 0..cols-1 && mat[nRow][nCol] > mat[node.first][node.second]+1) {
                        q.addLast(nRow to nCol)
                        mat[nRow][nCol] = mat[node.first][node.second]+1
                }
            }
        }
    }
}
