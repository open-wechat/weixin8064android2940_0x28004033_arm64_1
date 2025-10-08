package yt3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import nr3.v5;
import oh5.f0;
import pw3.b0;
import wq4.oh5;
import wq4.pu5;
import wq4.x4;
import yy0.j1;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f439533d;

    /* renamed from: e */
    public final /* synthetic */ ADInfo f439534e;

    /* renamed from: f */
    public final /* synthetic */ x4 f439535f;

    /* renamed from: g */
    public final /* synthetic */ ADInfo f439536g;

    /* renamed from: h */
    public final /* synthetic */ x4 f439537h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i16, ADInfo aDInfo, x4 x4Var, ADInfo aDInfo2, x4 x4Var2, Continuation continuation) {
        super(2, continuation);
        this.f439533d = i16;
        this.f439534e = aDInfo;
        this.f439535f = x4Var;
        this.f439536g = aDInfo2;
        this.f439537h = x4Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        h hVar = new h(this.f439533d, this.f439534e, this.f439535f, this.f439536g, this.f439537h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        pu5 pu5Var;
        SnsObject snsObject;
        pu5 pu5Var2;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p pVar = p.f439563a;
        SnsMethodCalculate.markStartTimeMs("access$reportAnalyse", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        SnsMethodCalculate.markStartTimeMs("reportAnalyse", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        int i16 = this.f439533d;
        if (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 6 || i16 == 7) {
            oh5 oh5Var = null;
            m2.j("AdPullRequestHelper", "reportAnalyse of " + i16 + " !", null);
            v5 v5VarB = v5.b();
            oh5.l lVar = i16 == 2 ? new oh5.l(this.f439534e, this.f439535f) : new oh5.l(this.f439536g, this.f439537h);
            ADInfo aDInfo = (ADInfo) lVar.f319907d;
            x4 x4Var = (x4) lVar.f319908e;
            String str = aDInfo != null ? aDInfo.uxInfo : null;
            if (str == null) {
                str = "";
            }
            v5VarB.a(str, x4Var != null ? pVar.g(x4Var) : "", 4, 0);
            v5VarB.c();
            if (x4Var != null && (pu5Var2 = x4Var.f413981d) != null) {
                oh5Var = pu5Var2.f407657e;
            }
            String strG = j1.g(oh5Var);
            b0.b(6, (x4Var == null || (pu5Var = x4Var.f413981d) == null || (snsObject = pu5Var.f407656d) == null) ? 0L : snsObject.Id, aDInfo, new ADXml(strG != null ? strG : ""));
        }
        SnsMethodCalculate.markEndTimeMs("reportAnalyse", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        SnsMethodCalculate.markEndTimeMs("access$reportAnalyse", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$4");
        return f0Var;
    }
}
