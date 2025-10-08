package z4;

/* loaded from: classes12.dex */
public final class l0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f441616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f441617e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f441618f;

    public l0(m0 m0Var, kotlinx.coroutines.flow.k kVar, kotlin.jvm.internal.h0 h0Var) {
        this.f441616d = m0Var;
        this.f441617e = kVar;
        this.f441618f = h0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof z4.k0
            if (r0 == 0) goto L13
            r0 = r9
            z4.k0 r0 = (z4.k0) r0
            int r1 = r0.f441599e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441599e = r1
            goto L18
        L13:
            z4.k0 r0 = new z4.k0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f441598d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441599e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L75
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            java.lang.Object r8 = r0.f441602h
            kotlin.jvm.internal.h0 r8 = (kotlin.jvm.internal.h0) r8
            java.lang.Object r2 = r0.f441601g
            z4.l0 r2 = (z4.l0) r2
            kotlin.ResultKt.throwOnFailure(r9)
            r6 = r9
            r9 = r8
            r8 = r6
            goto L5f
        L41:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.internal.h0 r9 = r7.f441618f
            java.lang.Object r2 = r9.f292782d
            java.lang.Object r5 = z4.s0.f441747a
            if (r2 != r5) goto L4e
        L4c:
            r2 = r7
            goto L5f
        L4e:
            z4.m0 r5 = r7.f441616d
            di5.q r5 = r5.f441631g
            r0.f441601g = r7
            r0.f441602h = r9
            r0.f441599e = r4
            java.lang.Object r8 = r5.invoke(r2, r8, r0)
            if (r8 != r1) goto L4c
            return r1
        L5f:
            r9.f292782d = r8
            kotlinx.coroutines.flow.k r8 = r2.f441617e
            kotlin.jvm.internal.h0 r9 = r2.f441618f
            java.lang.Object r9 = r9.f292782d
            r2 = 0
            r0.f441601g = r2
            r0.f441602h = r2
            r0.f441599e = r3
            java.lang.Object r8 = r8.emit(r9, r0)
            if (r8 != r1) goto L75
            return r1
        L75:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.l0.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
