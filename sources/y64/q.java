package y64;

import java.util.TimerTask;

/* loaded from: classes14.dex */
public final class q extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f432447d;

    public q(v vVar) {
        this.f432447d = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    @Override // java.util.TimerTask, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r8 = this;
            y64.v r0 = r8.f432447d
            dm.n r1 = r0.f432464g
            boolean r1 = r1 instanceof q64.b
            if (r1 != 0) goto La
            goto Lb5
        La:
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = r0.V
            long r1 = r1 - r3
            y64.c r3 = r0.f432460c
            if (r3 == 0) goto Lb5
            y64.f0 r3 = (y64.f0) r3
            long r4 = r3.getPlayerBufferedDurationMs()
            long r6 = r3.getCurrentPositionMs()
            long r4 = r4 - r6
            int r3 = r0.X
            long r6 = (long) r3
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 < 0) goto Lb5
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lb5
            long r1 = r0.W
            int r3 = r0.Y
            long r6 = (long) r3
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lb5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "checkDownloadOrFileState bufferMs:"
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = r0.f432459b
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            y64.h r1 = r0.f432463f
            if (r1 == 0) goto Laf
            java.lang.String r1 = r1.f432426d
            if (r1 == 0) goto Laf
            java.lang.Class<na0.z> r4 = na0.z.class
            bv4.m r4 = bv4.n0.c(r4)
            na0.z r4 = (na0.z) r4
            s64.r r4 = r4.ga()
            r4.getClass()
            java.util.HashMap r4 = r4.f352323a
            boolean r1 = r4.containsKey(r1)
            r4 = 0
            if (r1 != 0) goto L6c
            boolean r1 = r0.f432465h
            if (r1 != 0) goto L80
        L6c:
            y64.h r1 = r0.f432463f
            if (r1 == 0) goto L7d
            java.lang.String r1 = r1.f432427e
            if (r1 == 0) goto L7d
            java.lang.String r1 = com.tencent.mm.vfs.w6.i(r1, r4)
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            goto L7e
        L7d:
            r1 = r4
        L7e:
            if (r1 != 0) goto Laf
        L80:
            y64.h r1 = r0.f432463f
            if (r1 == 0) goto L90
            java.lang.String r1 = r1.f432427e
            if (r1 == 0) goto L90
            java.lang.String r1 = com.tencent.mm.vfs.w6.i(r1, r4)
            boolean r4 = com.tencent.mm.vfs.w6.k(r1)
        L90:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "checkIfDownloaderCanceled isFileExists:"
            r1.<init>(r5)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            r1 = 1
            y64.b.i(r0, r3, r1, r3)
            r0.L()
            long r1 = r0.W
            r3 = 1
            long r1 = r1 + r3
            r0.W = r1
        Laf:
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.V = r1
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y64.q.run():void");
    }
}
