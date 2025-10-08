package yt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import mx3.f1;
import nt0.w6;
import nt0.x7;
import oh5.f0;
import pw3.l0;
import qu3.x1;
import rd5.t0;
import wq4.pu5;
import wq4.x4;
import yy0.j1;

/* loaded from: classes4.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ oh5.l f439532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(oh5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f439532d = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        g gVar = new g(this.f439532d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("AdPullRequestHelper", "tryPreloadResource !", null);
        p pVar = p.f439563a;
        oh5.l lVar = this.f439532d;
        SnsMethodCalculate.markStartTimeMs("access$getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        x4 x4VarF = pVar.f(lVar);
        SnsMethodCalculate.markEndTimeMs("access$getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        SnsMethodCalculate.markStartTimeMs("access$tryPreloadResource", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        SnsMethodCalculate.markStartTimeMs("tryPreloadResource", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        if (x4VarF == null) {
            SnsMethodCalculate.markEndTimeMs("tryPreloadResource", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        } else {
            pu5 pu5Var = x4VarF.f413981d;
            String strG = j1.g(pu5Var != null ? pu5Var.f407657e : null);
            if (strG == null) {
                strG = "";
            }
            String Username = x4VarF.f413981d.f407656d.Username;
            kotlin.jvm.internal.o.f(Username, "Username");
            if (!x8.K0(Username)) {
                boolean zP = l0.P(strG);
                boolean zX = l0.X(strG);
                StringBuilder sb6 = new StringBuilder("checkUpdate contact:");
                sb6.append(Username);
                sb6.append(", isUsePreferedInfo=");
                sb6.append(zP);
                sb6.append(", isForbidUpdateContact=");
                sb6.append(zX);
                sb6.append(", snsId=");
                pu5 pu5Var2 = x4VarF.f413981d;
                sb6.append(pw3.x0.s0((pu5Var2 == null || (snsObject = pu5Var2.f407656d) == null) ? 0L : snsObject.Id));
                m2.j("AdPullRequestHelper", sb6.toString(), null);
                if (!zP && !zX) {
                    ((w6) x7.a()).f(Username, "");
                    ((t0) t0.f344539d).j(new o(Username), 10000L);
                }
            }
            x1.e(x4VarF, 1);
            f1.b(x4VarF, false);
            SnsMethodCalculate.markEndTimeMs("tryPreloadResource", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$tryPreloadResource", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$3");
        return f0Var;
    }
}
