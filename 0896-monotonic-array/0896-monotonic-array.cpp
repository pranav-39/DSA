class Solution {
public:
    bool isMonotonic(vector<int>& nums) {
        bool isAscending= true;
        bool isDescending=true;
        for(int i=0;i<nums.size()-1;i++){
            if (nums[i]>nums[i+1]){
                isAscending=false;
            }else if (nums[i]<nums[i+1]){
                isDescending=false;
            }
        }
        return isAscending || isDescending;
        
    }
};