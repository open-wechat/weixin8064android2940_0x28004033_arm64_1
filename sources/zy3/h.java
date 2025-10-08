package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f448249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448250e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ImproveDataUIC improveDataUIC, Continuation continuation) {
        super(2, continuation);
        this.f448250e = improveDataUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$checkWhenDataNotEnough$1");
        h hVar = new h(this.f448250e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$checkWhenDataNotEnough$1");
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$checkWhenDataNotEnough$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$checkWhenDataNotEnough$1");
        Object objInvokeSuspend = ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$checkWhenDataNotEnough$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$checkWhenDataNotEnough$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.String r0 = "invokeSuspend"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$checkWhenDataNotEnough$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            uh5.a r2 = uh5.a.f373049d
            int r3 = r7.f448249d
            r4 = 2
            r5 = 1
            com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC r6 = r7.f448250e
            if (r3 == 0) goto L28
            if (r3 == r5) goto L24
            if (r3 != r4) goto L19
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r8
        L24:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L37
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            r7.f448249d = r5
            java.lang.Object r8 = r6.L3(r7)
            if (r8 != r2) goto L37
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L37:
            zy3.d r8 = com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC.f158985r
            java.lang.String r8 = "access$getLoadMoreJob$p"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r8, r3)
            kotlinx.coroutines.q2 r5 = r6.f158998o
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r8, r3)
            if (r5 == 0) goto L55
            r7.f448249d = r4
            kotlinx.coroutines.b3 r5 = (kotlinx.coroutines.b3) r5
            java.lang.Object r8 = r5.S(r7)
            if (r8 != r2) goto L55
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L55:
            boolean r8 = r6.J3()
            if (r8 != 0) goto L62
            com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC r8 = com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC.C3(r6)
            r8.Q3()
        L62:
            oh5.f0 r8 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: zy3.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
