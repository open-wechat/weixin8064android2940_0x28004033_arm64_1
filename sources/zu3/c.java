package zu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.d0;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f447582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f447583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f447584f;

    public c(long j16, long j17, int i16) {
        this.f447582d = j16;
        this.f447583e = j17;
        this.f447584f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$reportTimelineRequestCost$1");
        if (!e.f447588a.a()) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$reportTimelineRequestCost$1");
            return;
        }
        try {
            d0.a("time_line_async_req_report_cost", "1", (int) this.f447582d, (int) this.f447583e, String.valueOf(this.f447584f));
        } catch (Throwable th6) {
            m2.e("AdTimelineReporter", "reportTimelineRequestCost exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$reportTimelineRequestCost$1");
    }
}
