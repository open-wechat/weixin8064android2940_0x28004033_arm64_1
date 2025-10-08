package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import mt3.u1;
import oh5.f0;

/* loaded from: classes4.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f448283d;

    /* renamed from: e, reason: collision with root package name */
    public Object f448284e;

    /* renamed from: f, reason: collision with root package name */
    public int f448285f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448286g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f448287h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ImproveDataUIC improveDataUIC, int i16, Continuation continuation) {
        super(2, continuation);
        this.f448286g = improveDataUIC;
        this.f448287h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        x xVar = new x(this.f448286g, this.f448287h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        Object objInvokeSuspend = ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.f0 f0Var;
        long j16;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448285f;
        ImproveDataUIC improveDataUIC = this.f448286g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            d dVar = ImproveDataUIC.f158985r;
            SnsMethodCalculate.markStartTimeMs("access$setSessionId$p", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            improveDataUIC.f158996m = jCurrentTimeMillis2;
            SnsMethodCalculate.markEndTimeMs("access$setSessionId$p", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
            o0 o0Var = p1.f293214a;
            w wVar = new w(improveDataUIC, f0Var2, null);
            this.f448284e = f0Var2;
            this.f448283d = jCurrentTimeMillis;
            this.f448285f = 1;
            if (kotlinx.coroutines.l.g(o0Var, wVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
                return aVar;
            }
            f0Var = f0Var2;
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
                throw illegalStateException;
            }
            j16 = this.f448283d;
            f0Var = (kotlin.jvm.internal.f0) this.f448284e;
            ResultKt.throwOnFailure(obj);
        }
        d dVar2 = ImproveDataUIC.f158985r;
        SnsMethodCalculate.markStartTimeMs("access$getOverScrollView", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        ImproveOverScrollView overScrollView = improveDataUIC.getOverScrollView();
        SnsMethodCalculate.markEndTimeMs("access$getOverScrollView", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        overScrollView.b();
        u1.c(210, (int) (System.currentTimeMillis() - j16), f0Var.f292775d, String.valueOf(this.f448287h));
        m2.j("MicroMsg.Improve.DataUIC", "refreshJob finish", null);
        int i17 = f0Var.f292775d;
        SnsMethodCalculate.markStartTimeMs("access$checkWhenDataNotEnough", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        improveDataUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("checkWhenDataNotEnough", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        if (i17 < 5) {
            d05.e.launch$default(improveDataUIC, p1.f293214a, null, new h(improveDataUIC, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("checkWhenDataNotEnough", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        SnsMethodCalculate.markEndTimeMs("access$checkWhenDataNotEnough", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC");
        f0 f0Var3 = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$refresh$1");
        return f0Var3;
    }
}
