package z4;

/* loaded from: classes12.dex */
public final class r4 {

    /* renamed from: a */
    public final kotlinx.coroutines.sync.d f441742a;

    /* renamed from: b */
    public kotlinx.coroutines.q2 f441743b;

    /* renamed from: c */
    public int f441744c;

    /* renamed from: d */
    public final u4 f441745d;

    /* renamed from: e */
    public final boolean f441746e;

    public r4(u4 singleRunner, boolean z16) {
        kotlin.jvm.internal.o.g(singleRunner, "singleRunner");
        this.f441745d = singleRunner;
        this.f441746e = z16;
        this.f441742a = kotlinx.coroutines.sync.l.a(false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0013  */
    /* JADX WARN: Type inference failed for: r6v6, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlinx.coroutines.q2 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof z4.p4
            if (r0 == 0) goto L13
            r0 = r7
            z4.p4 r0 = (z4.p4) r0
            int r1 = r0.f441694e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441694e = r1
            goto L18
        L13:
            z4.p4 r0 = new z4.p4
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f441693d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441694e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.f441698i
            kotlinx.coroutines.sync.d r6 = (kotlinx.coroutines.sync.d) r6
            java.lang.Object r1 = r0.f441697h
            kotlinx.coroutines.q2 r1 = (kotlinx.coroutines.q2) r1
            java.lang.Object r0 = r0.f441696g
            z4.r4 r0 = (z4.r4) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r1
            goto L55
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.sync.d r7 = r5.f441742a
            r0.f441696g = r5
            r0.f441697h = r6
            r0.f441698i = r7
            r0.f441694e = r3
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            java.lang.Object r0 = r7.b(r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
        L55:
            kotlinx.coroutines.q2 r1 = r0.f441743b     // Catch: java.lang.Throwable -> L63
            if (r6 != r1) goto L5b
            r0.f441743b = r4     // Catch: java.lang.Throwable -> L63
        L5b:
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r4)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        L63:
            r6 = move-exception
            kotlinx.coroutines.sync.k r7 = (kotlinx.coroutines.sync.k) r7
            r7.d(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.r4.a(kotlinx.coroutines.q2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, kotlinx.coroutines.q2] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r10, kotlinx.coroutines.q2 r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof z4.q4
            if (r0 == 0) goto L13
            r0 = r12
            z4.q4 r0 = (z4.q4) r0
            int r1 = r0.f441725e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441725e = r1
            goto L18
        L13:
            z4.q4 r0 = new z4.q4
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f441724d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441725e
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L45
            if (r2 != r3) goto L3d
            int r10 = r0.f441730m
            java.lang.Object r11 = r0.f441729i
            kotlinx.coroutines.sync.d r11 = (kotlinx.coroutines.sync.d) r11
            java.lang.Object r1 = r0.f441728h
            kotlinx.coroutines.q2 r1 = (kotlinx.coroutines.q2) r1
            java.lang.Object r0 = r0.f441727g
            z4.r4 r0 = (z4.r4) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L3a
            goto Lac
        L3a:
            r10 = move-exception
            goto Lbc
        L3d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L45:
            int r10 = r0.f441730m
            java.lang.Object r11 = r0.f441729i
            kotlinx.coroutines.sync.d r11 = (kotlinx.coroutines.sync.d) r11
            java.lang.Object r2 = r0.f441728h
            kotlinx.coroutines.q2 r2 = (kotlinx.coroutines.q2) r2
            java.lang.Object r6 = r0.f441727g
            z4.r4 r6 = (z4.r4) r6
            kotlin.ResultKt.throwOnFailure(r12)
            goto L72
        L57:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.sync.d r12 = r9.f441742a
            r0.f441727g = r9
            r0.f441728h = r11
            r0.f441729i = r12
            r0.f441730m = r10
            r0.f441725e = r5
            kotlinx.coroutines.sync.k r12 = (kotlinx.coroutines.sync.k) r12
            java.lang.Object r2 = r12.b(r4, r0)
            if (r2 != r1) goto L6f
            return r1
        L6f:
            r6 = r9
            r2 = r11
            r11 = r12
        L72:
            kotlinx.coroutines.q2 r12 = r6.f441743b     // Catch: java.lang.Throwable -> L3a
            if (r12 == 0) goto L89
            boolean r7 = r12.a()     // Catch: java.lang.Throwable -> L3a
            if (r7 == 0) goto L89
            int r7 = r6.f441744c     // Catch: java.lang.Throwable -> L3a
            if (r7 < r10) goto L89
            if (r7 != r10) goto L87
            boolean r7 = r6.f441746e     // Catch: java.lang.Throwable -> L3a
            if (r7 == 0) goto L87
            goto L89
        L87:
            r5 = 0
            goto Lb2
        L89:
            if (r12 == 0) goto L95
            z4.o4 r7 = new z4.o4     // Catch: java.lang.Throwable -> L3a
            z4.u4 r8 = r6.f441745d     // Catch: java.lang.Throwable -> L3a
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L3a
            r12.b(r7)     // Catch: java.lang.Throwable -> L3a
        L95:
            if (r12 == 0) goto Lae
            r0.f441727g = r6     // Catch: java.lang.Throwable -> L3a
            r0.f441728h = r2     // Catch: java.lang.Throwable -> L3a
            r0.f441729i = r11     // Catch: java.lang.Throwable -> L3a
            r0.f441730m = r10     // Catch: java.lang.Throwable -> L3a
            r0.f441725e = r3     // Catch: java.lang.Throwable -> L3a
            kotlinx.coroutines.b3 r12 = (kotlinx.coroutines.b3) r12     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r12 = r12.S(r0)     // Catch: java.lang.Throwable -> L3a
            if (r12 != r1) goto Laa
            return r1
        Laa:
            r1 = r2
            r0 = r6
        Lac:
            r6 = r0
            r2 = r1
        Lae:
            r6.f441743b = r2     // Catch: java.lang.Throwable -> L3a
            r6.f441744c = r10     // Catch: java.lang.Throwable -> L3a
        Lb2:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L3a
            kotlinx.coroutines.sync.k r11 = (kotlinx.coroutines.sync.k) r11
            r11.d(r4)
            return r10
        Lbc:
            kotlinx.coroutines.sync.k r11 = (kotlinx.coroutines.sync.k) r11
            r11.d(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.r4.b(int, kotlinx.coroutines.q2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
