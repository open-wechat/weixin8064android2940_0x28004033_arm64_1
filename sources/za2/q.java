package za2;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443101d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f443102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f443103f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f443104g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xd2.p f443105h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(f0 f0Var, s sVar, xd2.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f443103f = f0Var;
        this.f443104g = sVar;
        this.f443105h = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q qVar = new q(this.f443103f, this.f443104g, this.f443105h, continuation);
        qVar.f443102e = obj;
        return qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f443101d
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r10)
            goto L97
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1a:
            java.lang.Object r1 = r9.f443102e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            goto L45
        L23:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f443102e
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            r1 = r10
            r10 = r9
        L2c:
            kotlin.jvm.internal.f0 r5 = r10.f443103f
            int r5 = r5.f292775d
            if (r5 <= 0) goto L67
            boolean r5 = kotlinx.coroutines.y0.h(r1)
            if (r5 == 0) goto L67
            r10.f443102e = r1
            r10.f443101d = r4
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r5, r10)
            if (r5 != r0) goto L45
            return r0
        L45:
            kotlin.jvm.internal.f0 r5 = r10.f443103f
            int r6 = r5.f292775d
            int r6 = r6 + (-1)
            r5.f292775d = r6
            za2.s r6 = r10.f443104g
            java.lang.String r6 = r6.a()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "countdown: "
            r7.<init>(r8)
            int r5 = r5.f292775d
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r2)
            goto L2c
        L67:
            xd2.p r1 = r10.f443105h
            r1.getClass()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "hadCountDownLocationShow: "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = r1.F
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r2)
            r1.G = r4
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            za2.p r4 = new za2.p
            za2.s r5 = r10.f443104g
            r4.<init>(r5, r2)
            r10.f443102e = r2
            r10.f443101d = r3
            java.lang.Object r10 = kotlinx.coroutines.l.g(r1, r4, r10)
            if (r10 != r0) goto L97
            return r0
        L97:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: za2.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
