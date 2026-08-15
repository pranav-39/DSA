class Solution {
public:
    int maxPower(string s) {
        int curr=1;
        int maxcount=1;
        for(int i=0;i<s.length()-1;i++){
            if (s[i]==s[i+1]){
                curr+=1;
                maxcount=max(maxcount,curr);
            }
            else if (s[i]!=s[i+1]){
                curr=1;
            }

        }
        return maxcount;
        
    }
};