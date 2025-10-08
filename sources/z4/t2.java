package z4;

/* loaded from: classes12.dex */
public final class t2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f441769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f441770e;

    public t2(kotlinx.coroutines.flow.k kVar, u2 u2Var) {
        this.f441769d = kVar;
        this.f441770e = u2Var;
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
            boolean r0 = r8 instanceof z4.s2
            if (r0 == 0) goto L13
            r0 = r8
            z4.s2 r0 = (z4.s2) r0
            int r1 = r0.f441753e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441753e = r1
            goto L18
        L13:
            z4.s2 r0 = new z4.s2
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f441752d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441753e
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            z4.b5 r8 = (z4.b5) r8
            int r2 = r8.f441417a
            int r2 = r2 * (-1)
            z4.u2 r5 = r6.f441770e
            z4.v2 r5 = r5.f441787e
            z4.y2 r5 = r5.f441792e
            z4.h3 r5 = r5.f441841j
            int r5 = r5.f441559f
            if (r2 > r5) goto L50
            int r8 = r8.f441418b
            int r8 = r8 * (-1)
            if (r8 <= r5) goto L4e
            goto L50
        L4e:
            r8 = 0
            goto L51
        L50:
            r8 = r4
        L51:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L66
            r0.f441753e = r4
            kotlinx.coroutines.flow.k r8 = r6.f441769d
            java.lang.Object r7 = r8.emit(r7, r0)
            if (r7 != r1) goto L66
            return r1
        L66:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.t2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
