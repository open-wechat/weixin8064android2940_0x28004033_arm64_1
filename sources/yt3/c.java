package yt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.df5;
import wq4.xu5;
import wq4.yf5;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f439516d;

    /* renamed from: e, reason: collision with root package name */
    public Object f439517e;

    /* renamed from: f, reason: collision with root package name */
    public int f439518f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ df5 f439519g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f439520h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f439521i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(df5 df5Var, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f439519g = df5Var;
        this.f439520h = i16;
        this.f439521i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        c cVar = new c(this.f439519g, this.f439520h, this.f439521i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        Object objInvokeSuspend = ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439518f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            df5 df5Var = this.f439519g;
            int i17 = this.f439520h;
            String str = this.f439521i;
            this.f439516d = df5Var;
            this.f439517e = str;
            this.f439518f = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            a aVar2 = new a(rVar);
            ot3.h.a(df5Var, i17, str, aVar2, (yf5) xu5.class.newInstance(), true);
            rVar.l(new b(aVar2, i17, df5Var));
            obj = rVar.i();
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1$invokeSuspend$$inlined$requestCgiAsync$1");
        return obj;
    }
}
