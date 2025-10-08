package yt3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import wq4.wx5;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f439557d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f439558e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f439559f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wx5 f439560g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, wx5 wx5Var, Continuation continuation) {
        super(2, continuation);
        this.f439559f = str;
        this.f439560g = wx5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        l lVar = new l(this.f439559f, this.f439560g, continuation);
        lVar.f439558e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        Object objInvokeSuspend = ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i2 i2Var;
        i2 i2Var2;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439557d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.l.d((x0) this.f439558e, null, null, new d(this.f439560g, this.f439559f, null), 3, null);
            Map mapA = p.a();
            String str = this.f439559f;
            synchronized (mapA) {
                try {
                    i2Var = (i2) ((LinkedHashMap) p.a()).get(str);
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
                    throw th6;
                }
            }
            Map mapB = p.b();
            String str2 = this.f439559f;
            synchronized (mapB) {
                try {
                    i2Var2 = (i2) ((LinkedHashMap) p.b()).get(str2);
                } catch (Throwable th7) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
                    throw th7;
                }
            }
            if (i2Var == null || i2Var2 == null) {
                m2.e("AdPullRequestHelper", "combine error with: uuid = " + this.f439559f, null);
                f0 f0Var = f0.f319900a;
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
                return f0Var;
            }
            k kVar = new k(i2Var2, i2Var, this.f439559f, null);
            this.f439557d = 1;
            if (y3.c(30000L, kVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        g0.INSTANCE.y(1920, 12);
        m2.e("AdPullRequestHelper", "request of " + this.f439559f + " time out! ", null);
        f0 f0Var2 = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1");
        return f0Var2;
    }
}
