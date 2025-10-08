package z4;

/* loaded from: classes12.dex */
public final class q implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f441699d;

    public q(kotlinx.coroutines.flow.k kVar, r rVar) {
        this.f441699d = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof z4.p
            if (r0 == 0) goto L13
            r0 = r6
            z4.p r0 = (z4.p) r0
            int r1 = r0.f441679e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441679e = r1
            goto L18
        L13:
            z4.p r0 = new z4.p
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f441678d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441679e
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            z4.d1 r5 = (z4.d1) r5
            r5.getClass()
            z4.j3 r6 = new z4.j3
            z4.l r2 = r5.f441453a
            kotlinx.coroutines.flow.j r2 = r2.f441615d
            z4.j3 r5 = r5.f441454b
            z4.y4 r5 = r5.f441592b
            r6.<init>(r2, r5)
            r0.f441679e = r3
            kotlinx.coroutines.flow.k r5 = r4.f441699d
            java.lang.Object r5 = r5.emit(r6, r0)
            if (r5 != r1) goto L4f
            return r1
        L4f:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.q.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
