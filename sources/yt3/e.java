package yt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.q;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends vh5.l implements q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f439526d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f439527e;

    public e(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$1");
        e eVar = new e((Continuation) obj3);
        eVar.f439526d = (oh5.l) obj;
        eVar.f439527e = (oh5.l) obj2;
        Object objInvokeSuspend = eVar.invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.l lVar = new oh5.l((oh5.l) this.f439526d, (oh5.l) this.f439527e);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$1");
        return lVar;
    }
}
