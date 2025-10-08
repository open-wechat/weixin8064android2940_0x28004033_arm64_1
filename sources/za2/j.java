package za2;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f443074d;

    /* renamed from: e */
    public final /* synthetic */ String f443075e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, String str) {
        super(0);
        this.f443074d = lVar;
        this.f443075e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0080  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r12 = this;
            za2.l r0 = r12.f443074d
            android.widget.ImageView r1 = r0.getAnchorAudioCoverView()
            r2 = 0
            if (r1 != 0) goto La
            goto Ld
        La:
            r1.setVisibility(r2)
        Ld:
            java.lang.String r1 = r12.f443075e
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            r4 = 0
            java.lang.String r5 = ""
            if (r3 != 0) goto L80
            if (r1 != 0) goto L1c
            r3 = r5
            goto L1d
        L1c:
            r3 = r1
        L1d:
            boolean r3 = com.tencent.mm.vfs.w6.k(r3)
            if (r3 == 0) goto L80
            if (r1 != 0) goto L26
            goto L27
        L26:
            r5 = r1
        L27:
            com.tencent.mm.vfs.z7 r3 = com.tencent.mm.vfs.z7.a(r5)
            java.lang.String r5 = r3.f199965f
            if (r5 == 0) goto L48
            java.lang.String r9 = com.tencent.mm.vfs.e8.k(r5, r2, r2)
            boolean r2 = r5.equals(r9)
            if (r2 != 0) goto L48
            com.tencent.mm.vfs.z7 r2 = new com.tencent.mm.vfs.z7
            java.lang.String r7 = r3.f199963d
            java.lang.String r8 = r3.f199964e
            java.lang.String r10 = r3.f199966g
            java.lang.String r11 = r3.f199967h
            r6 = r2
            r6.<init>(r7, r8, r9, r10, r11)
            r3 = r2
        L48:
            com.tencent.mm.vfs.b3 r2 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r2 = r2.o(r3, r4)
            java.io.InputStream r2 = com.tencent.mm.vfs.w6.E(r3, r2)
            java.lang.String r3 = "openRead(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            android.graphics.Bitmap r2 = com.tencent.mm.sdk.platformtools.x.K(r2)
            android.widget.ImageView r3 = r0.getAnchorAudioCoverView()
            if (r3 == 0) goto L71
            android.graphics.drawable.BitmapDrawable r5 = new android.graphics.drawable.BitmapDrawable
            android.content.Context r6 = r0.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r5.<init>(r6, r2)
            r3.setImageDrawable(r5)
        L71:
            wa2.m0 r3 = r0.getPluginAbility()
            wa2.k0 r3 = r3.Y()
            kotlin.jvm.internal.o.d(r2)
            r3.A(r2)
            goto Lbe
        L80:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 != 0) goto Lbe
            d05.u r2 = d05.u.f207372a
            java.lang.Class<pp2.f5> r3 = pp2.f5.class
            d05.v r2 = r2.e(r3)
            java.lang.Class<oe2.r4> r3 = oe2.r4.class
            d05.c r2 = r2.c(r3)
            oe2.r4 r2 = (oe2.r4) r2
            oe2.p3 r2 = (oe2.p3) r2
            oh5.g r2 = r2.H
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            ij0.e r2 = (ij0.e) r2
            oe2.m1 r3 = new oe2.m1
            r3.<init>(r2)
            oe2.s0 r2 = new oe2.s0
            if (r1 != 0) goto Lac
            goto Lad
        Lac:
            r5 = r1
        Lad:
            r2.<init>(r5)
            gj0.c r2 = r3.a(r2)
            za2.i r3 = new za2.i
            r3.<init>(r0)
            r2.f247285d = r3
            r2.f()
        Lbe:
            java.lang.String r2 = r0.getTAG()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "liveCoverUrl:"
            r3.<init>(r5)
            r3.append(r1)
            java.lang.String r1 = ", business(LiveCommonSlice::class.java).audioModeHolderBm:"
            r3.append(r1)
            wa2.m0 r0 = r0.getPluginAbility()
            wa2.k0 r0 = r0.Y()
            android.graphics.Bitmap r0 = r0.f()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r4)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: za2.j.invoke():java.lang.Object");
    }
}
