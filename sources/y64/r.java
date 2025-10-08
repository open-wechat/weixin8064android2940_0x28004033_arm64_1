package y64;

import java.util.TimerTask;

/* loaded from: classes14.dex */
public final class r extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f432448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f432449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f432450f;

    public r(kotlin.jvm.internal.g0 g0Var, v vVar, kotlin.jvm.internal.g0 g0Var2) {
        this.f432448d = g0Var;
        this.f432449e = vVar;
        this.f432450f = g0Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    @Override // java.util.TimerTask, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r20 = this;
            r0 = r20
            kotlin.jvm.internal.g0 r1 = r0.f432448d
            y64.v r2 = r0.f432449e
            y64.c r2 = r2.f432460c
            r3 = 0
            if (r2 == 0) goto L13
            y64.f0 r2 = (y64.f0) r2
            long r5 = r2.getCurrentPositionMs()
            goto L14
        L13:
            r5 = r3
        L14:
            r1.f292780d = r5
            y64.v r1 = r0.f432449e
            y64.c r1 = r1.f432460c
            if (r1 == 0) goto L23
            y64.f0 r1 = (y64.f0) r1
            long r1 = r1.getDurationMs()
            goto L24
        L23:
            r1 = r3
        L24:
            y64.v r5 = r0.f432449e
            boolean r6 = r5.H
            if (r6 == 0) goto L30
            java.lang.String r6 = r5.f432459b
            kotlin.jvm.internal.g0 r6 = r0.f432448d
            long r6 = r6.f292780d
        L30:
            kotlin.jvm.internal.g0 r6 = r0.f432450f
            long r6 = r6.f292780d
            r8 = -1
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 == 0) goto L4a
            kotlin.jvm.internal.g0 r8 = r0.f432448d
            long r8 = r8.f292780d
            long r10 = r8 - r6
            r12 = 1000(0x3e8, double:4.94E-321)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 > 0) goto L4a
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 >= 0) goto La1
        L4a:
            y64.c r5 = r5.f432460c
            if (r5 == 0) goto L55
            y64.f0 r5 = (y64.f0) r5
            long r5 = r5.getPlayerBufferedDurationMs()
            goto L56
        L55:
            r5 = r3
        L56:
            y64.v r7 = r0.f432449e
            y64.c r7 = r7.f432460c
            if (r7 == 0) goto L63
            y64.f0 r7 = (y64.f0) r7
            long r7 = r7.getCurrentPositionMs()
            goto L64
        L63:
            r7 = r3
        L64:
            long r16 = r5 - r7
            y64.v r5 = r0.f432449e
            dm.n r6 = r5.f432464g
            boolean r7 = r6 instanceof q64.b
            if (r7 == 0) goto L99
            b74.r r5 = r5.f432471n
            if (r5 == 0) goto L99
            b74.q r7 = new b74.q
            boolean r8 = r6 instanceof q64.b
            if (r8 == 0) goto L7b
            q64.b r6 = (q64.b) r6
            goto L7c
        L7b:
            r6 = 0
        L7c:
            if (r6 == 0) goto L80
            long r3 = r6.U1
        L80:
            r10 = r3
            kotlin.jvm.internal.g0 r3 = r0.f432448d
            long r3 = r3.f292780d
            r6 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r6
            long r12 = r3 / r8
            long r14 = r1 / r8
            long r18 = android.os.SystemClock.uptimeMillis()
            r9 = r7
            r9.<init>(r10, r12, r14, r16, r18)
            fn2.m0 r5 = (fn2.m0) r5
            r5.u(r7)
        L99:
            kotlin.jvm.internal.g0 r3 = r0.f432450f
            kotlin.jvm.internal.g0 r4 = r0.f432448d
            long r4 = r4.f292780d
            r3.f292780d = r4
        La1:
            y64.v r3 = r0.f432449e
            r64.a r4 = r3.f432461d
            if (r4 != 0) goto Lac
            r64.a r4 = new r64.a
            r4.<init>()
        Lac:
            r4.f342871g = r1
            d74.v r1 = r3.f432483z
            if (r1 == 0) goto Lb9
            kotlin.jvm.internal.g0 r2 = r0.f432448d
            long r2 = r2.f292780d
            r1.a(r4, r2)
        Lb9:
            y64.v r1 = r0.f432449e
            r1.k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y64.r.run():void");
    }
}
