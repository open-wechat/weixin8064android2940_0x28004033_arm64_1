package yt3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.u;
import com.tencent.mm.plugin.sns.model.x;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.g0;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.pu5;
import wq4.x4;
import wq4.xu5;

/* loaded from: classes4.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ oh5.l f439528d;

    /* renamed from: e */
    public final /* synthetic */ oh5.l f439529e;

    /* renamed from: f */
    public final /* synthetic */ String f439530f;

    /* renamed from: g */
    public final /* synthetic */ g0 f439531g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(oh5.l lVar, oh5.l lVar2, String str, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f439528d = lVar;
        this.f439529e = lVar2;
        this.f439530f = str;
        this.f439531g = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1");
        f fVar = new f(this.f439528d, this.f439529e, this.f439530f, this.f439531g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1");
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1");
        Object objInvokeSuspend = ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        long j16;
        long j17;
        oh5.l lVar;
        LinkedList linkedList;
        x4 x4Var;
        pu5 pu5Var;
        SnsObject snsObject;
        SnsObject snsObject2;
        SnsObject snsObject3;
        SnsObject snsObject4;
        LinkedList linkedList2;
        x4 x4Var2;
        pu5 pu5Var2;
        SnsObject snsObject5;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p pVar = p.f439563a;
        SnsMethodCalculate.markStartTimeMs("access$processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        SnsMethodCalculate.markStartTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        oh5.l lVar2 = this.f439528d;
        x4 x4VarF = pVar.f(lVar2);
        x4 x4VarH = pVar.h(this.f439529e);
        if (x4VarF == null && x4VarH == null) {
            lVar = new oh5.l(0, Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        } else if (x4VarF == null) {
            lVar = new oh5.l(5, Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        } else if (x4VarH == null) {
            lVar = new oh5.l(6, Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        } else {
            ADInfo aDInfoE = pVar.e(x4VarF);
            ADInfo aDInfoE2 = pVar.e(x4VarH);
            boolean z16 = aDInfoE2.score < aDInfoE.score;
            String str3 = this.f439530f;
            if (!pVar.i(str3)) {
                str = "invokeSuspend";
                str2 = "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1";
                m2.j("AdPullRequestHelper", " pull, timeline scores is = " + aDInfoE.score + ", " + aDInfoE2.score, null);
                if (z16) {
                    xu5 xu5Var = (xu5) lVar2.f319908e;
                    Long lValueOf = (xu5Var == null || (linkedList2 = xu5Var.f414652d) == null || (x4Var2 = (x4) linkedList2.get(0)) == null || (pu5Var2 = x4Var2.f413981d) == null || (snsObject5 = pu5Var2.f407656d) == null) ? null : Long.valueOf(snsObject5.Id);
                    pu5 pu5Var3 = x4VarH.f413981d;
                    if (!kotlin.jvm.internal.o.b(lValueOf, (pu5Var3 == null || (snsObject4 = pu5Var3.f407656d) == null) ? null : Long.valueOf(snsObject4.Id))) {
                        u uVar = u.f154935a;
                        LinkedList linkedList3 = xu5Var != null ? xu5Var.f414652d : null;
                        SnsMethodCalculate.markStartTimeMs("insertAdByPull", "com.tencent.mm.plugin.sns.model.AdOpStorageLogic");
                        pu5 pu5Var4 = x4VarH.f413981d;
                        if (pu5Var4 == null || (snsObject3 = pu5Var4.f407656d) == null) {
                            j16 = jElapsedRealtime;
                            j17 = 0;
                        } else {
                            j16 = jElapsedRealtime;
                            j17 = snsObject3.Id;
                        }
                        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(j17);
                        Integer numValueOf = adSnsInfoX0 != null ? Integer.valueOf(adSnsInfoX0.field_createTime) : null;
                        if (numValueOf == null) {
                            m2.j("AdPullStorageLogic", "createTime is null ??!! orgAdId=" + j17, null);
                            SnsMethodCalculate.markEndTimeMs("insertAdByPull", "com.tencent.mm.plugin.sns.model.AdOpStorageLogic");
                        } else {
                            uVar.a(linkedList3, numValueOf.intValue());
                            SnsMethodCalculate.markEndTimeMs("insertAdByPull", "com.tencent.mm.plugin.sns.model.AdOpStorageLogic");
                        }
                        pu5 pu5Var5 = x4VarH.f413981d;
                        long j18 = (pu5Var5 == null || (snsObject2 = pu5Var5.f407656d) == null) ? 0L : snsObject2.Id;
                        if (pVar.i(str3)) {
                            m2.s("AdPullRequestHelper", "adPull inserted in subThread but ad is exposed in mainThread! ", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1920, 21);
                            Long lValueOf2 = (xu5Var == null || (linkedList = xu5Var.f414652d) == null || (x4Var = (x4) linkedList.get(0)) == null || (pu5Var = x4Var.f413981d) == null || (snsObject = pu5Var.f407656d) == null) ? null : Long.valueOf(snsObject.Id);
                            if (lValueOf2 != null) {
                                x.f(lValueOf2.longValue(), -1);
                            }
                            lVar = z16 ? new oh5.l(4, Boolean.TRUE) : new oh5.l(3, Boolean.TRUE);
                            SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                        } else {
                            if (j18 == 0) {
                                m2.j("AdPullRequestHelper", "delId is null! ", null);
                            } else {
                                x.f(j18, -1);
                            }
                            lVar = new oh5.l(2, Boolean.TRUE);
                            SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                        }
                        SnsMethodCalculate.markEndTimeMs("access$processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j16;
                        g0 g0Var = this.f439531g;
                        g0Var.f292780d = jElapsedRealtime2;
                        m2.j("AdPullRequestHelper", "end process! cost = " + g0Var.f292780d, null);
                        SnsMethodCalculate.markEndTimeMs(str, str2);
                        return lVar;
                    }
                    m2.j("AdPullRequestHelper", "snsId is equals!", null);
                    lVar = new oh5.l(7, Boolean.FALSE);
                    SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                } else {
                    m2.j("AdPullRequestHelper", "adPull score is lower! ", null);
                    lVar = new oh5.l(1, Boolean.FALSE);
                    SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                }
                j16 = jElapsedRealtime;
                SnsMethodCalculate.markEndTimeMs("access$processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
                long jElapsedRealtime22 = SystemClock.elapsedRealtime() - j16;
                g0 g0Var2 = this.f439531g;
                g0Var2.f292780d = jElapsedRealtime22;
                m2.j("AdPullRequestHelper", "end process! cost = " + g0Var2.f292780d, null);
                SnsMethodCalculate.markEndTimeMs(str, str2);
                return lVar;
            }
            m2.j("AdPullRequestHelper", "uuid is already exposed!  uuid = " + str3, null);
            lVar = z16 ? new oh5.l(4, Boolean.FALSE) : new oh5.l(3, Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        }
        str = "invokeSuspend";
        str2 = "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper$requestPullAd$1$2$2$1";
        j16 = jElapsedRealtime;
        SnsMethodCalculate.markEndTimeMs("access$processAdPull", "com.tencent.mm.plugin.sns.ad.timeline.asyncpull.AdPullRequestHelper");
        long jElapsedRealtime222 = SystemClock.elapsedRealtime() - j16;
        g0 g0Var22 = this.f439531g;
        g0Var22.f292780d = jElapsedRealtime222;
        m2.j("AdPullRequestHelper", "end process! cost = " + g0Var22.f292780d, null);
        SnsMethodCalculate.markEndTimeMs(str, str2);
        return lVar;
    }
}
