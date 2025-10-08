package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441455d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f441456e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f441457f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(a1 a1Var, Continuation continuation) {
        super(3, continuation);
        this.f441457f = a1Var;
    }

    @Override // di5.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        t0 previous = (t0) obj;
        t0 next = (t0) obj2;
        Continuation continuation = (Continuation) obj3;
        kotlin.jvm.internal.o.g(previous, "previous");
        kotlin.jvm.internal.o.g(next, "next");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        d2 d2Var = new d2(this.f441457f, continuation);
        d2Var.f441455d = previous;
        d2Var.f441456e = next;
        return d2Var.invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.f441455d
            z4.t0 r7 = (z4.t0) r7
            java.lang.Object r0 = r6.f441456e
            z4.t0 r0 = (z4.t0) r0
            java.lang.String r1 = "$this$shouldPrioritizeOver"
            kotlin.jvm.internal.o.g(r0, r1)
            java.lang.String r1 = "previous"
            kotlin.jvm.internal.o.g(r7, r1)
            java.lang.String r1 = "loadType"
            z4.a1 r2 = r6.f441457f
            kotlin.jvm.internal.o.g(r2, r1)
            int r1 = r0.f441764a
            int r3 = r7.f441764a
            if (r1 <= r3) goto L25
            goto L60
        L25:
            z4.b5 r1 = r7.f441765b
            boolean r3 = r1 instanceof z4.a5
            z4.b5 r4 = r0.f441765b
            if (r3 == 0) goto L32
            boolean r3 = r4 instanceof z4.z4
            if (r3 == 0) goto L32
            goto L60
        L32:
            boolean r3 = r4 instanceof z4.a5
            if (r3 == 0) goto L3b
            boolean r3 = r1 instanceof z4.z4
            if (r3 == 0) goto L3b
            goto L5e
        L3b:
            int r3 = r4.f441419c
            int r5 = r1.f441419c
            if (r3 == r5) goto L42
            goto L60
        L42:
            int r3 = r4.f441420d
            int r5 = r1.f441420d
            if (r3 == r5) goto L49
            goto L60
        L49:
            z4.a1 r3 = z4.a1.PREPEND
            if (r2 != r3) goto L54
            int r3 = r1.f441417a
            int r5 = r4.f441417a
            if (r3 >= r5) goto L54
            goto L5e
        L54:
            z4.a1 r3 = z4.a1.APPEND
            if (r2 != r3) goto L60
            int r1 = r1.f441418b
            int r2 = r4.f441418b
            if (r1 >= r2) goto L60
        L5e:
            r1 = 0
            goto L61
        L60:
            r1 = 1
        L61:
            if (r1 == 0) goto L64
            r7 = r0
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.d2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
