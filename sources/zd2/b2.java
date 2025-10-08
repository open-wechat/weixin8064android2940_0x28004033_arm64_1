package zd2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import qb2.fd;
import qb2.id;
import wq4.a16;
import wq4.by3;
import wq4.cy3;

/* loaded from: classes3.dex */
public final class b2 extends e {
    public static final o1 G = new o1(null);
    public static final oh5.g H = oh5.h.a(n1.f443952d);
    public static final List I = ph5.c0.i(1, 20002, 20032, 20034, 1000066, 20035, 20013);

    /* renamed from: J */
    public static final List f443586J = ph5.c0.i(20035, 20013);
    public static final oh5.g K = oh5.h.a(m1.f443940d);
    public final kotlinx.coroutines.flow.h2 A;
    public final kotlinx.coroutines.flow.h2 B;
    public final kotlinx.coroutines.flow.h2 C;
    public oh5.l D;
    public int E;
    public boolean F;

    /* renamed from: f */
    public int f443587f;

    /* renamed from: g */
    public float f443588g;

    /* renamed from: h */
    public final oh5.g f443589h;

    /* renamed from: i */
    public final kotlinx.coroutines.flow.h2 f443590i;

    /* renamed from: m */
    public final kotlinx.coroutines.flow.i2 f443591m;

    /* renamed from: n */
    public final kotlinx.coroutines.flow.i2 f443592n;

    /* renamed from: o */
    public final oh5.g f443593o;

    /* renamed from: p */
    public final kotlinx.coroutines.flow.h2 f443594p;

    /* renamed from: q */
    public final kotlinx.coroutines.flow.i2 f443595q;

    /* renamed from: r */
    public List f443596r;

    /* renamed from: s */
    public List f443597s;

    /* renamed from: t */
    public List f443598t;

    /* renamed from: u */
    public boolean f443599u;

    /* renamed from: v */
    public by3 f443600v;

    /* renamed from: w */
    public q1 f443601w;

    /* renamed from: x */
    public final kotlinx.coroutines.flow.h2 f443602x;

    /* renamed from: y */
    public final kotlinx.coroutines.flow.h2 f443603y;

    /* renamed from: z */
    public final kotlinx.coroutines.flow.h2 f443604z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443587f = 2;
        this.f443588g = 0.8f;
        this.f443589h = oh5.h.a(x1.f444327d);
        zk5.u uVar = zk5.u.DROP_OLDEST;
        this.f443590i = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_MODE_NEW_INT_SYNC, 1);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        this.f443591m = kotlinx.coroutines.flow.h3.a(Boolean.valueOf(((Integer) objM).intValue() == 1));
        this.f443592n = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.f443593o = oh5.h.a(a2.f443567d);
        this.f443594p = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        this.f443595q = kotlinx.coroutines.flow.h3.a(Boolean.TRUE);
        this.f443602x = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        this.f443603y = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        this.f443604z = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        this.A = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        this.B = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        this.C = kotlinx.coroutines.flow.q2.a(0, 1, uVar);
        this.E = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0063 A[PHI: r2
  0x0063: PHI (r2v3 java.util.LinkedList) = (r2v2 java.util.LinkedList), (r2v4 java.util.LinkedList) binds: [B:74:0x0050, B:78:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void M3(zd2.b2 r5, int r6, int r7, java.lang.Object r8) {
        /*
            r7 = r7 & 1
            if (r7 == 0) goto L6
            r6 = 8
        L6:
            zd2.q1 r7 = r5.f443601w
            r8 = 0
            if (r7 == 0) goto Le
            zd2.w1 r7 = r7.f444008a
            goto Lf
        Le:
            r7 = r8
        Lf:
            zd2.w1 r0 = zd2.w1.f444293e
            if (r7 != r0) goto Lc9
            java.util.List r7 = r5.F3()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto Lc9
            java.lang.Class<zd2.t4> r7 = zd2.t4.class
            androidx.lifecycle.c1 r7 = r5.business(r7)     // Catch: java.lang.Exception -> Lc3
            zd2.t4 r7 = (zd2.t4) r7     // Catch: java.lang.Exception -> Lc3
            java.util.List r7 = r7.f444085f     // Catch: java.lang.Exception -> Lc3
            int r7 = r7.size()     // Catch: java.lang.Exception -> Lc3
            java.lang.Class<zd2.t4> r0 = zd2.t4.class
            androidx.lifecycle.c1 r0 = r5.business(r0)     // Catch: java.lang.Exception -> Lc3
            zd2.t4 r0 = (zd2.t4) r0     // Catch: java.lang.Exception -> Lc3
            java.util.List r0 = r0.f444085f     // Catch: java.lang.Exception -> Lc3
            monitor-enter(r0)     // Catch: java.lang.Exception -> Lc3
            int r1 = r0.size()     // Catch: java.lang.Throwable -> Lc0
            int r1 = r1 + (-1)
            r2 = r8
            if (r1 < 0) goto L68
        L3f:
            int r3 = r1 + (-1)
            java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Throwable -> Lc0
            qb2.fd r1 = (qb2.fd) r1     // Catch: java.lang.Throwable -> Lc0
            zd2.o1 r4 = zd2.b2.G     // Catch: java.lang.Throwable -> Lc0
            kotlin.jvm.internal.o.d(r1)     // Catch: java.lang.Throwable -> Lc0
            boolean r4 = r4.d(r1)     // Catch: java.lang.Throwable -> Lc0
            if (r4 == 0) goto L63
            if (r2 != 0) goto L59
            java.util.LinkedList r2 = new java.util.LinkedList     // Catch: java.lang.Throwable -> Lc0
            r2.<init>()     // Catch: java.lang.Throwable -> Lc0
        L59:
            r2.add(r1)     // Catch: java.lang.Throwable -> Lc0
            int r1 = r2.size()     // Catch: java.lang.Throwable -> Lc0
            if (r1 < r6) goto L63
            goto L68
        L63:
            if (r3 >= 0) goto L66
            goto L68
        L66:
            r1 = r3
            goto L3f
        L68:
            monitor-exit(r0)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r0 = "MMFinder.LiveDanmakuSlice"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc3
            r1.<init>()     // Catch: java.lang.Exception -> Lc3
            java.lang.String r3 = "LiveDanmaku_step1_3\uff0cinsertInitCommentList commentSize:"
            r1.append(r3)     // Catch: java.lang.Exception -> Lc3
            r1.append(r7)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r7 = ",initSize:"
            r1.append(r7)     // Catch: java.lang.Exception -> Lc3
            r1.append(r6)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r6 = ",final init size:"
            r1.append(r6)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L90
            int r6 = r2.size()     // Catch: java.lang.Exception -> Lc3
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> Lc3
            goto L91
        L90:
            r6 = r8
        L91:
            r1.append(r6)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> Lc3
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r8)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto Lc9
            java.util.List r6 = r5.F3()     // Catch: java.lang.Exception -> Lc3
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Exception -> Lc3
            if (r6 == 0) goto Lc9
            boolean r6 = r2.isEmpty()     // Catch: java.lang.Exception -> Lc3
            r6 = r6 ^ 1
            if (r6 == 0) goto Lc9
            java.util.List r6 = r5.F3()     // Catch: java.lang.Exception -> Lc3
            r6.addAll(r2)     // Catch: java.lang.Exception -> Lc3
            kotlinx.coroutines.flow.h2 r5 = r5.f443590i     // Catch: java.lang.Exception -> Lc3
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> Lc3
            kotlinx.coroutines.flow.p2 r5 = (kotlinx.coroutines.flow.p2) r5     // Catch: java.lang.Exception -> Lc3
            r5.e(r6)     // Catch: java.lang.Exception -> Lc3
            goto Lc9
        Lc0:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Exception -> Lc3
            throw r5     // Catch: java.lang.Exception -> Lc3
        Lc3:
            r5 = move-exception
            java.lang.String r6 = "insertInitCommentList"
            j42.c.a(r5, r6)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.b2.M3(zd2.b2, int, int, java.lang.Object):void");
    }

    public final void A3(LinkedList msgList) {
        oh5.f0 f0Var;
        w1 w1Var;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        q1 q1Var = this.f443601w;
        if (q1Var == null || (w1Var = q1Var.f444008a) == null) {
            f0Var = null;
        } else {
            int iOrdinal = w1Var.ordinal();
            o1 o1Var = G;
            tb2.e eVar = this.f443727d;
            if (iOrdinal != 0) {
                if (iOrdinal == 1 && (!msgList.isEmpty())) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : msgList) {
                        if (o1Var.d((fd) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    if (md2.j4.f304079a.E()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "LiveDanmaku_step1\uff0cdanmaku msg update size:" + msgList.size() + ",filterList size:" + arrayList.size() + ",total size:" + ((b2) eVar.a(b2.class)).F3().size(), null);
                    }
                    if (!arrayList.isEmpty()) {
                        F3().addAll(msgList);
                        ((kotlinx.coroutines.flow.p2) this.f443590i).e(Boolean.TRUE);
                    }
                }
            } else if (G3()) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : msgList) {
                    fd fdVar = (fd) obj2;
                    boolean z16 = false;
                    if (fdVar.k()) {
                        int iO = fdVar.o();
                        if ((ph5.z.D((int[]) ((oh5.n) H).getValue(), iO) && ((Boolean) ((kotlinx.coroutines.flow.g3) this.f443595q).getValue()).booleanValue()) || (iO == 4) || (iO == 7)) {
                            z16 = true;
                        }
                    }
                    if (z16) {
                        arrayList2.add(obj2);
                    }
                }
                if (!(!arrayList2.isEmpty())) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    if (md2.j4.f304079a.E()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "LiveDanmaku_step1\uff0cprivilege msg update size:" + arrayList2.size() + ",total size:" + ((b2) eVar.a(b2.class)).L3().size(), null);
                    }
                    L3().addAll(arrayList2);
                    ((kotlinx.coroutines.flow.p2) this.f443594p).e(Boolean.TRUE);
                }
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MMFinder.LiveDanmakuSlice", "addCommentMsgList but commentConfig is null!", null);
        }
    }

    public final void B3(fd fdVar, boolean z16) {
        oh5.f0 f0Var;
        w1 w1Var;
        q1 q1Var = this.f443601w;
        if (q1Var == null || (w1Var = q1Var.f444008a) == null) {
            f0Var = null;
        } else {
            int iOrdinal = w1Var.ordinal();
            boolean z17 = true;
            if (iOrdinal != 0) {
                if (iOrdinal == 1 && fdVar != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "LiveDanmaku_step1\uff0cupdate danmaku msg:" + fdVar.j(), null);
                    F3().add(fdVar);
                    if (z16) {
                        ((kotlinx.coroutines.flow.p2) this.f443590i).e(Boolean.TRUE);
                    }
                }
            } else if (G3() && fdVar != null) {
                if (!fdVar.k() || (!ph5.z.D((int[]) ((oh5.n) H).getValue(), fdVar.o()) && fdVar.o() != 4)) {
                    z17 = false;
                }
                fd fdVar2 = z17 ? fdVar : null;
                if (fdVar2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "LiveDanmaku_step1\uff0cupdate privilege msg:" + fdVar.j(), null);
                    L3().add(fdVar2);
                    if (z16) {
                        ((kotlinx.coroutines.flow.p2) this.f443594p).e(Boolean.TRUE);
                    }
                }
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MMFinder.LiveDanmakuSlice", "addCommentMsgList but commentConfig is null!", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C3(qb2.fd r10) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.b2.C3(qb2.fd):void");
    }

    public final boolean D3(boolean z16) {
        if (z16) {
            return (((Boolean) ((kotlinx.coroutines.flow.g3) this.f443592n).getValue()).booleanValue() && ((Boolean) ((kotlinx.coroutines.flow.g3) this.f443591m).getValue()).booleanValue()) && !((v0) business(v0.class)).D4();
        }
        return false;
    }

    public final q1 E3() {
        if (this.f443601w == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "getCommentConfigInfo is null!", null);
        }
        return this.f443601w;
    }

    public final List F3() {
        return (List) ((oh5.n) this.f443589h).getValue();
    }

    public final boolean G3() {
        return !ah0.v.y(((v0) business(v0.class)).G1, 536870912);
    }

    public final a16 I3() {
        by3 by3Var;
        List list = this.f443598t;
        if (list == null || (by3Var = (by3) ph5.n0.X(list)) == null) {
            return null;
        }
        return (a16) by3Var.getCustom(5);
    }

    public final int J3() {
        by3 by3Var;
        if (!this.f443599u || (by3Var = this.f443600v) == null) {
            return -1;
        }
        if (by3Var != null) {
            return by3Var.getInteger(0);
        }
        return 0;
    }

    public final String K3() {
        by3 by3Var;
        by3 by3Var2;
        cy3 cy3Var;
        String string;
        if (!this.f443599u || (by3Var = this.f443600v) == null) {
            return "";
        }
        return (!(by3Var != null && by3Var.getInteger(0) == 4) || (by3Var2 = this.f443600v) == null || (cy3Var = (cy3) by3Var2.getCustom(4)) == null || (string = cy3Var.getString(0)) == null) ? "" : string;
    }

    public final List L3() {
        return (List) ((oh5.n) this.f443593o).getValue();
    }

    public final void N3(String source, long j16) {
        kotlin.jvm.internal.o.g(source, "source");
        xb5.h[] hVarArr = xb5.h.f422277d;
        boolean z16 = !ah0.v.z(j16, 1);
        kotlinx.coroutines.flow.i2 i2Var = this.f443592n;
        if (z16 != ((Boolean) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", source + " onMsgExtFlagUpdate change " + ((Boolean) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).booleanValue() + " to " + z16, null);
            ((kotlinx.coroutines.flow.g3) i2Var).i(Boolean.valueOf(z16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(kotlinx.coroutines.flow.k r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof zd2.z1
            if (r0 == 0) goto L13
            r0 = r8
            zd2.z1 r0 = (zd2.z1) r0
            int r1 = r0.f444382f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f444382f = r1
            goto L18
        L13:
            zd2.z1 r0 = new zd2.z1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f444380d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f444382f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4c
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.i2 r8 = r5.f443592n
            if (r7 == 0) goto L4f
            kotlinx.coroutines.flow.j r7 = kotlinx.coroutines.flow.l.i(r8, r4)
            r0.f444382f = r4
            kotlinx.coroutines.flow.q0 r7 = (kotlinx.coroutines.flow.q0) r7
            java.lang.Object r6 = r7.a(r6, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        L4f:
            r0.f444382f = r3
            kotlinx.coroutines.flow.g3 r8 = (kotlinx.coroutines.flow.g3) r8
            java.lang.Object r6 = r8.a(r6, r0)
            if (r6 != r1) goto L5a
            return r1
        L5a:
            oh5.d r6 = new oh5.d
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.b2.O3(kotlinx.coroutines.flow.k, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void P3(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "modify danmakuAlphaValue from:" + this.f443588g + " to " + f16, null);
        this.f443588g = f16;
    }

    public final void Q3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "set haveEnableCommentDanmaku from :" + this.F + " to " + z16, null);
        this.F = z16;
    }

    public final void R3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "set curRows from " + this.E + " to " + i16, null);
        this.E = i16;
    }

    public final void S3(by3 by3Var) {
        this.f443600v = by3Var;
        if (!(by3Var != null && by3Var.getInteger(0) == 4)) {
            StringBuilder sb6 = new StringBuilder("selectedFloatMsg: msg_type=");
            sb6.append(by3Var != null ? Integer.valueOf(by3Var.getInteger(0)) : null);
            sb6.append(", remain_count=");
            sb6.append(by3Var != null ? Integer.valueOf(by3Var.getInteger(2)) : null);
            sb6.append(", used_count=");
            sb6.append(by3Var != null ? Integer.valueOf(by3Var.getInteger(1)) : null);
            sb6.append(", priority=");
            sb6.append(by3Var != null ? Integer.valueOf(by3Var.getInteger(3)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", sb6.toString(), null);
            return;
        }
        StringBuilder sb7 = new StringBuilder("selectedFloatMsg: msg_type=");
        sb7.append(by3Var.getInteger(0));
        sb7.append(", decoration_level=");
        cy3 cy3Var = (cy3) by3Var.getCustom(4);
        sb7.append(cy3Var != null ? Integer.valueOf(cy3Var.getInteger(5)) : null);
        sb7.append(", unit_price_in_wecoin=");
        cy3 cy3Var2 = (cy3) by3Var.getCustom(4);
        sb7.append(cy3Var2 != null ? Long.valueOf(cy3Var2.getLong(2)) : null);
        sb7.append(", product_id=");
        cy3 cy3Var3 = (cy3) by3Var.getCustom(4);
        sb7.append(cy3Var3 != null ? cy3Var3.getString(0) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", sb7.toString(), null);
    }

    public final void T3(oh5.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "updateLikeMsgCallback " + lVar, null);
        this.D = lVar;
    }

    public final boolean U3() {
        a16 a16VarI3 = I3();
        if (a16VarI3 != null) {
            return a16VarI3.getInteger(0) > 0 && !TextUtils.isEmpty(a16VarI3.getString(2)) && (a16VarI3.getLong(3) > 0L ? 1 : (a16VarI3.getLong(3) == 0L ? 0 : -1)) >= 0;
        }
        return false;
    }

    public final void V3(String source, Object updateMsg) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(updateMsg, "updateMsg");
        if (updateMsg instanceof fd) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(source);
            sb6.append(" syncCommentLikeMsg ");
            fd fdVar = (fd) updateMsg;
            sb6.append(fdVar.i());
            sb6.append(':');
            sb6.append(fdVar.j());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", sb6.toString(), null);
        } else if (updateMsg instanceof yd2.i0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(source);
            sb7.append(" syncBoxLikeMsg ");
            yd2.i0 i0Var = (yd2.i0) updateMsg;
            sb7.append(((yd2.c) i0Var).b());
            sb7.append(':');
            sb7.append(i0Var.j());
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", sb7.toString(), null);
        }
        ((kotlinx.coroutines.flow.p2) this.C).e(updateMsg);
    }

    public final void W3(fd updateMsg) {
        kotlin.jvm.internal.o.g(updateMsg, "updateMsg");
        String strE = updateMsg.e();
        oh5.l lVar = this.D;
        if (kotlin.jvm.internal.o.b(strE, lVar != null ? (String) lVar.f319907d : null)) {
            oh5.l lVar2 = this.D;
            boolean z16 = false;
            if (lVar2 != null && ((Number) lVar2.f319908e).intValue() == 1) {
                T3(null);
                V3("commentMsg", updateMsg);
                return;
            }
            oh5.l lVar3 = this.D;
            if (lVar3 != null && ((Number) lVar3.f319908e).intValue() == 2) {
                z16 = true;
            }
            if (z16) {
                T3(null);
                id idVar = updateMsg instanceof id ? (id) updateMsg : null;
                if (idVar != null) {
                    idVar.b(true);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "syncLikeMsg for danmaku, " + updateMsg.i() + ':' + updateMsg.j(), null);
            }
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f443601w = null;
        this.f443596r = null;
        this.f443597s = null;
        this.f443599u = false;
        T3(null);
        Q3(false);
    }
}
