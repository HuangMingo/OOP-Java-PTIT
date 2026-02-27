public class ThoiGian {
    private int hour, minute, second;
    public ThoiGian(int hour, int minute, int second){
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getSecond() {
        return second;
    }
    @Override
    public String toString(){
        return String.valueOf(this.hour) + " " + String.valueOf(this.getMinute()) + " " + String.valueOf(this.getSecond());
    }
}
