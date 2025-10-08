package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class y7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f432240d;

    /* renamed from: e */
    public int f432241e;

    /* renamed from: f */
    public final /* synthetic */ b8 f432242f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(b8 b8Var, Continuation continuation) {
        super(2, continuation);
        this.f432242f = b8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y7(this.f432242f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x00d0, code lost:
    
        r7 = (dz0.pa) bv4.n0.c(dz0.pa.class);
        r9 = r1.f430277n;
        r10 = com.tencent.mm.sdk.platformtools.z2.a(r8);
        kotlin.jvm.internal.o.f(r10, "getMD5String(...)");
        r7 = ((dz0.d2) r7).Fa(r9, r10);
        com.tencent.mm.sdk.platformtools.m2.j(r1.f430276m, "loadpag, path:" + r7, null);
        r1 = k92.l.f287819a;
        r14.f432240d = r7;
        r14.f432241e = 1;
        r1 = r1.a(r8, r7, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0107, code lost:
    
        if (r1 != r0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0109, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x010a, code lost:
    
        r12 = r0;
        r0 = r14;
        r14 = r1;
        r1 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x002a, code lost:
    
        r14 = r0;
        r0 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0184 A[SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.y7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
