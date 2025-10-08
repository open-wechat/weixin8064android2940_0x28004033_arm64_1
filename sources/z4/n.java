package z4;

/* loaded from: classes12.dex */
public final class n implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f441649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f441650e;

    public n(kotlinx.coroutines.flow.k kVar, o oVar) {
        this.f441649d = kVar;
        this.f441650e = oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof z4.m
            if (r0 == 0) goto L13
            r0 = r12
            z4.m r0 = (z4.m) r0
            int r1 = r0.f441626e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441626e = r1
            goto L18
        L13:
            z4.m r0 = new z4.m
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f441625d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441626e
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4d
        L27:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L2f:
            kotlin.ResultKt.throwOnFailure(r12)
            r6 = r11
            z4.j3 r6 = (z4.j3) r6
            z4.d1 r11 = new z4.d1
            z4.o r12 = r10.f441650e
            kotlinx.coroutines.x0 r5 = r12.f441664e
            r7 = 0
            r8 = 4
            r9 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f441626e = r3
            kotlinx.coroutines.flow.k r12 = r10.f441649d
            java.lang.Object r11 = r12.emit(r11, r0)
            if (r11 != r1) goto L4d
            return r1
        L4d:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.n.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
