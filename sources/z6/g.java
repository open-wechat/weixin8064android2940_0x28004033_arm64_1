package z6;

/* loaded from: classes.dex */
public abstract class g {
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(androidx.lifecycle.o r5, kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof z6.f
            if (r0 == 0) goto L13
            r0 = r6
            z6.f r0 = (z6.f) r0
            int r1 = r0.f442020g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f442020g = r1
            goto L18
        L13:
            z6.f r0 = new z6.f
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f442019f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442020g
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f442018e
            kotlin.jvm.internal.h0 r5 = (kotlin.jvm.internal.h0) r5
            java.lang.Object r0 = r0.f442017d
            androidx.lifecycle.o r0 = (androidx.lifecycle.o) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2f
            goto L68
        L2f:
            r6 = move-exception
            goto L7a
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.h0 r6 = new kotlin.jvm.internal.h0
            r6.<init>()
            r0.f442017d = r5     // Catch: java.lang.Throwable -> L75
            r0.f442018e = r6     // Catch: java.lang.Throwable -> L75
            r0.f442020g = r3     // Catch: java.lang.Throwable -> L75
            kotlinx.coroutines.r r2 = new kotlinx.coroutines.r     // Catch: java.lang.Throwable -> L75
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)     // Catch: java.lang.Throwable -> L75
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L75
            r2.j()     // Catch: java.lang.Throwable -> L75
            coil.util.-Lifecycles$observeStarted$2$1 r0 = new coil.util.-Lifecycles$observeStarted$2$1     // Catch: java.lang.Throwable -> L75
            r0.<init>()     // Catch: java.lang.Throwable -> L75
            r6.f292782d = r0     // Catch: java.lang.Throwable -> L75
            androidx.lifecycle.x r0 = (androidx.lifecycle.x) r0     // Catch: java.lang.Throwable -> L75
            r5.a(r0)     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = r2.i()     // Catch: java.lang.Throwable -> L75
            if (r0 != r1) goto L66
            return r1
        L66:
            r0 = r5
            r5 = r6
        L68:
            java.lang.Object r5 = r5.f292782d
            androidx.lifecycle.x r5 = (androidx.lifecycle.x) r5
            if (r5 != 0) goto L6f
            goto L72
        L6f:
            r0.c(r5)
        L72:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        L75:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L7a:
            java.lang.Object r5 = r5.f292782d
            androidx.lifecycle.x r5 = (androidx.lifecycle.x) r5
            if (r5 != 0) goto L81
            goto L84
        L81:
            r0.c(r5)
        L84:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z6.g.a(androidx.lifecycle.o, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
