package zk5;

/* loaded from: classes12.dex */
public abstract class p0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(zk5.r0 r4, di5.a r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof zk5.n0
            if (r0 == 0) goto L13
            r0 = r6
            zk5.n0 r0 = (zk5.n0) r0
            int r1 = r0.f445977g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f445977g = r1
            goto L18
        L13:
            zk5.n0 r0 = new zk5.n0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f445976f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f445977g
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.f445975e
            r5 = r4
            di5.a r5 = (di5.a) r5
            java.lang.Object r4 = r0.f445974d
            zk5.r0 r4 = (zk5.r0) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L30
            goto L73
        L30:
            r4 = move-exception
            goto L79
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            th5.l r6 = r0.getContext()
            int r2 = kotlinx.coroutines.q2.K0
            kotlinx.coroutines.p2 r2 = kotlinx.coroutines.p2.f293217d
            th5.i r6 = r6.get(r2)
            if (r6 != r4) goto L4d
            r6 = r3
            goto L4e
        L4d:
            r6 = 0
        L4e:
            if (r6 == 0) goto L7d
            r0.f445974d = r4     // Catch: java.lang.Throwable -> L30
            r0.f445975e = r5     // Catch: java.lang.Throwable -> L30
            r0.f445977g = r3     // Catch: java.lang.Throwable -> L30
            kotlinx.coroutines.r r6 = new kotlinx.coroutines.r     // Catch: java.lang.Throwable -> L30
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)     // Catch: java.lang.Throwable -> L30
            r6.<init>(r0, r3)     // Catch: java.lang.Throwable -> L30
            r6.j()     // Catch: java.lang.Throwable -> L30
            zk5.o0 r0 = new zk5.o0     // Catch: java.lang.Throwable -> L30
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L30
            zk5.x r4 = (zk5.x) r4     // Catch: java.lang.Throwable -> L30
            r4.d(r0)     // Catch: java.lang.Throwable -> L30
            java.lang.Object r4 = r6.i()     // Catch: java.lang.Throwable -> L30
            if (r4 != r1) goto L73
            return r1
        L73:
            r5.invoke()
            oh5.f0 r4 = oh5.f0.f319900a
            return r4
        L79:
            r5.invoke()
            throw r4
        L7d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: zk5.p0.a(zk5.r0, di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
