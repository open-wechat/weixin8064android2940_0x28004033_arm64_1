package yt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import pw3.d0;
import wk5.i0;

/* loaded from: classes4.dex */
public final class n extends th5.a implements q0 {
    public n(p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$special$$inlined$CoroutineExceptionHandler$1");
        m2.e("AdPullRequestHelper", "error = ".concat(oh5.a.b(th6)), null);
        String str = z.f182616a;
        d0.b("async_pull_ad_error_info", "0", 0, 0, i0.r(oh5.a.b(th6), ",", ";", false));
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$special$$inlined$CoroutineExceptionHandler$1");
    }
}
