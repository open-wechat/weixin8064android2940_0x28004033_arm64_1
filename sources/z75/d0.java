package z75;

import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigILinkVoIPEnable;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigILinkVoIPInviteFail;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p1;
import v55.c1;

@cv4.b
/* loaded from: classes12.dex */
public final class d0 extends bv4.w implements s95.n {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f442587d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f442588e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f442589f = kotlinx.coroutines.y0.a(p1.f293216c);

    /* renamed from: g, reason: collision with root package name */
    public final boolean f442590g;

    public d0() {
        this.f442590g = c1.f378898a.g(new RepairerConfigILinkVoIPInviteFail()) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object aa(z75.d0 r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r10.getClass()
            boolean r0 = r12 instanceof z75.b0
            if (r0 == 0) goto L16
            r0 = r12
            z75.b0 r0 = (z75.b0) r0
            int r1 = r0.f442577h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f442577h = r1
            goto L1b
        L16:
            z75.b0 r0 = new z75.b0
            r0.<init>(r10, r12)
        L1b:
            java.lang.Object r12 = r0.f442575f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442577h
            java.lang.String r3 = "MicroMsg.ILinkVoIP.SdkModeHelper"
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r10 = r0.f442574e
            r11 = r10
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r10 = r0.f442573d
            z75.d0 r10 = (z75.d0) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L61
        L36:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3e:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "loadInfoImpl() called with: username = "
            r12.<init>(r2)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r12, r5)
            z75.b r12 = z75.b.f442572a
            r0.f442573d = r10
            r0.f442574e = r11
            r0.f442577h = r4
            java.lang.Object r12 = r12.a(r11, r0)
            if (r12 != r1) goto L61
            goto Lbd
        L61:
            wq4.qn6 r12 = (wq4.qn6) r12
            oh5.f0 r1 = oh5.f0.f319900a
            r0 = 0
            if (r12 == 0) goto L96
            z75.x r2 = new z75.x
            int r6 = r12.f408409d
            r7 = 2
            if (r6 != r7) goto L70
            goto L71
        L70:
            r4 = r0
        L71:
            int r12 = r12.f408410e
            int r12 = r12 * 1000
            long r6 = (long) r12
            long r8 = java.lang.System.currentTimeMillis()
            long r6 = r6 + r8
            r2.<init>(r11, r4, r6)
            java.util.concurrent.ConcurrentHashMap r12 = r10.f442587d
            r12.put(r11, r2)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r4 = "loadInfoImpl: get "
            r12.<init>(r4)
            r12.append(r2)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r12, r5)
            r12 = r1
            goto L97
        L96:
            r12 = r5
        L97:
            if (r12 != 0) goto Lbd
            z75.x r12 = new z75.x
            r2 = 600000(0x927c0, float:8.40779E-40)
            long r6 = (long) r2
            long r8 = java.lang.System.currentTimeMillis()
            long r6 = r6 + r8
            r12.<init>(r11, r0, r6)
            java.util.concurrent.ConcurrentHashMap r10 = r10.f442587d
            r10.put(r11, r12)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "loadInfoImpl: get sdk mode cgi error, default old. set "
            r10.<init>(r11)
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r10, r5)
        Lbd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z75.d0.aa(z75.d0, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object da(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof z75.y
            if (r0 == 0) goto L13
            r0 = r8
            z75.y r0 = (z75.y) r0
            int r1 = r0.f442687g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f442687g = r1
            goto L18
        L13:
            z75.y r0 = new z75.y
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f442685e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442687g
            r3 = 0
            java.lang.String r4 = "MicroMsg.ILinkVoIP.SdkModeHelper"
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 != r5) goto L2e
            java.lang.Object r7 = r0.f442684d
            z75.d0 r7 = (z75.d0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r6.getEnable()
            if (r8 != 0) goto L47
            java.lang.String r7 = "getIsILinkMode: not enable"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r3)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L47:
            z75.x r8 = r6.ga(r7)
            if (r8 != 0) goto L5c
            r0.f442684d = r6
            r0.f442687g = r5
            java.lang.Object r8 = r6.fa(r7, r0)
            if (r8 != r1) goto L58
            return r1
        L58:
            r7 = r6
        L59:
            z75.x r8 = (z75.x) r8
            goto L5d
        L5c:
            r7 = r6
        L5d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getIsILinkMode: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r1 = ", fakeInviteFail "
            r0.append(r1)
            boolean r1 = r7.f442590g
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            boolean r7 = r7.f442590g
            if (r7 != 0) goto L87
            r7 = 0
            if (r8 == 0) goto L82
            boolean r8 = r8.f442678b
            goto L83
        L82:
            r8 = r7
        L83:
            if (r8 == 0) goto L86
            goto L87
        L86:
            r5 = r7
        L87:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: z75.d0.da(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object fa(java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof z75.z
            if (r0 == 0) goto L13
            r0 = r13
            z75.z r0 = (z75.z) r0
            int r1 = r0.f442696h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f442696h = r1
            goto L18
        L13:
            z75.z r0 = new z75.z
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f442694f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442696h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r12 = r0.f442693e
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r0 = r0.f442692d
            z75.d0 r0 = (z75.d0) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L71
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L37:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.concurrent.ConcurrentHashMap r13 = r11.f442588e
            java.lang.Object r2 = r13.get(r12)
            kotlinx.coroutines.q2 r2 = (kotlinx.coroutines.q2) r2
            r4 = 0
            if (r2 == 0) goto L4f
            boolean r5 = r2.a()
            if (r5 == 0) goto L4c
            goto L4d
        L4c:
            r2 = r4
        L4d:
            if (r2 != 0) goto L61
        L4f:
            kotlinx.coroutines.x0 r5 = r11.f442589f
            r6 = 0
            r7 = 0
            z75.a0 r8 = new z75.a0
            r8.<init>(r11, r12, r4)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.q2 r2 = kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            r13.put(r12, r2)
        L61:
            r0.f442692d = r11
            r0.f442693e = r12
            r0.f442696h = r3
            kotlinx.coroutines.b3 r2 = (kotlinx.coroutines.b3) r2
            java.lang.Object r13 = r2.S(r0)
            if (r13 != r1) goto L70
            return r1
        L70:
            r0 = r11
        L71:
            java.util.concurrent.ConcurrentHashMap r13 = r0.f442587d
            java.lang.Object r12 = r13.get(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: z75.d0.fa(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final x ga(String str) {
        x xVar = (x) this.f442587d.get(str);
        if (xVar != null) {
            if (xVar.f442679c > System.currentTimeMillis()) {
                return xVar;
            }
        }
        return null;
    }

    public final boolean getEnable() {
        int iG = c1.f378898a.g(new RepairerConfigILinkVoIPEnable());
        if (iG == -1) {
            m2.j("MicroMsg.ILinkVoIP.SdkModeHelper", "switch: repairer disable", null);
            return false;
        }
        if (iG == 1) {
            m2.j("MicroMsg.ILinkVoIP.SdkModeHelper", "switch: repairer enable", null);
            return true;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_ilink_voip_enable, false);
    }

    public void ma(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        m2.j("MicroMsg.ILinkVoIP.SdkModeHelper", "markUserNotSupport() called with: username = ".concat(username), null);
        this.f442587d.put(username, new x(username, false, 300000 + System.currentTimeMillis()));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void sa(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r10, r0)
            boolean r0 = r9.getEnable()
            if (r0 != 0) goto Lc
            return
        Lc:
            java.lang.String r0 = "preloadMode() called with: username = "
            java.lang.String r0 = r0.concat(r10)
            java.lang.String r1 = "MicroMsg.ILinkVoIP.SdkModeHelper"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<b10.y> r0 = b10.y.class
            bv4.m r0 = bv4.n0.c(r0)
            b10.y r0 = (b10.y) r0
            a10.s0 r0 = (a10.s0) r0
            r0.ya()
            z75.x r0 = r9.ga(r10)
            if (r0 != 0) goto L5c
            java.util.concurrent.ConcurrentHashMap r0 = r9.f442588e
            java.lang.Object r3 = r0.get(r10)
            kotlinx.coroutines.q2 r3 = (kotlinx.coroutines.q2) r3
            if (r3 == 0) goto L47
            boolean r4 = r3.a()
            if (r4 == 0) goto L3c
            goto L3d
        L3c:
            r3 = r2
        L3d:
            if (r3 == 0) goto L47
            java.lang.String r3 = "preloadMode: already loading, skip req"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            oh5.f0 r1 = oh5.f0.f319900a
            goto L48
        L47:
            r1 = r2
        L48:
            if (r1 != 0) goto L5c
            kotlinx.coroutines.x0 r3 = r9.f442589f
            r4 = 0
            r5 = 0
            z75.c0 r6 = new z75.c0
            r6.<init>(r9, r10, r2)
            r7 = 3
            r8 = 0
            kotlinx.coroutines.q2 r1 = kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
            r0.put(r10, r1)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z75.d0.sa(java.lang.String):void");
    }
}
