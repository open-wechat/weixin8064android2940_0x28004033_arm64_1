package zy3;

import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveDataUIC f448276d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ImproveDataUIC improveDataUIC) {
        super(1);
        this.f448276d = improveDataUIC;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.String r0 = "invoke"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC$onCreate$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            hz3.e r2 = hz3.e.f265863a
            java.lang.String r2 = "userRefresh"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 1
            hz3.e.f265873k = r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC r2 = r14.f448276d
            r2.getClass()
            java.lang.String r3 = "refresh"
            java.lang.String r11 = "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r11)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "refresh action:"
            r5.<init>(r6)
            r5.append(r15)
            java.lang.String r6 = " job Completed="
            r5.append(r6)
            kotlinx.coroutines.q2 r6 = r2.f158997n
            r12 = 0
            if (r6 == 0) goto L4d
            kotlinx.coroutines.b3 r6 = (kotlinx.coroutines.b3) r6
            boolean r6 = r6.Q()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L4e
        L4d:
            r6 = r12
        L4e:
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "MicroMsg.Improve.DataUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r12)
            kotlinx.coroutines.q2 r5 = r2.f158997n
            r13 = 0
            if (r5 == 0) goto L6b
            kotlinx.coroutines.b3 r5 = (kotlinx.coroutines.b3) r5
            boolean r5 = r5.Q()
            if (r5 != r4) goto L68
            goto L69
        L68:
            r4 = r13
        L69:
            if (r4 == 0) goto La2
        L6b:
            java.lang.String r4 = "refresh start"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r12)
            java.lang.String r4 = "executeDeleteFeedResource"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r11)
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.ArrayList r6 = com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC.f158988u
            r5.<init>(r6)
            r6.clear()
            rd5.u0 r6 = rd5.t0.f344539d
            zy3.j r7 = new zy3.j
            r7.<init>(r5)
            rd5.t0 r6 = (rd5.t0) r6
            r6.a(r7)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r11)
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            r7 = 0
            zy3.x r8 = new zy3.x
            r8.<init>(r2, r15, r12)
            r9 = 2
            r10 = 0
            r5 = r2
            kotlinx.coroutines.q2 r15 = d05.e.launch$default(r5, r6, r7, r8, r9, r10)
            r2.f158997n = r15
        La2:
            java.lang.Class<vz.e> r15 = vz.e.class
            bv4.m r15 = bv4.n0.c(r15)
            vz.e r15 = (vz.e) r15
            uz.e r15 = (uz.e) r15
            r15.getClass()
            jy1.q r15 = jy1.q.a()
            jy1.m r15 = r15.f284680g
            if (r15 == 0) goto Ld5
            jy1.f r15 = r15.f284647c
            if (r15 == 0) goto Ld5
            jy1.p r15 = (jy1.p) r15
            java.lang.String r2 = "HABBYGE-MALI.SnsMonitor"
            java.lang.String r4 = "SnsMonitor, improveDataUICRefresh"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r12)
            jy1.q r15 = r15.f284675a
            java.lang.String r2 = r15.f284677d
            jy1.j r15 = r15.b(r2)
            if (r15 == 0) goto Ld5
            px1.f r15 = r15.f284639d
            if (r15 == 0) goto Ld5
            r15.o(r13)
        Ld5:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r11)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            oh5.f0 r15 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: zy3.u.invoke(java.lang.Object):java.lang.Object");
    }
}
