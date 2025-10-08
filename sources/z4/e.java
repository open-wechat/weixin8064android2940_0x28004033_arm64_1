package z4;

/* loaded from: classes12.dex */
public final class e implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f441460d;

    public e(f fVar) {
        this.f441460d = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof z4.d
            if (r0 == 0) goto L13
            r0 = r8
            z4.d r0 = (z4.d) r0
            int r1 = r0.f441448e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441448e = r1
            goto L18
        L13:
            z4.d r0 = new z4.d
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f441447d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441448e
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L33
            if (r2 != r5) goto L2b
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            java.lang.Object r7 = r0.f441451h
            ph5.u0 r7 = (ph5.u0) r7
            java.lang.Object r2 = r0.f441450g
            z4.e r2 = (z4.e) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            ph5.u0 r7 = (ph5.u0) r7
            z4.f r8 = r6.f441460d
            z4.w4 r2 = r8.f441478g
            zk5.w r2 = r2.f441804a
            zk5.x0.a(r2, r3, r4, r3)
            r0.f441450g = r6
            r0.f441451h = r7
            r0.f441448e = r4
            kotlinx.coroutines.q2 r8 = r8.f441479h
            kotlinx.coroutines.b3 r8 = (kotlinx.coroutines.b3) r8
            java.lang.Object r8 = r8.S(r0)
            if (r8 != r1) goto L5e
            return r1
        L5e:
            r2 = r6
        L5f:
            int r8 = r7.f327446a
            z4.f r2 = r2.f441460d
            kotlin.jvm.internal.f0 r4 = r2.f441480i
            int r4 = r4.f292775d
            if (r8 <= r4) goto L7c
            r0.f441450g = r3
            r0.f441451h = r3
            r0.f441448e = r5
            z4.m4 r8 = r2.f441477f
            z4.n4 r8 = (z4.n4) r8
            java.lang.Object r7 = r7.f327447b
            java.lang.Object r7 = r8.p(r7, r0)
            if (r7 != r1) goto L7c
            return r1
        L7c:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.e.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
