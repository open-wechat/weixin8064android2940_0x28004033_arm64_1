package yy0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.Map;
import nt0.kc;

/* loaded from: classes9.dex */
public abstract class i0 {
    private long ReportIntervalTimeMs;
    private long lastTryTime;
    private long TryIntervalTimeMs = 5 * 1000;
    private final String MMKVKey_LastReportTimeMs = "MMKVKey_LastReportTimeMs";

    public i0() {
        long j16 = 60;
        this.ReportIntervalTimeMs = 23 * j16 * 1000 * j16;
    }

    public abstract String getEventId();

    public abstract r4 getMmkv();

    public long getReportIntervalTimeMs() {
        return this.ReportIntervalTimeMs;
    }

    public abstract int getRouteRule();

    public abstract String getTAG();

    public long getTryIntervalTimeMs() {
        return this.TryIntervalTimeMs;
    }

    public final boolean isFreezeNow() {
        long jC = kc.c();
        if (jC - this.lastTryTime < getTryIntervalTimeMs()) {
            return true;
        }
        return jC - getMmkv().getLong(this.MMKVKey_LastReportTimeMs, 0L) <= getReportIntervalTimeMs() && !v9.f182561c;
    }

    public Map<String, ?> onReportParams() {
        return ph5.q0.f327432d;
    }

    public abstract void realReport();

    public abstract void setEventId(String str);

    public abstract void setMmkv(r4 r4Var);

    public void setReportIntervalTimeMs(long j16) {
        this.ReportIntervalTimeMs = j16;
    }

    public abstract void setRouteRule(int i16);

    public abstract void setTAG(String str);

    public void setTryIntervalTimeMs(long j16) {
        this.TryIntervalTimeMs = j16;
    }

    public final void tryReport() {
        long jC = kc.c();
        if (jC - this.lastTryTime < getTryIntervalTimeMs()) {
            return;
        }
        m2.j(getTAG(), "tryReportFakeInfo", null);
        this.lastTryTime = jC;
        if (jC - getMmkv().getLong(this.MMKVKey_LastReportTimeMs, 0L) > getReportIntervalTimeMs() || v9.f182561c) {
            realReport();
            getMmkv().putLong(this.MMKVKey_LastReportTimeMs, jC);
        }
    }
}
