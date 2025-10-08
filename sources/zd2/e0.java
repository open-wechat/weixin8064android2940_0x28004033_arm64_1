package zd2;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import nt0.kc;
import wq4.al2;
import wq4.kg1;
import wq4.rq0;
import wq4.xa1;
import wq4.yl;

/* loaded from: classes3.dex */
public final class e0 extends e {

    /* renamed from: v */
    public static int f443729v;

    /* renamed from: f */
    public final kotlinx.coroutines.flow.i2 f443730f;

    /* renamed from: g */
    public boolean f443731g;

    /* renamed from: h */
    public final c65.c f443732h;

    /* renamed from: i */
    public boolean f443733i;

    /* renamed from: m */
    public androidx.lifecycle.j0 f443734m;

    /* renamed from: n */
    public long f443735n;

    /* renamed from: o */
    public int f443736o;

    /* renamed from: p */
    public boolean f443737p;

    /* renamed from: q */
    public long f443738q;

    /* renamed from: r */
    public int f443739r;

    /* renamed from: s */
    public yd2.h0 f443740s;

    /* renamed from: t */
    public al2 f443741t;

    /* renamed from: u */
    public yd2.g f443742u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443730f = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.f443732h = new c65.c();
        this.f443733i = true;
        this.f443734m = new androidx.lifecycle.j0();
        this.f443736o = -1;
        this.f443737p = true;
    }

    public final void A3(kg1 box) {
        yd2.j0 j0VarC;
        yl ylVar;
        yd2.j0 j0Var;
        kotlin.jvm.internal.o.g(box, "box");
        com.tencent.mm.plugin.finder.assist.p0 p0Var = com.tencent.mm.plugin.finder.assist.p0.f96971a;
        p0Var.c("Finder.LiveBoxSlice", "LiveBoxSlice enterBox: " + box.getString(1));
        String string = box.getString(1);
        if (string == null) {
            string = "";
        }
        boolean z16 = false;
        if (string.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LiveBoxSlice", "enterBox but boxId isEmpty", null);
            return;
        }
        kg1 kg1Var = (kg1) this.f443734m.getValue();
        if (kotlin.jvm.internal.o.b(kg1Var != null ? kg1Var.getString(1) : null, string)) {
            return;
        }
        yd2.h0 h0Var = this.f443740s;
        if (h0Var != null) {
            long jC = kc.c();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) h0Var.f434908c.getValue();
            if (concurrentHashMap != null && concurrentHashMap.containsKey(string)) {
                z16 = true;
            }
            if (z16) {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) h0Var.f434908c.getValue();
                if (concurrentHashMap2 != null && (j0Var = (yd2.j0) concurrentHashMap2.get(string)) != null) {
                    j0Var.f434922c = jC;
                    j0Var.f434923d.f415308h = jC;
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.BoxDataStore", "enterBox without prepare", null);
            }
        }
        yd2.h0 h0Var2 = this.f443740s;
        if (h0Var2 != null && (j0VarC = h0Var2.c()) != null && (ylVar = j0VarC.f434923d) != null) {
            p0Var.c("Finder.LiveBoxSlice", "LiveBoxSlice startPollingMsg, boxContext hashCode:" + ylVar.hashCode() + ", logInfo: " + p0Var.b(ylVar));
            yd2.h0 h0Var3 = this.f443740s;
            if (h0Var3 != null) {
                al2 al2Var = this.f443741t;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "startPollingMsg, boxId:" + box.getString(1) + ", boxContext " + p0Var.b(ylVar) + ", " + ylVar.f415305e, null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "stopPollingMsg", null);
                xd2.l0 l0Var = h0Var3.f434912g;
                if (l0Var != null) {
                    kotlinx.coroutines.q2 q2Var = l0Var.f422688d;
                    if (q2Var != null) {
                        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    }
                    l0Var.f422688d = null;
                }
                xd2.l0 l0Var2 = new xd2.l0(new yd2.s(h0Var3, box, ylVar, al2Var), kotlinx.coroutines.p1.f293216c, 1000L);
                h0Var3.f434912g = l0Var2;
                l0Var2.f422688d = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(l0Var2.f422686b), null, null, new xd2.k0(l0Var2, null), 3, null);
            }
        }
        this.f443734m.setValue(box);
        this.f443735n = kc.c();
    }

    public final void B3() {
        StringBuilder sb6 = new StringBuilder("LiveBoxSlice exitBox: ");
        kg1 kg1Var = (kg1) this.f443734m.getValue();
        sb6.append(kg1Var != null ? kg1Var.getString(1) : null);
        String str = sb6.toString();
        kotlin.jvm.internal.o.g(str, "str");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveBoxSlice", "mainFlowLog ".concat(str), null);
        if (this.f443734m.getValue() == null) {
            return;
        }
        StringBuilder sb7 = new StringBuilder("LiveBoxSlice stopPollingMsg: ");
        kg1 kg1Var2 = (kg1) this.f443734m.getValue();
        sb7.append(kg1Var2 != null ? kg1Var2.getString(1) : null);
        String str2 = sb7.toString();
        kotlin.jvm.internal.o.g(str2, "str");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveBoxSlice", "mainFlowLog ".concat(str2), null);
        yd2.h0 h0Var = this.f443740s;
        if (h0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "stopPollingMsg", null);
            xd2.l0 l0Var = h0Var.f434912g;
            if (l0Var != null) {
                kotlinx.coroutines.q2 q2Var = l0Var.f422688d;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                l0Var.f422688d = null;
            }
        }
        this.f443734m.setValue(null);
        this.f443735n = 0L;
    }

    public final androidx.lifecycle.j0 C3() {
        return this.f443734m;
    }

    public final boolean D3() {
        kg1 kg1Var = (kg1) this.f443734m.getValue();
        if (kg1Var == null) {
            return false;
        }
        int integer = kg1Var.getInteger(0);
        int i16 = xb5.v.f422314a;
        return integer == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object E3(wq4.al2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof zd2.z
            if (r0 == 0) goto L13
            r0 = r8
            zd2.z r0 = (zd2.z) r0
            int r1 = r0.f444361g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f444361g = r1
            goto L18
        L13:
            zd2.z r0 = new zd2.z
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f444359e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f444361g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r7 = r0.f444358d
            zd2.e0 r7 = (zd2.e0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L89
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "LiveBoxSlice initData, hasInit:"
            r8.<init>(r2)
            boolean r2 = r6.f443731g
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = "str"
            kotlin.jvm.internal.o.g(r8, r2)
            java.lang.String r2 = "mainFlowLog "
            java.lang.String r8 = r2.concat(r8)
            java.lang.String r2 = "Finder.LiveBoxSlice"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r5)
            r6.f443741t = r7
            boolean r7 = r6.f443731g
            if (r7 != 0) goto La2
            r6.f443731g = r4
            yd2.n r7 = yd2.n.f434939a
            java.lang.Class<zd2.x0> r7 = zd2.x0.class
            androidx.lifecycle.c1 r7 = r6.business(r7)
            zd2.x0 r7 = (zd2.x0) r7
            wq4.jp1 r7 = r7.f444317q
            r8 = 0
            long r7 = r7.getLong(r8)
            r0.f444358d = r6
            r0.f444361g = r4
            yd2.k r2 = new yd2.k
            java.lang.String r4 = "initData"
            r2.<init>(r4, r7, r5)
            java.lang.Object r7 = kotlinx.coroutines.y0.f(r2, r0)
            if (r7 != r1) goto L84
            goto L85
        L84:
            r7 = r3
        L85:
            if (r7 != r1) goto L88
            return r1
        L88:
            r7 = r6
        L89:
            yd2.g r8 = new yd2.g
            r8.<init>()
            r7.f443742u = r8
            yd2.h0 r8 = new yd2.h0
            yd2.g r0 = r7.f443742u
            if (r0 != 0) goto L9b
            yd2.g r0 = new yd2.g
            r0.<init>()
        L9b:
            tb2.e r1 = r7.f443727d
            r8.<init>(r1, r0)
            r7.f443740s = r8
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.e0.E3(wq4.al2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void F3(String tag, xa1 msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = "postLikeMsg, seq:" + msg.getLong(12);
        kotlin.jvm.internal.o.g(str, "str");
        com.tencent.mm.sdk.platformtools.m2.j(tag, "localLikeLog ".concat(str), null);
        yd2.h0 h0Var = this.f443740s;
        if (!(h0Var != null ? h0Var.h(msg) : false)) {
            com.tencent.mm.sdk.platformtools.m2.j(tag, "update failed, don't request cgi", null);
            return;
        }
        g32.f2 f2Var = new g32.f2(msg, this.f443727d, this.f443741t);
        rq0 rq0Var = (rq0) f2Var.f235451u.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(6, 1);
        }
        ma5.g gVarJ = f2Var.j();
        gVarJ.m(this.f443732h);
        gVarJ.K(new a0(tag, this, msg));
    }

    public final void G3(String boxId, xa1 msg) {
        kotlin.jvm.internal.o.g(boxId, "boxId");
        kotlin.jvm.internal.o.g(msg, "msg");
        yd2.h0 h0Var = this.f443740s;
        yd2.c cVarB = null;
        if (h0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "insertLocal " + msg.getString(2), null);
            cVarB = yd2.h0.f434904i.b(msg);
            if (cVarB != null) {
                cVarB.f434883d = true;
                ah0.v.V(new yd2.c0(h0Var, boxId, cVarB));
            }
        }
        g32.f2 f2Var = new g32.f2(msg, this.f443727d, this.f443741t);
        rq0 rq0Var = (rq0) f2Var.f235451u.getCustom(1);
        if (rq0Var != null) {
            rq0Var.set(6, 1);
        }
        ma5.g gVarJ = f2Var.j();
        gVarJ.m(this.f443732h);
        gVarJ.K(new c0(cVarB, this));
    }

    public final Object I3(String str, boolean z16, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        return kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new d0(str, this, z16, null), continuation);
    }

    public final void J3(boolean z16) {
        if (z16 != this.f443737p) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveBoxSlice", "reachLastVisibleComment from " + this.f443737p + " to " + z16 + '!', null);
        }
        this.f443737p = z16;
    }

    public final void K3(int i16) {
        if (i16 != this.f443739r) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveBoxSlice", "unReadAtMeMsgPos from " + this.f443739r + " to " + i16, null);
        }
        this.f443739r = i16;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f443732h.dead();
        this.f443734m = new androidx.lifecycle.j0();
        yd2.h0 h0Var = this.f443740s;
        if (h0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "release", null);
            h0Var.f434908c = new androidx.lifecycle.j0(new ConcurrentHashMap());
            h0Var.f434909d.clear();
            h0Var.f434910e = new androidx.lifecycle.j0(new ConcurrentHashMap());
            xd2.l0 l0Var = h0Var.f434912g;
            if (l0Var != null) {
                kotlinx.coroutines.q2 q2Var = l0Var.f422688d;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                l0Var.f422688d = null;
            }
            h0Var.f434912g = null;
            xd2.l0 l0Var2 = h0Var.f434913h;
            if (l0Var2 != null) {
                kotlinx.coroutines.q2 q2Var2 = l0Var2.f422688d;
                if (q2Var2 != null) {
                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                }
                l0Var2.f422688d = null;
            }
            h0Var.f434913h = null;
        }
        this.f443740s = null;
        this.f443742u = null;
        this.f443736o = -1;
        J3(true);
        this.f443731g = false;
        this.f443738q = 0L;
        K3(0);
        this.f443735n = 0L;
    }
}
