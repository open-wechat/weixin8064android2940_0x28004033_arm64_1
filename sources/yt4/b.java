package yt4;

/* loaded from: classes8.dex */
public final class b implements ie0.c {

    /* renamed from: a, reason: collision with root package name */
    public static final b f439571a = new b();

    /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
    @Override // ie0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Object r8, java.lang.Object[] r9) {
        /*
            r2 = this;
            java.lang.String r3 = "null cannot be cast to non-null type android.content.Intent"
            r4 = 1
            r5 = 0
            r6 = 0
            if (r9 == 0) goto L28
            int r7 = r9.length
            if (r7 != 0) goto Lc
            r7 = r4
            goto Ld
        Lc:
            r7 = r5
        Ld:
            r7 = r7 ^ r4
            if (r7 == 0) goto L18
            r7 = r9[r5]
            boolean r7 = r7 instanceof android.content.Intent
            if (r7 == 0) goto L18
            r7 = r4
            goto L19
        L18:
            r7 = r5
        L19:
            if (r7 == 0) goto L1d
            r7 = r9
            goto L1e
        L1d:
            r7 = r6
        L1e:
            if (r7 == 0) goto L28
            r7 = r7[r5]
            kotlin.jvm.internal.o.e(r7, r3)
            android.content.Intent r7 = (android.content.Intent) r7
            goto L29
        L28:
            r7 = r6
        L29:
            if (r7 == 0) goto L31
            java.lang.String r0 = r7.getAction()
            if (r0 != 0) goto L33
        L31:
            java.lang.String r0 = ""
        L33:
            java.lang.String r1 = "android.media.action.IMAGE_CAPTURE"
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            if (r0 == 0) goto L3c
            goto L3d
        L3c:
            r7 = r6
        L3d:
            if (r7 == 0) goto L54
            yt4.f r7 = yt4.f.f439588a
            java.lang.String r7 = "CameraHooker"
            java.lang.String r0 = "[CameraHooker] going to sys camera"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r6)
            fu4.t r7 = fu4.t.f233727a
            java.lang.String r0 = "openSysCamera"
            r1 = 2
            boolean r7 = fu4.t.b(r7, r0, r6, r1, r6)
            if (r7 == 0) goto L54
            return r6
        L54:
            r5 = r9[r5]
            kotlin.jvm.internal.o.e(r5, r3)
            android.content.Intent r5 = (android.content.Intent) r5
            r3 = r9[r4]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.o.e(r3, r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.o.e(r8, r4)
            android.app.Activity r8 = (android.app.Activity) r8
            r8.startActivityForResult(r5, r3, r6)
            oh5.f0 r3 = oh5.f0.f319900a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yt4.b.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Object, java.lang.Object[]):java.lang.Object");
    }
}
