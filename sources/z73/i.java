package z73;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f442362d;

    /* renamed from: e */
    public final /* synthetic */ m f442363e;

    /* renamed from: f */
    public final /* synthetic */ r f442364f;

    /* renamed from: g */
    public final /* synthetic */ h0 f442365g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, r rVar, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f442363e = mVar;
        this.f442364f = rVar;
        this.f442365g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f442363e, this.f442364f, this.f442365g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0078  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws org.json.JSONException {
        /*
            r18 = this;
            r0 = r18
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442362d
            z73.r r3 = r0.f442364f
            z73.m r4 = r0.f442363e
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L27
            if (r2 == r6) goto L21
            if (r2 != r5) goto L19
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L8f
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L21:
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L3a
        L27:
            kotlin.ResultKt.throwOnFailure(r19)
            f83.j r2 = r4.f442379c
            r7 = r3
            z73.p r7 = (z73.p) r7
            java.lang.String r7 = r7.f442385a
            r0.f442362d = r6
            java.lang.Object r2 = r2.b(r7, r6, r0)
            if (r2 != r1) goto L3a
            return r1
        L3a:
            f83.f r2 = (f83.f) r2
            r6 = 0
            if (r2 == 0) goto L92
            z73.p r3 = (z73.p) r3
            e83.g r7 = r3.f442386b
            boolean r8 = r2.f227346c
            if (r8 == 0) goto L51
            f83.d r8 = r2.f227345b
            boolean r9 = r8.f227336b
            if (r9 == 0) goto L51
            lm0.c r8 = r8.f227335a
            r9 = r8
            goto L52
        L51:
            r9 = r6
        L52:
            if (r9 == 0) goto L63
            int r10 = r7.f219764a
            int r11 = r7.f219765b
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 60
            r17 = 0
            lm0.c.b(r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L63:
            r2.f227348e = r7
            java.util.concurrent.locks.ReadWriteLock r7 = r2.f227347d
            kotlin.jvm.internal.h0 r8 = r0.f442365g
            r8.f292782d = r7
            boolean r7 = r2.f227346c
            if (r7 == 0) goto L78
            f83.d r2 = r2.f227345b
            boolean r7 = r2.f227336b
            if (r7 == 0) goto L78
            lm0.c r2 = r2.f227335a
            goto L79
        L78:
            r2 = r6
        L79:
            if (r2 == 0) goto L92
            d83.a r4 = r4.f442384h
            d83.b r6 = new d83.b
            e83.g r7 = r3.f442386b
            lm0.c r3 = r3.f442388c
            r6.<init>(r7, r3, r2)
            r0.f442362d = r5
            java.lang.Object r2 = r4.c(r6, r0)
            if (r2 != r1) goto L8f
            return r1
        L8f:
            r6 = r2
            d83.c r6 = (d83.c) r6
        L92:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z73.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
