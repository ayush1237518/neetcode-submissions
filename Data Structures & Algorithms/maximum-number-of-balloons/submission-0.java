class Solution {
    public int maxNumberOfBalloons(String text) {
        int count = 0;
        int max = 0;
        int b=0, a=0, l=0, o=0, n=0;
        for(int i=0;i<text.length();i++){
            char ch = text.charAt(i);
            if(ch == 'b'){
                b++;
                count++;
            }else if(ch == 'a'){
                a++;
                count++;
            }else if(ch == 'l'){
                l++;
                count++;
            }else if(ch == 'o'){
                o++;
                count++;
            }else if(ch == 'n'){
                n++;
                count++;
            }
        }
         max = Math.min(b, Math.min(a, Math.min(l/2, Math.min(o/2, n))));
        return max;
    }
}