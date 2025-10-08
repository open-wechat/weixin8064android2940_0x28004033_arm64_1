package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class j4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441593d;

    /* renamed from: e, reason: collision with root package name */
    public Object f441594e;

    /* renamed from: f, reason: collision with root package name */
    public int f441595f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k4 f441596g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f441597h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(k4 k4Var, kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f441596g = k4Var;
        this.f441597h = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        j4 j4Var = new j4(this.f441596g, this.f441597h, completion);
        j4Var.f441593d = obj;
        return j4Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j4) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Type inference failed for: r1v8, types: [zk5.y] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008a -> B:11:0x0058). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f441595f
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L35
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1d
            java.lang.Object r1 = r12.f441594e
            zk5.y r1 = (zk5.y) r1
            java.lang.Object r5 = r12.f441593d
            kotlinx.coroutines.q2 r5 = (kotlinx.coroutines.q2) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r12
            r11 = r5
            r5 = r1
            r1 = r11
            goto L58
        L1d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L25:
            java.lang.Object r1 = r12.f441594e
            zk5.y r1 = (zk5.y) r1
            java.lang.Object r5 = r12.f441593d
            kotlinx.coroutines.q2 r5 = (kotlinx.coroutines.q2) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r6 = r5
            r5 = r1
            r1 = r0
            r0 = r12
            goto L6c
        L35:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.f441593d
            r5 = r13
            kotlinx.coroutines.x0 r5 = (kotlinx.coroutines.x0) r5
            r13 = 0
            r1 = 6
            zk5.w r13 = zk5.z.a(r13, r4, r4, r1, r4)
            r6 = 0
            r7 = 0
            z4.i4 r8 = new z4.i4
            r8.<init>(r12, r13, r4)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.q2 r1 = kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            zk5.k r13 = (zk5.k) r13
            zk5.a r5 = new zk5.a
            r5.<init>(r13)
            r13 = r12
        L58:
            r13.f441593d = r1
            r13.f441594e = r5
            r13.f441595f = r3
            zk5.a r5 = (zk5.a) r5
            java.lang.Object r6 = r5.a(r13)
            if (r6 != r0) goto L67
            return r0
        L67:
            r11 = r0
            r0 = r13
            r13 = r6
            r6 = r1
            r1 = r11
        L6c:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L8f
            r13 = r5
            zk5.a r13 = (zk5.a) r13
            java.lang.Object r5 = r13.b()
            r0.f441593d = r6
            r0.f441594e = r13
            r0.f441595f = r2
            kotlinx.coroutines.flow.k r7 = r0.f441597h
            java.lang.Object r5 = r7.emit(r5, r0)
            if (r5 != r1) goto L8a
            return r1
        L8a:
            r5 = r13
            r13 = r0
            r0 = r1
            r1 = r6
            goto L58
        L8f:
            kotlinx.coroutines.o2.a(r6, r4, r3, r4)
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.j4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
