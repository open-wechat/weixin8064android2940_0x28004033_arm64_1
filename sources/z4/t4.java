package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f441773d;

    /* renamed from: e */
    public int f441774e;

    /* renamed from: f */
    public final /* synthetic */ u4 f441775f;

    /* renamed from: g */
    public final /* synthetic */ int f441776g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f441777h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(u4 u4Var, int i16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f441775f = u4Var;
        this.f441776g = i16;
        this.f441777h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        t4 t4Var = new t4(this.f441775f, this.f441776g, this.f441777h, completion);
        t4Var.f441773d = obj;
        return t4Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t4) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0087 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.q2] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v9, types: [kotlinx.coroutines.q2] */
    /* JADX WARN: Type inference failed for: r3v1, types: [z4.r4] */
    /* JADX WARN: Type inference failed for: r9v14, types: [z4.r4] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f441774e
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            z4.u4 r6 = r8.f441775f
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L34
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            java.lang.Object r0 = r8.f441773d
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L96
        L25:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L97
        L2a:
            java.lang.Object r1 = r8.f441773d
            kotlinx.coroutines.q2 r1 = (kotlinx.coroutines.q2) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L32
            goto L7a
        L32:
            r9 = move-exception
            goto L88
        L34:
            java.lang.Object r1 = r8.f441773d
            kotlinx.coroutines.q2 r1 = (kotlinx.coroutines.q2) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L65
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f441773d
            kotlinx.coroutines.x0 r9 = (kotlinx.coroutines.x0) r9
            th5.l r9 = r9.getF7257e()
            int r1 = kotlinx.coroutines.q2.K0
            kotlinx.coroutines.p2 r1 = kotlinx.coroutines.p2.f293217d
            th5.i r9 = r9.get(r1)
            if (r9 == 0) goto L9a
            kotlinx.coroutines.q2 r9 = (kotlinx.coroutines.q2) r9
            z4.r4 r1 = r6.f441789a
            r8.f441773d = r9
            r8.f441774e = r5
            int r5 = r8.f441776g
            java.lang.Object r1 = r1.b(r5, r9, r8)
            if (r1 != r0) goto L62
            return r0
        L62:
            r7 = r1
            r1 = r9
            r9 = r7
        L65:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L97
            di5.l r9 = r8.f441777h     // Catch: java.lang.Throwable -> L32
            r8.f441773d = r1     // Catch: java.lang.Throwable -> L32
            r8.f441774e = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
            if (r9 != r0) goto L7a
            return r0
        L7a:
            z4.r4 r9 = r6.f441789a
            r2 = 0
            r8.f441773d = r2
            r8.f441774e = r3
            java.lang.Object r9 = r9.a(r1, r8)
            if (r9 != r0) goto L97
            return r0
        L88:
            z4.r4 r3 = r6.f441789a
            r8.f441773d = r9
            r8.f441774e = r2
            java.lang.Object r1 = r3.a(r1, r8)
            if (r1 != r0) goto L95
            return r0
        L95:
            r0 = r9
        L96:
            throw r0
        L97:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        L9a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Internal error. coroutineScope should've created a job."
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.t4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
