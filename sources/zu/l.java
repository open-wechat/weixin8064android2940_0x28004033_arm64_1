package zu;

import kotlin.Result;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public volatile q2 f447459a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Result f447460b;

    /* renamed from: c, reason: collision with root package name */
    public volatile di5.l f447461c;

    /* renamed from: d, reason: collision with root package name */
    public final x0 f447462d = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    /* renamed from: e, reason: collision with root package name */
    public final f f447463e = new f(this);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof zu.g
            if (r0 == 0) goto L13
            r0 = r12
            zu.g r0 = (zu.g) r0
            int r1 = r0.f447448g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f447448g = r1
            goto L18
        L13:
            zu.g r0 = new zu.g
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f447446e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f447448g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r0 = r0.f447445d
            zu.l r0 = (zu.l) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L2c
            goto L84
        L2c:
            r12 = move-exception
            goto L9f
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L37:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlin.Result r12 = r11.f447460b
            if (r12 == 0) goto L5a
            kotlin.Result r12 = r11.f447460b
            r2 = 0
            if (r12 == 0) goto L4e
            java.lang.Object r12 = r12.getValue()
            boolean r12 = kotlin.Result.m318isSuccessimpl(r12)
            if (r12 != r4) goto L4e
            r2 = r4
        L4e:
            if (r2 == 0) goto L5a
            kotlin.Result r12 = r11.f447460b
            kotlin.jvm.internal.o.d(r12)
            java.lang.Object r12 = r12.getValue()
            return r12
        L5a:
            kotlinx.coroutines.q2 r12 = r11.f447459a
            if (r12 == 0) goto L61
            kotlinx.coroutines.o2.a(r12, r3, r4, r3)
        L61:
            kotlinx.coroutines.x0 r5 = r11.f447462d
            r6 = 0
            r7 = 0
            zu.k r8 = new zu.k
            r8.<init>(r11, r3)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.q2 r12 = kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            r11.f447459a = r12
            kotlinx.coroutines.q2 r12 = r11.f447459a     // Catch: java.lang.Exception -> L2c
            if (r12 == 0) goto L83
            r0.f447445d = r11     // Catch: java.lang.Exception -> L2c
            r0.f447448g = r4     // Catch: java.lang.Exception -> L2c
            kotlinx.coroutines.b3 r12 = (kotlinx.coroutines.b3) r12     // Catch: java.lang.Exception -> L2c
            java.lang.Object r12 = r12.S(r0)     // Catch: java.lang.Exception -> L2c
            if (r12 != r1) goto L83
            return r1
        L83:
            r0 = r11
        L84:
            kotlin.Result r12 = r0.f447460b
            if (r12 == 0) goto L8d
            java.lang.Object r12 = r12.getValue()
            goto L9e
        L8d:
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "No Location"
            r12.<init>(r0)
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m311constructorimpl(r12)
        L9e:
            return r12
        L9f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestLocationJob join failed: "
            r0.<init>(r1)
            java.lang.String r12 = r12.getMessage()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "FlutterBSGetPoiHelper"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r3)
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "Location request failed"
            r12.<init>(r0)
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m311constructorimpl(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: zu.l.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
