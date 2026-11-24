class Solution {
    
        
        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            String word = null;
        }

        private TrieNode root = new TrieNode();
        private List<String> result = new ArrayList<>();

        private void insert(String word){
            TrieNode curr = root;

            for(char c : word.toCharArray()){
                int index  = c - 'a';

                if(curr.children[index] == null){
                    curr.children[index] = new TrieNode();
                }

                curr = curr.children[index];
            }
            curr.word = word;
        }

        public List<String> findWords(char[][] board, String[] words) {
            
            for (String word : words){
                insert(word);
            }

            for(int r = 0; r < board.length; r++){
                for(int c = 0; c < board[0].length; c++){
                    dfs(board, r, c, root);
                }
            }

            return result;
        }

        private void dfs(char[][] board, int r, int c, TrieNode node) {

            if(r < 0 || r >= board.length ||
                c < 0 || c >= board[0].length ||
                board[r][c] == '#'){
                return;
                }

            char ch = board[r][c];
            int index = ch - 'a';

            if (node.children[index] == null){
                return;
                }
            
            node = node.children[index];

            if(node.word != null){
                result.add(node.word);
                node.word = null;
            }

            board[r][c] = '#';

            dfs(board, r+1, c, node);
            dfs(board, r-1, c, node);
            dfs(board, r, c-1,node);
            dfs(board,r,c+1,node);


            board[r][c] = ch;

            

        }

      /*  private boolean isLeaf(TrieNode node) {
            for(TrieNode child : node.children) {
                if (child != null) {
                    return false;
                }
            }
            return true; 
        }*/
}
