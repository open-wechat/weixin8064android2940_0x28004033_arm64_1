package yt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.df5;

/* loaded from: classes.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f439513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f439514e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df5 f439515f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(di5.l lVar, int i16, df5 df5Var) {
        super(1);
        this.f439513d = lVar;
        this.f439514e = i16;
        this.f439515f = df5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        try {
            this.f439513d.hashCode();
        } catch (Throwable unused) {
        }
        m2.j("CgiRequestHelper", "requestCgiAsync canceled " + this.f439514e + ' ' + this.f439515f, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        return f0Var;
    }
}
