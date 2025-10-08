package zu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import pw3.d0;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f447585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f447586e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f447587f;

    public d(String str, long j16, int i16) {
        this.f447585d = str;
        this.f447586e = j16;
        this.f447587f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        String str;
        long j16;
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$tryReportTimelineExposeCost$1");
        try {
            SnsMethodCalculate.markStartTimeMs("access$getRequestIdMap$p", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
            map = e.f447589b;
            SnsMethodCalculate.markEndTimeMs("access$getRequestIdMap$p", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
            str = this.f447585d;
            j16 = this.f447586e;
            i16 = this.f447587f;
        } catch (Throwable th6) {
            m2.e("AdTimelineReporter", "tryReportTimelineExposeCost exp=" + th6, null);
        }
        synchronized (map) {
            try {
                SnsMethodCalculate.markStartTimeMs("access$getRequestIdMap$p", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
                SnsMethodCalculate.markEndTimeMs("access$getRequestIdMap$p", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
                if (map.containsKey(str)) {
                    SnsMethodCalculate.markStartTimeMs("access$getRequestIdMap$p", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
                    SnsMethodCalculate.markEndTimeMs("access$getRequestIdMap$p", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
                    Long l16 = (Long) map.remove(str);
                    long jLongValue = j16 - (l16 != null ? l16.longValue() : 0L);
                    if (!e.f447588a.a()) {
                        return;
                    }
                    d0.b("time_line_async_req_report_cost", "2", (int) jLongValue, i16, "" + str);
                }
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$tryReportTimelineExposeCost$1");
            } finally {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$tryReportTimelineExposeCost$1");
            }
        }
    }
}
