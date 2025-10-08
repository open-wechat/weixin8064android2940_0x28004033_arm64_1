package zd2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.is4;
import wq4.ny2;
import wq4.zw2;
import x52.nl;

/* loaded from: classes3.dex */
public final class z0 extends e {
    public final String A;

    /* renamed from: f */
    public final kotlinx.coroutines.flow.i2 f444362f;

    /* renamed from: g */
    public final kotlinx.coroutines.flow.i2 f444363g;

    /* renamed from: h */
    public final kotlinx.coroutines.flow.i2 f444364h;

    /* renamed from: i */
    public final kotlinx.coroutines.flow.i2 f444365i;

    /* renamed from: m */
    public final kotlinx.coroutines.flow.i2 f444366m;

    /* renamed from: n */
    public final kotlinx.coroutines.flow.i2 f444367n;

    /* renamed from: o */
    public final kotlinx.coroutines.flow.i2 f444368o;

    /* renamed from: p */
    public final kotlinx.coroutines.flow.i2 f444369p;

    /* renamed from: q */
    public final kotlinx.coroutines.flow.i2 f444370q;

    /* renamed from: r */
    public final kotlinx.coroutines.flow.i2 f444371r;

    /* renamed from: s */
    public final kotlinx.coroutines.flow.i2 f444372s;

    /* renamed from: t */
    public final kotlinx.coroutines.flow.i2 f444373t;

    /* renamed from: u */
    public is4 f444374u;

    /* renamed from: v */
    public byte[] f444375v;

    /* renamed from: w */
    public Integer f444376w;

    /* renamed from: x */
    public Long f444377x;

    /* renamed from: y */
    public String f444378y;

    /* renamed from: z */
    public ny2 f444379z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444362f = kotlinx.coroutines.flow.h3.a(null);
        this.f444363g = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
        this.f444364h = kotlinx.coroutines.flow.h3.a(null);
        this.f444365i = kotlinx.coroutines.flow.h3.a(null);
        this.f444366m = kotlinx.coroutines.flow.h3.a(null);
        this.f444367n = kotlinx.coroutines.flow.h3.a(null);
        this.f444368o = kotlinx.coroutines.flow.h3.a(null);
        this.f444369p = kotlinx.coroutines.flow.h3.a(null);
        this.f444370q = kotlinx.coroutines.flow.h3.a(null);
        this.f444371r = kotlinx.coroutines.flow.h3.a(null);
        this.f444372s = kotlinx.coroutines.flow.h3.a(new q6(liveContext));
        this.f444373t = kotlinx.coroutines.flow.h3.a(null);
        this.A = "|";
    }

    public final void A3() {
        LinkedList linkedList;
        try {
            String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.FINDER_LIVE_POST_POI_STRENGTHEN_SHOW_TIME_STRING_SYNC, "");
            if (((strV == null || strV.length() == 0) ^ true ? strV : null) != null) {
                kotlin.jvm.internal.o.d(strV);
                List listB0 = wk5.n0.b0(strV, new String[]{this.A}, false, 0, 6, null);
                ArrayList arrayList = new ArrayList(ph5.d0.q(listB0, 10));
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                linkedList = new LinkedList(arrayList);
            } else {
                linkedList = new LinkedList();
            }
            LinkedList linkedList2 = linkedList;
            linkedList2.add(Integer.valueOf(kc.e()));
            String strE0 = ph5.n0.e0(linkedList2, this.A, null, null, 0, null, null, 62, null);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.FINDER_LIVE_POST_POI_STRENGTHEN_SHOW_TIME_STRING_SYNC, strE0);
            com.tencent.mm.sdk.platformtools.m2.j("StrengthenPoi", "[addPoiShowRecord] recordArray = " + strE0, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("StrengthenPoi", "[addPoiShowRecord], e = " + e16.getMessage(), null);
        }
    }

    public final String B3() {
        return this.f444378y;
    }

    public final Long C3() {
        return this.f444377x;
    }

    public final Integer D3() {
        return this.f444376w;
    }

    public final int E3() {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_VOICE_SUB_MODE_INT_SYNC, -1);
        nl nlVar = nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) nl.f420513n6).getValue()).p()).booleanValue() && iR == 1) {
            return 2;
        }
        return iR;
    }

    public final kotlinx.coroutines.flow.i2 F3() {
        return this.f444372s;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean G3() {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.z0.G3():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean I3() {
        /*
            r7 = this;
            java.lang.Class<zd2.x0> r0 = zd2.x0.class
            tb2.e r1 = r7.f443727d
            androidx.lifecycle.c1 r0 = r1.a(r0)
            zd2.x0 r0 = (zd2.x0) r0
            kotlinx.coroutines.flow.i2 r0 = r0.D
            kotlinx.coroutines.flow.g3 r0 = (kotlinx.coroutines.flow.g3) r0
            java.lang.Object r0 = r0.getValue()
            wq4.o60 r0 = (wq4.o60) r0
            int r0 = r0.f406326d
            wq4.is4 r1 = r7.f444374u
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L58
            java.util.LinkedList r1 = r1.getList(r3)
            java.lang.String r4 = "getPopup_reminder_control_info(...)"
            kotlin.jvm.internal.o.f(r1, r4)
            java.util.Iterator r1 = r1.iterator()
        L29:
            boolean r4 = r1.hasNext()
            r5 = 0
            if (r4 == 0) goto L43
            java.lang.Object r4 = r1.next()
            r6 = r4
            wq4.ly4 r6 = (wq4.ly4) r6
            int r6 = r6.getInteger(r3)
            if (r6 != r0) goto L3f
            r6 = r2
            goto L40
        L3f:
            r6 = r3
        L40:
            if (r6 == 0) goto L29
            goto L44
        L43:
            r4 = r5
        L44:
            wq4.ly4 r4 = (wq4.ly4) r4
            if (r4 == 0) goto L51
            r0 = 2
            boolean r0 = r4.getBoolean(r0)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
        L51:
            if (r5 == 0) goto L58
            boolean r0 = r5.booleanValue()
            goto L59
        L58:
            r0 = r3
        L59:
            if (r0 == 0) goto L74
            kotlinx.coroutines.flow.i2 r0 = r7.f444370q
            kotlinx.coroutines.flow.g3 r0 = (kotlinx.coroutines.flow.g3) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L70
            int r0 = r0.length()
            if (r0 != 0) goto L6e
            goto L70
        L6e:
            r0 = r3
            goto L71
        L70:
            r0 = r2
        L71:
            if (r0 == 0) goto L74
            goto L75
        L74:
            r2 = r3
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.z0.I3():boolean");
    }

    public final void J3(ny2 ny2Var) {
        String string;
        zw2 zw2Var;
        this.f444379z = ny2Var;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_GAME_SUB_MODE_STRING_SYNC;
        if (ny2Var == null || (zw2Var = (zw2) ny2Var.getCustom(1)) == null || (string = zw2Var.getString(0)) == null) {
            string = "";
        }
        r2VarD.x(y2Var, string);
    }

    public final void K3(int i16) {
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_VIDEO_LIVE_ENABLE_AUDIENCE_NICKNAME_INT_SYNC, Integer.valueOf(i16));
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
    }
}
