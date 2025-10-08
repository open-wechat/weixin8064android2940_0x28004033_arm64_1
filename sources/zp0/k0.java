package zp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.coroutines.Continuation;
import rq0.k9;

/* loaded from: classes6.dex */
public final class k0 implements uq0.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f446600a;

    public k0(v0 v0Var) {
        this.f446600a = v0Var;
    }

    @Override // uq0.h0
    public void a(MJTime seekTime) {
        kotlin.jvm.internal.o.g(seekTime, "seekTime");
        this.f446600a.J3().R3(seekTime);
    }

    @Override // uq0.h0
    public Object b(Continuation continuation) {
        Object objW3 = k9.W3(this.f446600a.J3(), false, continuation, 1, null);
        return objW3 == uh5.a.f373049d ? objW3 : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uq0.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(boolean r5, com.tencent.maas.model.time.MJTime r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof zp0.j0
            if (r0 == 0) goto L13
            r0 = r7
            zp0.j0 r0 = (zp0.j0) r0
            int r1 = r0.f446594f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f446594f = r1
            goto L18
        L13:
            zp0.j0 r0 = new zp0.j0
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f446592d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f446594f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            zp0.v0 r7 = r4.f446600a
            if (r5 == 0) goto L45
            rq0.k9 r5 = r7.J3()
            r0.f446594f = r3
            r6 = 0
            r7 = 0
            java.lang.Object r5 = rq0.k9.W3(r5, r6, r0, r3, r7)
            if (r5 != r1) goto L4c
            return r1
        L45:
            rq0.k9 r5 = r7.J3()
            r5.R3(r6)
        L4c:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: zp0.k0.c(boolean, com.tencent.maas.model.time.MJTime, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
