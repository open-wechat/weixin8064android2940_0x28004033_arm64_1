package ye3;

import java.util.Calendar;

/* loaded from: classes7.dex */
public abstract class a {
    public static long a() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static final boolean b(int i16, int i17) {
        return (i16 & i17) > 0;
    }
}
