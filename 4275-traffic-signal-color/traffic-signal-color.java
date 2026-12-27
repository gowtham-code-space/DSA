class Solution {
    public String trafficSignal(int t) {
        String[] options = {"Green","Orange","Red","Invalid"};
        if(t == 0) return options[0];
        else if(t == 30) return options[1];
        else if(t>30 && t<= 90) return options[2];
        return options[3];
    }
}