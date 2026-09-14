class Solution {
    val dirs = listOf<Pair<Int,Int>>(
        0 to 1,
        1 to 0,
        0 to -1,
        -1 to 0
    )
    fun islandsAndTreasure(grid: Array<IntArray>) {
        val q = ArrayDeque<Pair<Int, Int>>()
        val rows = grid.size
        val cols = grid[0].size

        for (row in 0 until rows) {
            for (col in 0 until cols) {
                if (grid[row][col]==0) {
                    q.add(row to col)
                }
            }
        }

        while (q.isNotEmpty()) {
            val node = q.removeFirst()
            for (dir in dirs) {
                val nr = node.first + dir.first
                val nc = node.second + dir.second

                if (nr in 0..rows-1 && nc in 0..cols-1 && grid[nr][nc]!=-1 && grid[nr][nc] > grid[node.first][node.second]+1) {
                    grid[nr][nc] = grid[node.first][node.second]+1
                    q.add(nr to nc)
                }
            }
        }

        return
    }
}
