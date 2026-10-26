class Counter {
    private int value;
    private int limit;

    public Counter(int limit) {
        this.limit = limit;
        this.value = 0;
    }

    public boolean increment() {
        value++;
        if (value >= limit) {
            value = 0;
            return true;
        }
        return false;
    }

    public void setValue(int v) {
        if (v >= 0 && v < limit) {
            value = v;
        }
    }

    public int getValue() {
        return value;
    }

    public void reset() {
        value = 0;
    }
}

class DigitalTimer {
    private Counter hours;
    private Counter minutes;

    public DigitalTimer() {
        hours = new Counter(24);
        minutes = new Counter(60);
    }

    public DigitalTimer(int h, int m) {
        hours = new Counter(24);
        minutes = new Counter(60);
        set(h, m);
    }

    public void set(int h, int m) {
        if (h < 0 || h > 23 || m < 0 || m > 59) {
            System.out.println("Invalid time, hours 0-23 and minutes 0-59");
            return;
        }
        hours.setValue(h);
        minutes.setValue(m);
    }

    public void tick() {
        if (minutes.increment()) {
            hours.increment();
        }
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hours.getValue(), minutes.getValue());
    }
}

public class TimerDriver {
    public static void main(String[] args) {
        DigitalTimer t1 = new DigitalTimer();
        System.out.println(t1);

        DigitalTimer t2 = new DigitalTimer(9, 58);
        t2.tick();
        System.out.println(t2);
        t2.tick();
        System.out.println(t2);

        t2.set(14, 30);
        System.out.println(t2);

        DigitalTimer t3 = new DigitalTimer(23, 59);
        t3.tick();
        System.out.println(t3);

        DigitalTimer t4 = new DigitalTimer(25, 70);
        System.out.println(t4);

        DigitalTimer t5 = new DigitalTimer(10, 30);
        t5.set(99, 99);
        System.out.println(t5);
    }
}
