class Trie {
boolean isEndOfWord;
Trie[] children=new Trie[26];

        public Trie(){
            this.isEndOfWord=false;
            for(int i=0;i<26;i++){
                children[i]=null;
            }
            
        }
        
    
    public void insert(String word) {
        Trie crawl = this;
        for(char ch:word.toCharArray()){
           
            if(crawl.children[ch-'a']==null){
                crawl.children[ch-'a']=new Trie();
            }
            crawl = crawl.children[ch-'a'];
        }
        crawl.isEndOfWord = true;
            }
    
    public boolean search(String word) {
        Trie crawl =this;
        for(char ch:word.toCharArray()){
            
            if(crawl.children[ch-'a']==null){
                return false;
            }
            crawl = crawl.children[ch-'a'];
        }
         return crawl.isEndOfWord;
    }
    
    public boolean startsWith(String prefix) {
        Trie crawl = this;
        for(char ch:prefix.toCharArray()){
            
            if(crawl.children[ch-'a']==null){
                return false;
            }
            crawl = crawl.children[ch-'a'];
        }
         return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */