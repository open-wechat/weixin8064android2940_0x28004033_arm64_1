package yh;

import android.os.health.HealthStats;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.q;
import ph5.c1;
import ph5.e1;
import ph5.n0;
import ph5.q0;

/* loaded from: classes11.dex */
public final class v extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f436822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f436823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HealthStats f436824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(long j16, long j17, HealthStats healthStats) {
        super(1);
        this.f436822d = j16;
        this.f436823e = j17;
        this.f436824f = healthStats;
    }

    public static final long a(HealthStats healthStats) {
        return b0.b(healthStats, 30001) + b0.b(healthStats, 30002);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map<String, HealthStats> stats;
        Map myDict = (Map) obj;
        kotlin.jvm.internal.o.g(myDict, "myDict");
        myDict.put("uid-load", Long.valueOf(fi5.d.c((this.f436822d * 100.0f) / this.f436823e)));
        HealthStats healthStats = this.f436824f;
        kotlin.jvm.internal.o.g(healthStats, "<this>");
        if (healthStats.hasStats(10014)) {
            stats = healthStats.getStats(10014);
            kotlin.jvm.internal.o.f(stats, "getStats(...)");
        } else {
            stats = q0.f327432d;
        }
        Iterator<T> it = stats.values().iterator();
        long jA = 0;
        while (it.hasNext()) {
            jA += a((HealthStats) it.next());
        }
        if (jA > 0) {
            int i16 = 0;
            for (Object obj2 : c1.o(n0.D0(e1.t(stats), new u())).entrySet()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                Map.Entry entry = (Map.Entry) obj2;
                String str = (String) entry.getKey();
                HealthStats healthStats2 = (HealthStats) entry.getValue();
                String strH = i.h(str);
                kotlin.jvm.internal.o.f(strH, "getProcSuffix(...)");
                myDict.put("ratio-top-" + i17, strH);
                myDict.put("ratio-" + i.h(str), Long.valueOf(fi5.d.c((a(healthStats2) * 100.0f) / jA)));
                i16 = i17;
            }
        }
        return oh5.f0.f319900a;
    }
}
