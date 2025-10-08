package yt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e2;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f439552d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f439553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f439554f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i2 f439555g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f439556h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i2 i2Var, i2 i2Var2, String str, Continuation continuation) {
        super(2, continuation);
        this.f439554f = i2Var;
        this.f439555g = i2Var2;
        this.f439556h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        k kVar = new k(this.f439554f, this.f439555g, this.f439556h, continuation);
        kVar.f439553e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        Object objInvokeSuspend = ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439552d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f439553e;
            e2 e2Var = new e2(this.f439554f, this.f439555g, new e(null));
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.flow.j jVarM = kotlinx.coroutines.flow.l.m(e2Var, b0.f293133a);
            j jVar = new j(this.f439556h, x0Var);
            this.f439552d = 1;
            if (jVarM.a(jVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2");
        return f0Var;
    }
}
