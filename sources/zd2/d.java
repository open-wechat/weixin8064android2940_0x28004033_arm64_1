package zd2;

/* loaded from: classes3.dex */
public final class d extends e {

    /* renamed from: f */
    public boolean f443676f;

    /* renamed from: g */
    public String f443677g;

    /* renamed from: h */
    public String f443678h;

    /* renamed from: i */
    public int f443679i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443677g = "";
        this.f443678h = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean A3() {
        /*
            r4 = this;
            th0.q r0 = th0.q.Q1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            if (r0 != 0) goto L17
            di0.b r0 = di0.b.T1
            if (r0 == 0) goto L11
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 == 0) goto L15
            goto L17
        L15:
            r0 = r1
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 == 0) goto L1b
            return r2
        L1b:
            boolean r0 = r4.f443676f
            if (r0 == 0) goto L3d
            java.lang.Class<r53.i3> r0 = r53.i3.class
            wg0.a r0 = rg0.j1.s(r0)
            r53.i3 r0 = (r53.i3) r0
            com.tencent.mm.plugin.messenger.foundation.u1 r0 = (com.tencent.mm.plugin.messenger.foundation.u1) r0
            com.tencent.mm.storage.o3 r0 = r0.fa()
            java.lang.String r3 = r4.f443677g
            com.tencent.mm.storage.d3 r0 = r0.n(r3, r2)
            if (r0 == 0) goto L55
            boolean r0 = r0.u2()
            if (r0 != r2) goto L55
            r1 = r2
            goto L55
        L3d:
            java.lang.Class<dz0.pa> r0 = dz0.pa.class
            bv4.m r0 = bv4.n0.c(r0)
            dz0.pa r0 = (dz0.pa) r0
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r4.business(r1)
            zd2.v0 r1 = (zd2.v0) r1
            java.lang.String r1 = r1.f444185n
            dz0.d2 r0 = (dz0.d2) r0
            boolean r1 = r0.lb(r1)
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.d.A3():boolean");
    }

    public final void B3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("BizModeSlice", "updateBizMode " + z16, null);
        this.f443676f = z16;
    }

    public final void C3(String str, String str2, int i16) {
        if (!(str == null || str.length() == 0)) {
            if (str == null) {
                str = "";
            }
            this.f443677g = str;
        }
        if (!(str2 == null || str2.length() == 0)) {
            if (str2 == null) {
                str2 = "";
            }
            this.f443678h = str2;
        }
        if (i16 != 0) {
            this.f443679i = i16;
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        com.tencent.mm.sdk.platformtools.m2.j("BizModeSlice", "#onCleared", null);
        this.f443676f = false;
        this.f443677g = "";
        this.f443678h = "";
        this.f443679i = 0;
    }
}
