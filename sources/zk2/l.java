package zk2;

import android.view.ViewGroup;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public abstract class l extends r6 {

    /* renamed from: d */
    public final ViewGroup f445629d;

    /* renamed from: e */
    public final aj0.c f445630e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.i f445631f;

    /* renamed from: g */
    public String f445632g;

    /* renamed from: h */
    public String f445633h;

    /* renamed from: i */
    public kotlinx.coroutines.q2 f445634i;

    /* renamed from: m */
    public final String f445635m;

    public l(ViewGroup root1, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root1, "root1");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f445629d = root1;
        this.f445630e = statusMonitor;
        this.f445631f = basePlugin;
        this.f445635m = "FinderLiveBaseAnimateEntranceWidget";
    }

    public abstract String k();

    public abstract String l();

    public abstract MMPAGView m();

    /* JADX WARN: Removed duplicated region for block: B:63:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(qb2.l4 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.l.n(qb2.l4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.String r18, java.lang.Object r19, kotlin.coroutines.Continuation r20) {
        /*
            r17 = this;
            r10 = r17
            r1 = r19
            r0 = r20
            boolean r2 = r0 instanceof zk2.g
            if (r2 == 0) goto L19
            r2 = r0
            zk2.g r2 = (zk2.g) r2
            int r3 = r2.f445514f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L19
            int r3 = r3 - r4
            r2.f445514f = r3
            goto L1e
        L19:
            zk2.g r2 = new zk2.g
            r2.<init>(r10, r0)
        L1e:
            r11 = r2
            java.lang.Object r0 = r11.f445512d
            uh5.a r12 = uh5.a.f373049d
            int r2 = r11.f445514f
            r13 = 0
            r14 = 1
            if (r2 == 0) goto L39
            if (r2 != r14) goto L31
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r13
            goto Lb9
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            kotlin.ResultKt.throwOnFailure(r0)
            android.view.ViewGroup r0 = r10.f445629d
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L45
            return r13
        L45:
            kotlin.jvm.internal.c0 r3 = new kotlin.jvm.internal.c0
            r3.<init>()
            kotlin.jvm.internal.h0 r6 = new kotlin.jvm.internal.h0
            r6.<init>()
            kotlin.jvm.internal.h0 r8 = new kotlin.jvm.internal.h0
            r8.<init>()
            java.lang.String r0 = ""
            r8.f292782d = r0
            kotlin.jvm.internal.h0 r5 = new kotlin.jvm.internal.h0
            r5.<init>()
            boolean r0 = r1 instanceof com.tencent.mm.rfx.RfxPagFile
            java.lang.String r2 = "path(...)"
            if (r0 == 0) goto L74
            r3.f292771d = r14
            r5.f292782d = r1
            r0 = r1
            com.tencent.mm.rfx.RfxPagFile r0 = (com.tencent.mm.rfx.RfxPagFile) r0
            java.lang.String r0 = r0.path()
            kotlin.jvm.internal.o.f(r0, r2)
            r8.f292782d = r0
            goto L89
        L74:
            boolean r0 = r1 instanceof org.libpag.PAGFile
            if (r0 == 0) goto L89
            r0 = 0
            r3.f292771d = r0
            r6.f292782d = r1
            r0 = r1
            org.libpag.PAGFile r0 = (org.libpag.PAGFile) r0
            java.lang.String r0 = r0.path()
            kotlin.jvm.internal.o.f(r0, r2)
            r8.f292782d = r0
        L89:
            com.tencent.mm.view.MMPAGView r4 = r17.m()
            s65.k2 r0 = s65.k2.f352543a
            s65.i2[] r0 = s65.i2.f352507d
            boolean r0 = r3.f292771d
            r4.o(r0)
            android.widget.ImageView r7 = r17.j()
            r0 = r18
            r10.f445633h = r0
            kotlinx.coroutines.o0 r15 = kotlinx.coroutines.p1.f293216c
            zk2.k r9 = new zk2.k
            r16 = 0
            r0 = r9
            r1 = r19
            r2 = r17
            r13 = r9
            r9 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11.f445514f = r14
            java.lang.Object r0 = kotlinx.coroutines.l.g(r15, r13, r11)
            if (r0 != r12) goto Lb8
            return r12
        Lb8:
            r0 = 0
        Lb9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.l.o(java.lang.String, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void p() {
        kotlinx.coroutines.q2 q2Var = this.f445634i;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        ((zd2.v0) this.f445631f.S0().a(zd2.v0.class)).f444140e4.remove(l());
        String str = l() + " stop loop play";
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j(this.f445635m, str, null);
    }

    public final void q() {
        qb2.l4 l4Var = (qb2.l4) ((zd2.v0) this.f445631f.S0().a(zd2.v0.class)).f444140e4.get(l());
        if (l4Var != null) {
            String str = l() + " restart loop";
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j(this.f445635m, str, null);
            kotlinx.coroutines.q2 q2Var = this.f445634i;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            this.f445634i = ld2.u.n(this.f445631f, null, null, new f(l4Var, this, false, null), 3, null);
        }
    }
}
