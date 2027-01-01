class Solution {
    fun stringMatching(words: Array<String>): List<String> {
        val result = mutableListOf<String>()

        for (word in words) {
            for (other in words) {
                if (word.length < other.length && other.contains(word)) {
                    result.add(word)
                    break
                }
            }
        }

        return result
    }
}
