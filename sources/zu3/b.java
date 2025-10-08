package zu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.d0;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f447580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f447581e;

    public b(long j16, int i16) {
        this.f447580d = j16;
        this.f447581e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$reportAdPullRequestCost$1");
        if (!e.f447588a.a()) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$reportAdPullRequestCost$1");
            return;
        }
        try {
            d0.a("time_line_async_req_report_cost", "3", (int) this.f447580d, 0, String.valueOf(this.f447581e));
        } catch (Throwable th6) {
            m2.e("AdTimelineReporter", "reportTimelineRequestCost exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter$reportAdPullRequestCost$1");
    }
}
