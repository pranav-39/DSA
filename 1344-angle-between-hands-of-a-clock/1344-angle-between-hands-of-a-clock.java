class Solution {
    public double angleClock(int hr, int min) {
        double hDeg = (hr % 12 + min / 60.0) * 30;
        double mDeg = min * 6;
        double diff = Math.abs(hDeg - mDeg);
        return Math.min(diff, 360 - diff);
    }
}