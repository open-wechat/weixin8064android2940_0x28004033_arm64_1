package y92;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f432999d;

    /* renamed from: e, reason: collision with root package name */
    public int f433000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f433001f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Continuation continuation) {
        super(2, continuation);
        this.f433001f = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f433001f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f433000e
            r2 = 0
            y92.g r3 = r14.f433001f
            r4 = 2
            r5 = 3
            r6 = 1
            if (r1 == 0) goto L2f
            if (r1 == r6) goto L2b
            if (r1 == r4) goto L23
            if (r1 != r5) goto L1b
            java.lang.Object r0 = r14.f432999d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r15)
            goto La9
        L1b:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L23:
            java.lang.Object r1 = r14.f432999d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r15)
            goto L8d
        L2b:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L6e
        L2f:
            kotlin.ResultKt.throwOnFailure(r15)
            wq4.fr1 r15 = new wq4.fr1
            r15.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r7 = 8334(0x208e, float:1.1678E-41)
            wq4.rq0 r1 = r1.a(r7)
            r15.set(r6, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r15.set(r4, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            r15.set(r5, r1)
            com.tencent.mm.modelbase.i r15 = r15.d()
            qp2.j r15 = (qp2.j) r15
            android.content.Context r8 = r3.f111732d
            r9 = 0
            r10 = 0
            r12 = 6
            r13 = 0
            r7 = r15
            qp2.j.r(r7, r8, r9, r10, r12, r13)
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            r14.f433000e = r6
            java.lang.Object r15 = m82.g.a(r15, r1, r14)
            if (r15 != r0) goto L6e
            return r0
        L6e:
            r1 = r15
            m82.h r1 = (m82.h) r1
            boolean r15 = r1 instanceof m82.i
            if (r15 == 0) goto L8d
            th5.l r15 = r1.f303344a
            if (r15 != 0) goto L7d
            th5.l r15 = r14.getContext()
        L7d:
            y92.d r6 = new y92.d
            r6.<init>(r1, r2, r3)
            r14.f432999d = r1
            r14.f433000e = r4
            java.lang.Object r15 = kotlinx.coroutines.l.g(r15, r6, r14)
            if (r15 != r0) goto L8d
            return r0
        L8d:
            boolean r15 = r1 instanceof m82.b
            if (r15 == 0) goto La9
            th5.l r15 = r1.f303344a
            if (r15 != 0) goto L99
            th5.l r15 = r14.getContext()
        L99:
            y92.c r3 = new y92.c
            r3.<init>(r1, r2)
            r14.f432999d = r1
            r14.f433000e = r5
            java.lang.Object r15 = kotlinx.coroutines.l.g(r15, r3, r14)
            if (r15 != r0) goto La9
            return r0
        La9:
            oh5.f0 r15 = oh5.f0.f319900a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: y92.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
