package z4;

/* loaded from: classes12.dex */
public final class c0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f441422d;

    public c0(kotlinx.coroutines.flow.k kVar, d0 d0Var) {
        this.f441422d = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof z4.b0
            if (r0 == 0) goto L13
            r0 = r7
            z4.b0 r0 = (z4.b0) r0
            int r1 = r0.f441409e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441409e = r1
            goto L18
        L13:
            z4.b0 r0 = new z4.b0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f441408d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441409e
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L45
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            oh5.l r6 = (oh5.l) r6
            java.lang.Object r6 = r6.f319908e
            if (r6 == 0) goto L45
            r0.f441409e = r4
            kotlinx.coroutines.flow.k r7 = r5.f441422d
            java.lang.Object r6 = r7.emit(r6, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.c0.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
