package ys0;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f439102a = new d();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof ys0.a
            if (r0 == 0) goto L13
            r0 = r11
            ys0.a r0 = (ys0.a) r0
            int r1 = r0.f439095f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f439095f = r1
            goto L18
        L13:
            ys0.a r0 = new ys0.a
            r0.<init>(r9, r11)
        L18:
            r5 = r0
            java.lang.Object r11 = r5.f439093d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f439095f
            r2 = 1
            r8 = 0
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L9d
            goto L96
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L9d
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i     // Catch: java.lang.Throwable -> L9d
            r1.<init>()     // Catch: java.lang.Throwable -> L9d
            com.tencent.mm.modelbase.l r11 = new com.tencent.mm.modelbase.l     // Catch: java.lang.Throwable -> L9d
            r11.<init>()     // Catch: java.lang.Throwable -> L9d
            wq4.of3 r3 = new wq4.of3     // Catch: java.lang.Throwable -> L9d
            r3.<init>()     // Catch: java.lang.Throwable -> L9d
            r4 = 1038042(0xfd6da, float:1.454607E-39)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L9d
            r6 = 2
            r3.set(r6, r4)     // Catch: java.lang.Throwable -> L9d
            int r4 = qa5.i.f334114a     // Catch: java.lang.Throwable -> L9d
            if (r4 != 0) goto L59
            r4 = 2014100(0x1ebb94, float:2.822355E-39)
            qa5.i.f334114a = r4     // Catch: java.lang.Throwable -> L9d
        L59:
            int r4 = qa5.i.f334114a     // Catch: java.lang.Throwable -> L9d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L9d
            r6 = 3
            r3.set(r6, r4)     // Catch: java.lang.Throwable -> L9d
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L9d
            r4 = 5
            r3.set(r4, r10)     // Catch: java.lang.Throwable -> L9d
            r11.f66574a = r3     // Catch: java.lang.Throwable -> L9d
            wq4.pf3 r10 = new wq4.pf3     // Catch: java.lang.Throwable -> L9d
            r10.<init>()     // Catch: java.lang.Throwable -> L9d
            r11.f66575b = r10     // Catch: java.lang.Throwable -> L9d
            r10 = 6995(0x1b53, float:9.802E-42)
            r11.f66577d = r10     // Catch: java.lang.Throwable -> L9d
            java.lang.String r10 = "/cgi-bin/micromsg-bin/findertemplategetsquare"
            r11.f66576c = r10     // Catch: java.lang.Throwable -> L9d
            r11.f66578e = r8     // Catch: java.lang.Throwable -> L9d
            r11.f66579f = r8     // Catch: java.lang.Throwable -> L9d
            com.tencent.mm.modelbase.o r10 = r11.a()     // Catch: java.lang.Throwable -> L9d
            r1.k(r10)     // Catch: java.lang.Throwable -> L9d
            r10 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f439095f = r2     // Catch: java.lang.Throwable -> L9d
            r2 = r10
            java.lang.Object r11 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L9d
            if (r11 != r0) goto L96
            return r0
        L96:
            wq4.pf3 r11 = (wq4.pf3) r11     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r11)     // Catch: java.lang.Throwable -> L9d
            goto La8
        L9d:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        La8:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r11 != 0) goto Laf
            goto Lb9
        Laf:
            java.lang.String r10 = "getTemplateList cgi error"
            java.lang.Object[] r0 = new java.lang.Object[r8]
            java.lang.String r1 = "MicroMsg.Maas.TemplateCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r11, r10, r0)
            r10 = 0
        Lb9:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ys0.d.a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof ys0.b
            if (r0 == 0) goto L13
            r0 = r10
            ys0.b r0 = (ys0.b) r0
            int r1 = r0.f439098f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f439098f = r1
            goto L18
        L13:
            ys0.b r0 = new ys0.b
            r0.<init>(r9, r10)
        L18:
            r5 = r0
            java.lang.Object r10 = r5.f439096d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f439098f
            r8 = 0
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L80
            goto L79
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result$Companion r10 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L80
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i     // Catch: java.lang.Throwable -> L80
            r1.<init>()     // Catch: java.lang.Throwable -> L80
            com.tencent.mm.modelbase.l r10 = new com.tencent.mm.modelbase.l     // Catch: java.lang.Throwable -> L80
            r10.<init>()     // Catch: java.lang.Throwable -> L80
            wq4.mf3 r3 = new wq4.mf3     // Catch: java.lang.Throwable -> L80
            r3.<init>()     // Catch: java.lang.Throwable -> L80
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L80
            r6 = 2
            r3.set(r6, r4)     // Catch: java.lang.Throwable -> L80
            r10.f66574a = r3     // Catch: java.lang.Throwable -> L80
            wq4.nf3 r3 = new wq4.nf3     // Catch: java.lang.Throwable -> L80
            r3.<init>()     // Catch: java.lang.Throwable -> L80
            r10.f66575b = r3     // Catch: java.lang.Throwable -> L80
            r3 = 11538(0x2d12, float:1.6168E-41)
            r10.f66577d = r3     // Catch: java.lang.Throwable -> L80
            java.lang.String r3 = "/cgi-bin/micromsg-bin/findertemplategetresource"
            r10.f66576c = r3     // Catch: java.lang.Throwable -> L80
            r10.f66578e = r8     // Catch: java.lang.Throwable -> L80
            r10.f66579f = r8     // Catch: java.lang.Throwable -> L80
            com.tencent.mm.modelbase.o r10 = r10.a()     // Catch: java.lang.Throwable -> L80
            r1.k(r10)     // Catch: java.lang.Throwable -> L80
            r3 = 0
            r10 = 0
            r6 = 3
            r7 = 0
            r5.f439098f = r2     // Catch: java.lang.Throwable -> L80
            r2 = r3
            r4 = r10
            java.lang.Object r10 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L80
            if (r10 != r0) goto L79
            return r0
        L79:
            wq4.nf3 r10 = (wq4.nf3) r10     // Catch: java.lang.Throwable -> L80
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> L80
            goto L8b
        L80:
            r10 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L8b:
            java.lang.Throwable r0 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r0 != 0) goto L92
            goto L9c
        L92:
            java.lang.String r10 = "getTemplateResource cgi error"
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.String r2 = "MicroMsg.Maas.TemplateCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r10, r1)
            r10 = 0
        L9c:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ys0.d.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r10, int r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof ys0.c
            if (r0 == 0) goto L13
            r0 = r13
            ys0.c r0 = (ys0.c) r0
            int r1 = r0.f439101f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f439101f = r1
            goto L18
        L13:
            ys0.c r0 = new ys0.c
            r0.<init>(r9, r13)
        L18:
            r5 = r0
            java.lang.Object r13 = r5.f439099d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f439101f
            r2 = 1
            r8 = 0
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L9b
            goto L94
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.Result$Companion r13 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L9b
            com.tencent.mm.modelbase.i r1 = new com.tencent.mm.modelbase.i     // Catch: java.lang.Throwable -> L9b
            r1.<init>()     // Catch: java.lang.Throwable -> L9b
            com.tencent.mm.modelbase.l r13 = new com.tencent.mm.modelbase.l     // Catch: java.lang.Throwable -> L9b
            r13.<init>()     // Catch: java.lang.Throwable -> L9b
            wq4.qe3 r3 = new wq4.qe3     // Catch: java.lang.Throwable -> L9b
            r3.<init>()     // Catch: java.lang.Throwable -> L9b
            r4 = 2
            r3.set(r4, r10)     // Catch: java.lang.Throwable -> L9b
            r10 = 1038042(0xfd6da, float:1.454607E-39)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L9b
            r4 = 4
            r3.set(r4, r10)     // Catch: java.lang.Throwable -> L9b
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> L9b
            r11 = 5
            r3.set(r11, r10)     // Catch: java.lang.Throwable -> L9b
            if (r12 == 0) goto L60
            r10 = r2
            goto L61
        L60:
            r10 = r8
        L61:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L9b
            r11 = 7
            r3.set(r11, r10)     // Catch: java.lang.Throwable -> L9b
            r13.f66574a = r3     // Catch: java.lang.Throwable -> L9b
            wq4.re3 r10 = new wq4.re3     // Catch: java.lang.Throwable -> L9b
            r10.<init>()     // Catch: java.lang.Throwable -> L9b
            r13.f66575b = r10     // Catch: java.lang.Throwable -> L9b
            r10 = 6963(0x1b33, float:9.757E-42)
            r13.f66577d = r10     // Catch: java.lang.Throwable -> L9b
            java.lang.String r10 = "/cgi-bin/micromsg-bin/findertemplategetspecific"
            r13.f66576c = r10     // Catch: java.lang.Throwable -> L9b
            r13.f66578e = r8     // Catch: java.lang.Throwable -> L9b
            r13.f66579f = r8     // Catch: java.lang.Throwable -> L9b
            com.tencent.mm.modelbase.o r10 = r13.a()     // Catch: java.lang.Throwable -> L9b
            r1.k(r10)     // Catch: java.lang.Throwable -> L9b
            r10 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f439101f = r2     // Catch: java.lang.Throwable -> L9b
            r2 = r10
            java.lang.Object r13 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L9b
            if (r13 != r0) goto L94
            return r0
        L94:
            wq4.re3 r13 = (wq4.re3) r13     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r13)     // Catch: java.lang.Throwable -> L9b
            goto La6
        L9b:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        La6:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r11 != 0) goto Lad
            goto Lb7
        Lad:
            java.lang.String r10 = "getTemplateSpecific cgi error"
            java.lang.Object[] r12 = new java.lang.Object[r8]
            java.lang.String r13 = "MicroMsg.Maas.TemplateCgiHelper"
            com.tencent.mm.sdk.platformtools.m2.n(r13, r11, r10, r12)
            r10 = 0
        Lb7:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ys0.d.c(java.lang.String, int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
