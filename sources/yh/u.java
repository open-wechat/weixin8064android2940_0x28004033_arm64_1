package yh;

import android.os.health.HealthStats;
import java.util.Comparator;

/* loaded from: classes11.dex */
public final class u implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(v.a((HealthStats) ((oh5.l) obj2).f319908e)), Long.valueOf(v.a((HealthStats) ((oh5.l) obj).f319908e)));
    }
}
