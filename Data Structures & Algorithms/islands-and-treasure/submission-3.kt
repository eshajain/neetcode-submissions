class Solution {
    val dirs = listOf(0 to 1, 0 to -1, 1 to 0, -1 to 0)
    fun islandsAndTreasure(grid: Array<IntArray>) {
        val rows = grid.size
        val cols = grid[0].size
        val q = ArrayDeque<Pair<Int, Int>>()

        for (row in 0 until rows) {
            for (col in 0 until cols) {
                if (grid[row][col]==0) {
                    q.addLast(row to col)
                }
            }
        }

        while(q.isNotEmpty()) {
            val node = q.removeFirst()
            for (dir in dirs) {
                val row = node.first + dir.first
                val col = node.second + dir.second
                if (row in 0..rows-1 && col in 0..cols-1 && grid[row][col]>grid[node.first][node.second]+1){
                    q.addLast(row to col)
                    grid[row][col] = grid[node.first][node.second]+1
                }
            }
        }     
    }
}
