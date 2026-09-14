class Solution {
    val dirs = listOf(0 to 1, 0 to -1, 1 to 0, -1 to 0)
    fun islandsAndTreasure(grid: Array<IntArray>) {
        val rows = grid.size
        val cols = grid[0].size
        val q = ArrayDeque<Pair<Int, Int>>()
        
        for (row in 0 until rows) {
            for (col in 0 until cols) {
                if (grid[row][col]==0) q.add(row to col)
            }
        }

        while (q.isNotEmpty()) {
            val node = q.removeFirst()

            dirs.forEach {
                val nRow = node.first + it.first
                val nCol = node.second + it.second

                if (nRow in 0..rows-1 && nCol in 0..cols-1 && grid[nRow][nCol] > grid[node.first][node.second]+1) {
                    grid[nRow][nCol] = grid[node.first][node.second]+1
                    q.add(nRow to nCol)
                }
            }
        }
    }
}
