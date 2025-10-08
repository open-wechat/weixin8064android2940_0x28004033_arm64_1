package yh;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.os.Process;
import android.os.health.HealthStats;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.q;
import ph5.c1;
import ph5.e1;
import ph5.n0;

/* loaded from: classes11.dex */
public final class z extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HealthStats f436832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f436833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(HealthStats healthStats, long j16) {
        super(1);
        this.f436832d = healthStats;
        this.f436833e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        NetworkStats networkStats;
        Throwable th6;
        LinkedHashMap linkedHashMap;
        NetworkStats networkStats2;
        Map myDict = (Map) obj;
        kotlin.jvm.internal.o.g(myDict, "myDict");
        HealthStats healthStats = this.f436832d;
        long jB = b0.b(healthStats, 10054) + b0.b(healthStats, 10055);
        Object systemService = a3.f181960a.getSystemService("netstats");
        if (systemService != null) {
            try {
                NetworkStats networkStatsQueryDetails = ((NetworkStatsManager) systemService).queryDetails(0, null, this.f436833e, System.currentTimeMillis());
                try {
                    linkedHashMap = new LinkedHashMap();
                    while (networkStatsQueryDetails.hasNextBucket()) {
                        try {
                            NetworkStats.Bucket bucket = new NetworkStats.Bucket();
                            if (networkStatsQueryDetails.getNextBucket(bucket) && bucket.getUid() == Process.myUid()) {
                                Integer numValueOf = Integer.valueOf(bucket.getTag());
                                Integer numValueOf2 = Integer.valueOf(bucket.getTag());
                                Object lVar = linkedHashMap.get(numValueOf2);
                                if (lVar == null) {
                                    try {
                                        lVar = new oh5.l(new AtomicLong(), new AtomicLong());
                                        linkedHashMap.put(numValueOf2, lVar);
                                    } catch (Throwable th7) {
                                        th6 = th7;
                                        networkStats = networkStatsQueryDetails;
                                        try {
                                            throw th6;
                                        } catch (Throwable th8) {
                                            bi5.a.a(networkStats, th6);
                                            throw th8;
                                        }
                                    }
                                }
                                oh5.l lVar2 = (oh5.l) lVar;
                                networkStats2 = networkStatsQueryDetails;
                                try {
                                    ((AtomicLong) lVar2.f319907d).addAndGet(bucket.getRxPackets() + bucket.getTxPackets());
                                    ((AtomicLong) lVar2.f319908e).addAndGet(bucket.getRxBytes() + bucket.getRxBytes());
                                    linkedHashMap.put(numValueOf, lVar);
                                    networkStatsQueryDetails = networkStats2;
                                } catch (Throwable th9) {
                                    th = th9;
                                    networkStats = networkStats2;
                                    th6 = th;
                                    throw th6;
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            networkStats2 = networkStatsQueryDetails;
                        }
                    }
                    networkStats2 = networkStatsQueryDetails;
                } catch (Throwable th11) {
                    th = th11;
                    networkStats = networkStatsQueryDetails;
                }
                try {
                    long jB2 = b0.b(healthStats, 10054) + b0.b(healthStats, 10055);
                    if (jB2 > 0) {
                        Iterator it = linkedHashMap.values().iterator();
                        long j16 = 0;
                        while (it.hasNext()) {
                            j16 += ((AtomicLong) ((oh5.l) it.next()).f319907d).get();
                        }
                        float f16 = jB2;
                        myDict.put("packet-ratio", Long.valueOf(fi5.d.c((j16 * 100.0f) / f16)));
                        if (j16 > 0) {
                            int i16 = 0;
                            for (Object obj2 : c1.o(n0.D0(e1.t(linkedHashMap), new x())).entrySet()) {
                                int i17 = i16 + 1;
                                if (i16 < 0) {
                                    ph5.c0.p();
                                    throw null;
                                }
                                Map.Entry entry = (Map.Entry) obj2;
                                int iIntValue = ((Number) entry.getKey()).intValue();
                                oh5.l lVar3 = (oh5.l) entry.getValue();
                                myDict.put("packet-tag-top-" + i17, Integer.valueOf(iIntValue));
                                if (jB > 0) {
                                    myDict.put("packet-tag-ratio-" + iIntValue, Long.valueOf(fi5.d.c((((AtomicLong) lVar3.f319907d).get() * 100.0f) / jB)));
                                }
                                i16 = i17;
                            }
                        }
                        Iterator it5 = linkedHashMap.values().iterator();
                        long j17 = 0;
                        while (it5.hasNext()) {
                            j17 += ((AtomicLong) ((oh5.l) it5.next()).f319908e).get();
                        }
                        myDict.put("byte-ratio", Long.valueOf(fi5.d.c((j17 * 100.0f) / f16)));
                        if (j17 > 0) {
                            int i18 = 0;
                            for (Object obj3 : c1.o(n0.D0(e1.t(linkedHashMap), new y())).entrySet()) {
                                int i19 = i18 + 1;
                                if (i18 < 0) {
                                    ph5.c0.p();
                                    throw null;
                                }
                                Map.Entry entry2 = (Map.Entry) obj3;
                                int iIntValue2 = ((Number) entry2.getKey()).intValue();
                                oh5.l lVar4 = (oh5.l) entry2.getValue();
                                myDict.put("byte-tag-top-" + i19, Integer.valueOf(iIntValue2));
                                if (jB > 0) {
                                    myDict.put("byte-tag-ratio-" + iIntValue2, Long.valueOf(fi5.d.c((((AtomicLong) lVar4.f319908e).get() * 100.0f) / jB)));
                                }
                                i18 = i19;
                            }
                        }
                    }
                    bi5.a.a(networkStats2, null);
                } catch (Throwable th12) {
                    th = th12;
                    networkStats = networkStats2;
                    th6 = th;
                    throw th6;
                }
            } catch (Throwable th13) {
                m2.s("Matrix.battery.BatteryReporter", "queryDetails err: " + th13.getMessage(), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
