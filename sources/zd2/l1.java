package zd2;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.gu1;
import wq4.hu1;
import wq4.k47;
import wq4.m86;
import wq4.mg1;
import wq4.sw0;
import x52.nl;

/* loaded from: classes3.dex */
public final class l1 extends e {

    /* renamed from: f */
    public final String f443904f;

    /* renamed from: g */
    public n82.b f443905g;

    /* renamed from: h */
    public final kotlinx.coroutines.flow.i2 f443906h;

    /* renamed from: i */
    public final kotlinx.coroutines.flow.i2 f443907i;

    /* renamed from: m */
    public final kotlinx.coroutines.flow.i2 f443908m;

    /* renamed from: n */
    public String f443909n;

    /* renamed from: o */
    public int f443910o;

    /* renamed from: p */
    public boolean f443911p;

    /* renamed from: q */
    public int f443912q;

    /* renamed from: r */
    public String f443913r;

    /* renamed from: s */
    public String f443914s;

    /* renamed from: t */
    public m86 f443915t;

    /* renamed from: u */
    public final oh5.g f443916u;

    /* renamed from: v */
    public boolean f443917v;

    /* renamed from: w */
    public final List f443918w;

    /* renamed from: x */
    public mg1 f443919x;

    /* renamed from: y */
    public sw0 f443920y;

    /* renamed from: z */
    public boolean f443921z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443904f = "LiveCreatePrepareSlice";
        this.f443906h = kotlinx.coroutines.flow.h3.a(null);
        this.f443907i = kotlinx.coroutines.flow.h3.a(null);
        this.f443908m = kotlinx.coroutines.flow.h3.a(null);
        this.f443909n = "";
        this.f443913r = "";
        this.f443914s = "";
        this.f443916u = oh5.h.a(a1.f443566d);
        this.f443918w = ph5.b0.c(3);
    }

    public final boolean A3(k47 checkMode, LinkedList infoList) {
        boolean z16;
        Object next;
        kotlin.jvm.internal.o.g(checkMode, "checkMode");
        kotlin.jvm.internal.o.g(infoList, "infoList");
        Iterator it = infoList.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((gu1) next).getInteger(0) == checkMode.f402894d) {
                break;
            }
        }
        gu1 gu1Var = (gu1) next;
        if (gu1Var == null) {
            return false;
        }
        int iOrdinal = checkMode.ordinal();
        if (iOrdinal != 0 && (iOrdinal == 1 ? !(ah0.v.y(gu1Var.getInteger(3), 2) || ah0.v.y(gu1Var.getInteger(3), 8)) : !(iOrdinal == 3 && (ah0.v.y(gu1Var.getInteger(3), 1) || ah0.v.y(gu1Var.getInteger(3), 2))))) {
            z16 = false;
        }
        return z16;
    }

    public final boolean B3() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.f420592x5).getValue()).p()).intValue() == 1 || eo.e0.e() || eo.e0.d();
    }

    public final void C3(hu1 hu1Var, String str, String str2) {
        n82.b bVar;
        com.tencent.mm.sdk.platformtools.m2.j(this.f443904f, "[initGameModeFromCache] lastPostLiveGameAppId = " + str, null);
        String str3 = str.length() > 0 ? str : null;
        if (str3 == null || (bVar = this.f443905g) == null) {
            return;
        }
        kotlinx.coroutines.l.d(bVar, null, null, new c1(str3, this, str2, hu1Var, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:378:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x067a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3(android.content.Intent r31, qb2.k4 r32) {
        /*
            Method dump skipped, instructions count: 1811
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.l1.D3(android.content.Intent, qb2.k4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E3(wq4.hu1 r10) {
        /*
            r9 = this;
            java.lang.String r0 = "[saveLastPostLiveMode] appId = "
            java.lang.String r1 = "[saveLastPostLiveMode] modeStr = "
            java.lang.String r2 = "[saveLastPostLiveMode] mode = "
            r3 = 0
            java.lang.String r4 = r9.f443904f
            r5 = 0
            if (r10 == 0) goto L11
            int r6 = r10.getInteger(r3)     // Catch: java.lang.Exception -> Lca
            goto L12
        L11:
            r6 = r3
        L12:
            r7 = 1
            if (r6 != r7) goto L22
            if (r10 == 0) goto L1c
            int r6 = r10.getInteger(r7)     // Catch: java.lang.Exception -> Lca
            goto L1d
        L1c:
            r6 = -1
        L1d:
            r8 = 2
            if (r6 != r8) goto L22
            r6 = r7
            goto L23
        L22:
            r6 = r3
        L23:
            if (r6 == 0) goto L31
            boolean r6 = r9.B3()     // Catch: java.lang.Exception -> Lca
            if (r6 == 0) goto L31
            java.lang.String r10 = "[saveLastPostLiveMode] dont save landscape mode}"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)     // Catch: java.lang.Exception -> Lca
            return
        L31:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lca
            r6.<init>(r2)     // Catch: java.lang.Exception -> Lca
            if (r10 == 0) goto L3d
            org.json.JSONObject r2 = ah0.b0.g(r10)     // Catch: java.lang.Exception -> Lca
            goto L3e
        L3d:
            r2 = r5
        L3e:
            r6.append(r2)     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r6.toString()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r5)     // Catch: java.lang.Exception -> Lca
            if (r10 == 0) goto L71
            org.json.JSONObject r2 = r10.toJSON()     // Catch: java.lang.Exception -> Lca
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lca
            r6.<init>(r1)     // Catch: java.lang.Exception -> Lca
            r6.append(r2)     // Catch: java.lang.Exception -> Lca
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r5)     // Catch: java.lang.Exception -> Lca
            rg0.b0 r1 = rg0.j1.u()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.storage.r2 r1 = r1.d()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_MODE_STRING_SYNC     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Lca
            r1.x(r6, r2)     // Catch: java.lang.Exception -> Lca
            oh5.f0 r1 = oh5.f0.f319900a     // Catch: java.lang.Exception -> Lca
            goto L72
        L71:
            r1 = r5
        L72:
            java.lang.String r2 = ""
            if (r1 != 0) goto L83
            rg0.b0 r1 = rg0.j1.u()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.storage.r2 r1 = r1.d()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_MODE_STRING_SYNC     // Catch: java.lang.Exception -> Lca
            r1.x(r6, r2)     // Catch: java.lang.Exception -> Lca
        L83:
            if (r10 == 0) goto L8e
            int r10 = r10.getInteger(r3)     // Catch: java.lang.Exception -> Lca
            r1 = 3
            if (r10 != r1) goto L8e
            r10 = r7
            goto L8f
        L8e:
            r10 = r3
        L8f:
            if (r10 == 0) goto Le0
            java.lang.Class<zd2.z0> r10 = zd2.z0.class
            androidx.lifecycle.c1 r10 = r9.business(r10)     // Catch: java.lang.Exception -> Lca
            zd2.z0 r10 = (zd2.z0) r10     // Catch: java.lang.Exception -> Lca
            kotlinx.coroutines.flow.i2 r10 = r10.f444365i     // Catch: java.lang.Exception -> Lca
            kotlinx.coroutines.flow.g3 r10 = (kotlinx.coroutines.flow.g3) r10     // Catch: java.lang.Exception -> Lca
            java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Exception -> Lca
            wq4.ny2 r10 = (wq4.ny2) r10     // Catch: java.lang.Exception -> Lca
            if (r10 == 0) goto Lb5
            com.tencent.mm.protobuf.f r10 = r10.getCustom(r7)     // Catch: java.lang.Exception -> Lca
            wq4.zw2 r10 = (wq4.zw2) r10     // Catch: java.lang.Exception -> Lca
            if (r10 == 0) goto Lb5
            java.lang.String r10 = r10.getString(r3)     // Catch: java.lang.Exception -> Lca
            if (r10 != 0) goto Lb4
            goto Lb5
        Lb4:
            r2 = r10
        Lb5:
            java.lang.String r10 = r0.concat(r2)     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)     // Catch: java.lang.Exception -> Lca
            rg0.b0 r10 = rg0.j1.u()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.storage.r2 r10 = r10.d()     // Catch: java.lang.Exception -> Lca
            com.tencent.mm.storage.y2 r0 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_GAME_APPID_STRING_SYNC     // Catch: java.lang.Exception -> Lca
            r10.x(r0, r2)     // Catch: java.lang.Exception -> Lca
            goto Le0
        Lca:
            r10 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[saveLastPostLiveMode] e = "
            r0.<init>(r1)
            java.lang.String r10 = r10.getMessage()
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r10, r5)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.l1.E3(wq4.hu1):void");
    }

    public final void F3() {
        hu1 hu1Var = new hu1();
        hu1Var.set(0, 1);
        hu1Var.set(1, 1);
        ((kotlinx.coroutines.flow.g3) ((z0) business(z0.class)).f444362f).i(hu1Var);
        ((x0) business(x0.class)).Y3(hu1Var);
    }

    public final void G3(hu1 hu1Var) {
        Object next;
        LinkedList linkedList = (LinkedList) ((kotlinx.coroutines.flow.g3) this.f443906h).getValue();
        boolean z16 = false;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((gu1) next).getInteger(0) == hu1Var.getInteger(0)) {
                        break;
                    }
                }
            }
            gu1 gu1Var = (gu1) next;
            if (gu1Var != null && (gu1Var.getInteger(3) == 0 || ah0.v.y(gu1Var.getInteger(3), hu1Var.getInteger(1)))) {
                z16 = true;
            }
        }
        if (!z16) {
            F3();
        } else {
            ((kotlinx.coroutines.flow.g3) ((z0) business(z0.class)).f444362f).i(hu1Var);
            ((x0) business(x0.class)).Y3(hu1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I3(wq4.ny2 r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            if (r7 == 0) goto L64
            r1 = 3
            com.tencent.mm.protobuf.f r1 = r7.getCustom(r1)
            wq4.sx2 r1 = (wq4.sx2) r1
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L25
            java.lang.String r1 = r1.getString(r4)
            if (r1 == 0) goto L25
            int r5 = r1.length()
            if (r5 <= 0) goto L1e
            r5 = r4
            goto L1f
        L1e:
            r5 = r2
        L1f:
            if (r5 == 0) goto L22
            goto L23
        L22:
            r1 = r3
        L23:
            if (r1 != 0) goto L38
        L25:
            com.tencent.mm.protobuf.f r1 = r7.getCustom(r4)
            wq4.zw2 r1 = (wq4.zw2) r1
            if (r1 == 0) goto L34
            r5 = 9
            java.lang.String r1 = r1.getString(r5)
            goto L35
        L34:
            r1 = r3
        L35:
            if (r1 != 0) goto L38
            r1 = r0
        L38:
            xd2.g r5 = xd2.g.f422657a
            com.tencent.mm.protobuf.f r7 = r7.getCustom(r4)
            wq4.zw2 r7 = (wq4.zw2) r7
            if (r7 == 0) goto L48
            java.lang.String r7 = r7.getString(r2)
            if (r7 != 0) goto L49
        L48:
            r7 = r0
        L49:
            xd2.e r7 = r5.d(r7)
            if (r7 == 0) goto L55
            java.lang.String r7 = r7.f422651a
            if (r7 != 0) goto L54
            goto L55
        L54:
            r0 = r7
        L55:
            int r7 = r0.length()
            if (r7 <= 0) goto L5c
            r2 = r4
        L5c:
            if (r2 == 0) goto L5f
            r3 = r0
        L5f:
            if (r3 != 0) goto L63
            r0 = r1
            goto L64
        L63:
            r0 = r3
        L64:
            java.lang.Class<zd2.z0> r7 = zd2.z0.class
            androidx.lifecycle.c1 r7 = r6.business(r7)
            zd2.z0 r7 = (zd2.z0) r7
            kotlinx.coroutines.flow.i2 r7 = r7.f444373t
            kotlinx.coroutines.flow.g3 r7 = (kotlinx.coroutines.flow.g3) r7
            r7.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.l1.I3(wq4.ny2):void");
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        n82.b bVar = this.f443905g;
        if (bVar != null) {
            kotlinx.coroutines.y0.c(bVar, null);
        }
    }
}
