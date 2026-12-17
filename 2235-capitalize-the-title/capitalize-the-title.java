class Solution {
    public String capitalizeTitle(String title) {
        String[] words=title.toLowerCase().split(" ");
        StringBuilder result=new StringBuilder();

        for(String word : words){

            if(word.length()>2){
                word = Character.toUpperCase(word.charAt(0))+word.substring(1);
            }
            result.append(word).append(" ");
        }
        return result.toString().trim();
    }
}