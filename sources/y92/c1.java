package y92;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f432981d;

    /* renamed from: e, reason: collision with root package name */
    public int f432982e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f432983f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f432984g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f432985h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(f1 f1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f432984g = f1Var;
        this.f432985h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c1 c1Var = new c1(this.f432984g, this.f432985h, continuation);
        c1Var.f432983f = obj;
        return c1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f432982e
            oh5.f0 r2 = oh5.f0.f319900a
            y92.f1 r3 = r9.f432984g
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L35
            if (r1 == r6) goto L29
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8d
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            java.lang.Object r1 = r9.f432983f
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L72
        L29:
            java.lang.Object r1 = r9.f432981d
            y92.f1 r1 = (y92.f1) r1
            java.lang.Object r6 = r9.f432983f
            kotlinx.coroutines.x0 r6 = (kotlinx.coroutines.x0) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L54
        L35:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f432983f
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            l92.a r1 = r3.f433011q
            if (r1 == 0) goto L74
            wa2.o0 r8 = r3.f433007m
            r9.f432983f = r10
            r9.f432981d = r3
            r9.f432982e = r6
            java.lang.String r6 = r9.f432985h
            java.lang.Object r1 = r8.j0(r1, r6, r9)
            if (r1 != r0) goto L51
            return r0
        L51:
            r6 = r10
            r10 = r1
            r1 = r3
        L54:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L72
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r10 = kotlinx.coroutines.internal.b0.f293133a
            y92.a1 r8 = new y92.a1
            r8.<init>(r1, r7)
            r9.f432983f = r6
            r9.f432981d = r7
            r9.f432982e = r5
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r8, r9)
            if (r10 != r0) goto L72
            return r0
        L72:
            r10 = r2
            goto L75
        L74:
            r10 = r7
        L75:
            if (r10 != 0) goto L8d
            kotlinx.coroutines.o0 r10 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r10 = kotlinx.coroutines.internal.b0.f293133a
            y92.b1 r1 = new y92.b1
            r1.<init>(r3, r7)
            r9.f432983f = r7
            r9.f432981d = r7
            r9.f432982e = r4
            java.lang.Object r10 = kotlinx.coroutines.l.g(r10, r1, r9)
            if (r10 != r0) goto L8d
            return r0
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
