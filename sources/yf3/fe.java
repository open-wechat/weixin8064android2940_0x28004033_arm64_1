package yf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class fe {

    /* renamed from: a, reason: collision with root package name */
    public static final fe f435552a = new fe();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof yf3.vd
            if (r0 == 0) goto L13
            r0 = r14
            yf3.vd r0 = (yf3.vd) r0
            int r1 = r0.f436029f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f436029f = r1
            goto L18
        L13:
            yf3.vd r0 = new yf3.vd
            r0.<init>(r10, r14)
        L18:
            r6 = r0
            java.lang.Object r14 = r6.f436027d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f436029f
            r9 = 1
            if (r1 == 0) goto L30
            if (r1 != r9) goto L28
            kotlin.ResultKt.throwOnFailure(r14)
            goto L81
        L28:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L30:
            kotlin.ResultKt.throwOnFailure(r14)
            dm.l r2 = new dm.l
            r2.<init>()
            java.lang.String r14 = "task_NetSceneDownloadCardImg"
            r2.f214947d = r14
            r14 = 274(0x112, float:3.84E-43)
            r2.field_appType = r14
            r14 = 20304(0x4f50, float:2.8452E-41)
            r2.field_fileType = r14
            r14 = 3
            r2.f214951h = r14
            r2.field_fullpath = r11
            char[] r1 = com.tencent.mm.sdk.platformtools.z2.f182641a
            byte[] r11 = r11.getBytes()
            java.lang.String r11 = com.tencent.mm.sdk.platformtools.z2.b(r11)
            java.lang.String r1 = "getMD5String(...)"
            kotlin.jvm.internal.o.f(r11, r1)
            java.lang.String r11 = r10.e(r11)
            r2.field_mediaId = r11
            r2.field_aesKey = r12
            r2.f214975z = r13
            r2.Y = r14
            java.lang.Class<xv.x> r11 = xv.x.class
            bv4.m r11 = bv4.n0.c(r11)
            java.lang.String r12 = "getService(...)"
            kotlin.jvm.internal.o.f(r11, r12)
            r1 = r11
            xv.x r1 = (xv.x) r1
            r3 = 0
            r5 = 0
            r7 = 6
            r8 = 0
            r6.f436029f = r9
            java.lang.Object r14 = xv.x.V7(r1, r2, r3, r5, r6, r7, r8)
            if (r14 != r0) goto L81
            return r0
        L81:
            hu0.j1 r14 = (hu0.j1) r14
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "downloadPersistent called event action:"
            r11.<init>(r12)
            r12 = 0
            if (r14 == 0) goto L90
            hu0.i1 r13 = r14.f264993a
            goto L91
        L90:
            r13 = r12
        L91:
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            java.lang.String r13 = "MicroMsg.SayHiPictureUploader"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r11, r12)
            if (r14 == 0) goto La1
            hu0.i1 r12 = r14.f264993a
        La1:
            hu0.i1 r11 = hu0.i1.f264966e
            if (r12 != r11) goto La6
            goto La7
        La6:
            r9 = 0
        La7:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.fe.a(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r12, java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof yf3.wd
            if (r0 == 0) goto L13
            r0 = r15
            yf3.wd r0 = (yf3.wd) r0
            int r1 = r0.f436058f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f436058f = r1
            goto L18
        L13:
            yf3.wd r0 = new yf3.wd
            r0.<init>(r11, r15)
        L18:
            r6 = r0
            java.lang.Object r15 = r6.f436056d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f436058f
            r9 = 0
            r10 = 1
            if (r1 == 0) goto L31
            if (r1 != r10) goto L29
            kotlin.ResultKt.throwOnFailure(r15)
            goto L83
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            kotlin.ResultKt.throwOnFailure(r15)
            dm.n r2 = new dm.n
            r2.<init>()
            java.lang.String r15 = "task_RecordCdnTask"
            r2.f214947d = r15
            char[] r15 = com.tencent.mm.sdk.platformtools.z2.f182641a
            byte[] r15 = r12.getBytes()
            java.lang.String r15 = com.tencent.mm.sdk.platformtools.z2.b(r15)
            java.lang.String r1 = "getMD5String(...)"
            kotlin.jvm.internal.o.f(r15, r1)
            java.lang.String r15 = r11.e(r15)
            r2.field_mediaId = r15
            r2.f214948e = r9
            r15 = 2
            r2.field_priority = r15
            r2.field_needStorage = r9
            r2.field_fullpath = r12
            r2.field_force_aeskeycdn = r9
            r12 = 3
            r2.Y = r12
            r2.field_fileId = r14
            r2.field_aesKey = r13
            r2.field_fileType = r10
            java.lang.Class<xv.x> r12 = xv.x.class
            bv4.m r12 = bv4.n0.c(r12)
            java.lang.String r13 = "getService(...)"
            kotlin.jvm.internal.o.f(r12, r13)
            r1 = r12
            xv.x r1 = (xv.x) r1
            r3 = 0
            r5 = 0
            r7 = 6
            r8 = 0
            r6.f436058f = r10
            java.lang.Object r15 = xv.x.V7(r1, r2, r3, r5, r6, r7, r8)
            if (r15 != r0) goto L83
            return r0
        L83:
            hu0.j1 r15 = (hu0.j1) r15
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "downloadShortTerm called event action:"
            r12.<init>(r13)
            r13 = 0
            if (r15 == 0) goto L92
            hu0.i1 r14 = r15.f264993a
            goto L93
        L92:
            r14 = r13
        L93:
            r12.append(r14)
            java.lang.String r12 = r12.toString()
            java.lang.String r14 = "MicroMsg.SayHiPictureUploader"
            com.tencent.mm.sdk.platformtools.m2.j(r14, r12, r13)
            if (r15 == 0) goto La3
            hu0.i1 r13 = r15.f264993a
        La3:
            hu0.i1 r12 = hu0.i1.f264966e
            if (r13 != r12) goto La8
            r9 = r10
        La8:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r9)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.fe.b(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r21, wq4.q30 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.fe.c(java.lang.String, wq4.q30, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(wq4.q30 r7) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.fe.d(wq4.q30):java.lang.String");
    }

    public final String e(String str) {
        return "upload_" + str;
    }

    public final Object f(String str, boolean z16, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUploader", "startUpload() called with: imgPath = " + str + ", isUseC2C = " + z16, null);
        return z16 ? h(str, continuation) : g(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.fe.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.fe.h(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(wq4.q30 r8, java.lang.String r9, boolean r10, long r11, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.fe.i(wq4.q30, java.lang.String, boolean, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
