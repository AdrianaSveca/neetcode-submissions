class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> anagrams = new HashMap<String, ArrayList<String>>();

        for (int i = 0; i < strs.length; i++) {
            char[] characters = strs[i].toCharArray();
            Arrays.sort(characters);
            String sortedWord = new String(characters);



            if (!anagrams.containsKey(sortedWord)) {
                ArrayList<String> group = new ArrayList<>();
                group.add(strs[i]);
                anagrams.put(sortedWord, group);
            } else {
                anagrams.get(sortedWord).add(strs[i]);
                
            }
            
        }
        return new ArrayList<>(anagrams.values());
    }
}
