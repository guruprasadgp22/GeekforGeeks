/*
Problem: Smallest Window In A String Containing All The Characters Of Another String 1587115621
Difficulty: Hard
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/smallest-window-in-a-string-containing-all-the-characters-of-another-string-1587115621/1
*/

for(char ch: p.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int start = 0;
        int i = 0;
        int j = 0;
        int n = s.length();
        int minWin = Integer.MAX_VALUE;
        int count = p.length();
        
        while(j < n) {
            char ch = s.charAt(j);
            
            if(map.containsKey(ch) && map.get(ch) > 0) {
                count--;
            }
            
            map.put(ch, map.getOrDefault(ch, 0) - 1);
            
            while(count == 0) {
                int currWin = j - i+ 1;
                if(minWin > currWin) {
                    minWin = currWin;
                    start = i;
                }
                
                map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
                
                if(map.get(s.charAt(i)) > 0) {
                    count++;
                }