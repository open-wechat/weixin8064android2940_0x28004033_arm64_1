package zy3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;
import pq3.g3;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f448277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f448279f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ImproveDataUIC improveDataUIC, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f448278e = improveDataUIC;
        this.f448279f = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        v vVar = new v(this.f448278e, this.f448279f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        Object objInvokeSuspend = ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448277d;
        ImproveDataUIC improveDataUIC = this.f448278e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = ImproveDataUIC.f158985r;
            SnsMethodCalculate.markStartTimeMs("access$getOnlineRepository$p", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            SnsInfoImproveOnlineRepository snsInfoImproveOnlineRepository = improveDataUIC.f158993g;
            SnsMethodCalculate.markEndTimeMs("access$getOnlineRepository$p", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            this.f448277d = 1;
            snsInfoImproveOnlineRepository.getClass();
            SnsMethodCalculate.markStartTimeMs("doFirstPageRequest", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            m2.j("MicroMsg.Improve.DataFlow", "doFirstPageRequest", null);
            SnsMethodCalculate.markStartTimeMs("access$setRefreshContinuation$p", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
            snsInfoImproveOnlineRepository.f159201f = rVar;
            SnsMethodCalculate.markEndTimeMs("access$setRefreshContinuation$p", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
            rVar.l(pz3.h.f331944d);
            SnsMethodCalculate.markStartTimeMs("access$getServer$p", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
            d6 d6Var = snsInfoImproveOnlineRepository.f159200e;
            SnsMethodCalculate.markEndTimeMs("access$getServer$p", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
            d6Var.e(1, "", false, false, 0);
            objI = rVar.i();
            SnsMethodCalculate.markEndTimeMs("doFirstPageRequest", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsInfoImproveOnlineRepository");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        int iIntValue = ((Number) objI).intValue();
        this.f448279f.f292775d = iIntValue;
        m2.j("MicroMsg.Improve.DataUIC", "refresh net result count:" + iIntValue, null);
        if (iIntValue > 0 && !ImproveDataUIC.C3(improveDataUIC).O3()) {
            g3.f329942a.e();
            improveDataUIC.F3().f143232e.f326460b = iIntValue;
            MvvmList.q(improveDataUIC.F3(), null, 1, null);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1$1$1");
        return f0Var;
    }
}
