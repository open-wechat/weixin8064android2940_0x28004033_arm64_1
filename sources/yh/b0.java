package yh;

import android.os.health.HealthStats;
import android.os.health.TimerStat;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class b0 {
    public static final long a(HealthStats healthStats) {
        kotlin.jvm.internal.o.g(healthStats, "<this>");
        long jC = c(healthStats, 10038);
        long jC2 = c(healthStats, 10036);
        if (jC > jC2) {
            jC = jC2;
        }
        long jC3 = c(healthStats, 10041);
        long jC4 = c(healthStats, 10039);
        long jC5 = c(healthStats, 10042);
        long jC6 = jC + jC3 + jC4 + jC5 + c(healthStats, 10040) + c(healthStats, 10043);
        if (jC6 < 0) {
            return 0L;
        }
        return jC6;
    }

    public static final long b(HealthStats healthStats, int i16) {
        kotlin.jvm.internal.o.g(healthStats, "<this>");
        if (healthStats.hasMeasurement(i16)) {
            return healthStats.getMeasurement(i16);
        }
        return 0L;
    }

    public static final long c(HealthStats healthStats, int i16) {
        kotlin.jvm.internal.o.g(healthStats, "<this>");
        if (healthStats.hasTimer(i16)) {
            return healthStats.getTimerTime(i16);
        }
        return 0L;
    }

    public static final long d(HealthStats healthStats, int i16) {
        kotlin.jvm.internal.o.g(healthStats, "<this>");
        long time = 0;
        if (healthStats.hasTimers(i16)) {
            Map<String, TimerStat> timers = healthStats.getTimers(i16);
            kotlin.jvm.internal.o.f(timers, "getTimers(...)");
            Iterator<T> it = timers.values().iterator();
            while (it.hasNext()) {
                time += ((TimerStat) it.next()).getTime();
            }
        }
        return time;
    }

    public static final float e(float f16, int i16) {
        return new BigDecimal(String.valueOf(f16)).setScale(i16, RoundingMode.HALF_EVEN).floatValue();
    }
}
