package time;

public class DayTime {
    private static int time = 6;
    public static int get_time() {
        return time;
    }
    public static void time_passed(int t) {
        time += t;
        time %= 24;
    }
    public static void time_passed() {
        time += 1;
        time %= 24;
    }
    public static void get_day_time() {
        if ((time < 12) && (6 <= time)) {
            System.out.println("Утро");
        }
        if ((time < 18) && (time >= 12)) {
            System.out.println("День");
        }
        if ((time < 24) && (time >= 18)) {
            System.out.println("Вечер");
        }
        if ((time < 6) && (time >= 0)) {
            System.out.println("Ночь");
        }
    }
}
