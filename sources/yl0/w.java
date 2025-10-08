package yl0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437612d;

    /* renamed from: e */
    public final /* synthetic */ z f437613e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f437613e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f437613e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x004a A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f437612d
            r2 = 2
            r3 = 1
            yl0.z r4 = r5.f437613e
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L36
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            am0.d r6 = r4.f384197n
            boolean r6 = r6.f4303f
            if (r6 == 0) goto L40
            android.util.Size r6 = yl0.z.F
            ql0.x r6 = r4.f384194h
            if (r6 == 0) goto L38
            r5.f437612d = r3
            java.lang.Object r6 = r6.k(r5)
            if (r6 != r0) goto L36
            return r0
        L36:
            oh5.f0 r6 = (oh5.f0) r6
        L38:
            yl0.v r6 = new yl0.v
            r1 = 0
            r6.<init>(r4, r1)
            r4.E = r6
        L40:
            r5.f437612d = r2
            android.util.Size r6 = yl0.z.F
            java.lang.Object r6 = r4.K(r5)
            if (r6 != r0) goto L4b
            return r0
        L4b:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
