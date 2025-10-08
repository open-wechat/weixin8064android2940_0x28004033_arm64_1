package zy3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f448251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, ImproveDataUIC improveDataUIC, Continuation continuation) {
        super(2, continuation);
        this.f448251d = str;
        this.f448252e = improveDataUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        i iVar = new i(this.f448251d, this.f448252e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        return iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String str = this.f448251d;
        ImproveDataUIC improveDataUIC = this.f448252e;
        try {
            long jE0 = pw3.x0.E0(str);
            Iterator it = improveDataUIC.F3().f143239o.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                pz3.a aVar2 = (pz3.a) next;
                if (aVar2.k().isAd() && aVar2.k().G0() == jE0) {
                    break;
                }
            }
            pz3.a aVar3 = (pz3.a) next;
            if (aVar3 != null) {
                m2.j("MicroMsg.Improve.DataUIC", "onSnsCommentUpdateEvent, update adItem, snsId=" + str, null);
                nz3.p pVarK = aVar3.k();
                long jCurrentTimeMillis = System.currentTimeMillis();
                pVarK.getClass();
                SnsMethodCalculate.markStartTimeMs("setForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                pVarK.L1 = jCurrentTimeMillis;
                SnsMethodCalculate.markEndTimeMs("setForceUpdateFlag", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                MvvmList.z(improveDataUIC.F3(), aVar3, false, 2, null);
            }
        } catch (Throwable th6) {
            pw3.p.c("commentUpdateListener", th6);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$commentUpdateListener$1$callback$1");
        return f0Var;
    }
}
