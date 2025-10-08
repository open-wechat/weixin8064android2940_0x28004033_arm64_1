package yt3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.x;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import pw3.b0;
import rd5.t0;
import wq4.pu5;
import wq4.wu5;
import wq4.wx5;
import wq4.x4;
import wq4.xu5;
import yy0.j1;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f439522d;

    /* renamed from: e, reason: collision with root package name */
    public int f439523e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wx5 f439524f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f439525g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(wx5 wx5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f439524f = wx5Var;
        this.f439525g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        d dVar = new d(this.f439524f, this.f439525g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        Object objInvokeSuspend = ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        xu5 xu5Var;
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439523e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g0.INSTANCE.y(1920, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            p pVar = p.f439563a;
            SnsMethodCalculate.markStartTimeMs("toSnsAdPullReq", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            wx5 wx5Var = this.f439524f;
            kotlin.jvm.internal.o.g(wx5Var, "<this>");
            wu5 wu5Var = new wu5();
            wu5Var.setBaseRequest(wx5Var.getBaseRequest());
            wu5Var.f413741d = wx5Var.f413810d;
            wu5Var.f413742e = wx5Var.f413811e;
            wu5Var.f413743f = wx5Var.f413812f;
            wu5Var.f413744g = wx5Var.f413813g;
            wu5Var.f413745h = wx5Var.f413814h;
            wu5Var.f413746i = wx5Var.f413815i;
            wu5Var.f413747m = wx5Var.f413816m;
            wu5Var.f413748n = wx5Var.f413817n;
            wu5Var.f413749o = wx5Var.f413818o;
            wu5Var.f413750p = wx5Var.f413819p;
            wu5Var.f413751q = wx5Var.f413820q;
            wu5Var.f413752r = wx5Var.f413821r;
            wu5Var.f413753s = wx5Var.f413822s;
            wu5Var.f413754t = wx5Var.f413823t;
            wu5Var.f413755u = wx5Var.f413824u;
            wu5Var.f413756v = wx5Var.f413825v;
            wu5Var.f413757w = wx5Var.f413826w;
            SnsMethodCalculate.markEndTimeMs("toSnsAdPullReq", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
            c cVar = new c(wu5Var, 25444, "/cgi-bin/mmoc-bin/adplayinfo/sns_pull_request_adobject", null);
            this.f439522d = jCurrentTimeMillis;
            this.f439523e = 1;
            obj = y3.c(30000L, cVar, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
                throw illegalStateException;
            }
            j16 = this.f439522d;
            ResultKt.throwOnFailure(obj);
        }
        ot3.b bVar = (ot3.b) obj;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j16;
        if ((bVar != null && bVar.a() == 0) && bVar.b() == 0) {
            xu5Var = (xu5) bVar.c();
        } else {
            StringBuilder sb6 = new StringBuilder("adpull result not ok ! ");
            sb6.append(bVar != null ? new Integer(bVar.a()) : null);
            sb6.append(", ");
            sb6.append(bVar != null ? new Integer(bVar.b()) : null);
            m2.e("AdPullRequestHelper", sb6.toString(), null);
            xu5Var = null;
        }
        oh5.l lVar = new oh5.l(Boolean.TRUE, xu5Var);
        p pVar2 = p.f439563a;
        SnsMethodCalculate.markStartTimeMs("access$getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        x4 x4VarF = pVar2.f(lVar);
        SnsMethodCalculate.markEndTimeMs("access$getAdPullObjOrNull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        boolean zV = x4VarF != null ? x.v(x4VarF) : false;
        m2.j("AdPullRequestHelper", "adDynamic, updateSuccess=" + zV, null);
        if (zV) {
            g0.INSTANCE.y(1802, 8);
        } else {
            g0.INSTANCE.y(1802, 9);
        }
        if (x4VarF != null) {
            String strG = j1.g(x4VarF.f413982e);
            String strG2 = j1.g(x4VarF.f413981d.f407657e);
            try {
                if (!x8.N0(strG, strG2)) {
                    pu5 pu5Var = x4VarF.f413981d;
                    b0.d((pu5Var == null || (snsObject = pu5Var.f407656d) == null) ? 0L : x8.r1(new Long(snsObject.Id)), strG, strG2);
                }
            } catch (Throwable th6) {
                m2.e("AdPullRequestHelper", "reportAdPullException: " + th6, null);
            }
            zu3.e eVar = zu3.e.f447588a;
            SnsMethodCalculate.markStartTimeMs("reportAdPullRequestCost", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
            ((t0) t0.f344539d).g(new zu3.b(jCurrentTimeMillis2, 1));
            SnsMethodCalculate.markEndTimeMs("reportAdPullRequestCost", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
        } else {
            zu3.e eVar2 = zu3.e.f447588a;
            SnsMethodCalculate.markStartTimeMs("reportAdPullRequestCost", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
            ((t0) t0.f344539d).g(new zu3.b(jCurrentTimeMillis2, 0));
            SnsMethodCalculate.markEndTimeMs("reportAdPullRequestCost", "com.tencent.mm.plugin.sns.ad.timeline.report.AdTimelineReporter");
        }
        p.c(this.f439525g, lVar);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$1");
        return f0Var;
    }
}
