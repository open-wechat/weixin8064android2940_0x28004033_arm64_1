package y93;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a */
    public na3.a f433230a;

    /* renamed from: b */
    public d f433231b;

    /* renamed from: c */
    public i f433232c;

    /* renamed from: d */
    public final byte[] f433233d = new byte[81920];

    /* renamed from: e */
    public int f433234e = -1;

    /* renamed from: f */
    public int f433235f = 0;

    /* renamed from: g */
    public int f433236g = -1;

    /* renamed from: h */
    public int f433237h = 0;

    public a(na3.a aVar) {
        this.f433230a = aVar;
    }

    public final synchronized void a(byte[] bArr, int i16, int i17) {
        int i18 = i16 - this.f433234e;
        this.f433235f = i18 + i17;
        System.arraycopy(bArr, 0, this.f433233d, i18, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0082 A[Catch: all -> 0x00b1, TryCatch #0 {, blocks: (B:54:0x0001, B:56:0x0007, B:59:0x000d, B:61:0x002a, B:64:0x0034, B:66:0x0039, B:69:0x003e, B:71:0x0042, B:72:0x004c, B:87:0x0082, B:88:0x008c, B:75:0x0051, B:78:0x005d, B:80:0x0066, B:84:0x006e, B:91:0x0093, B:94:0x0097), top: B:100:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean b() {
        /*
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.f433234e     // Catch: java.lang.Throwable -> Lb1
            r1 = 1
            r2 = 0
            if (r0 < 0) goto L97
            int r3 = r7.f433235f     // Catch: java.lang.Throwable -> Lb1
            if (r3 > 0) goto Ld
            goto L97
        Ld:
            byte[] r0 = new byte[r3]     // Catch: java.lang.Throwable -> Lb1
            byte[] r4 = r7.f433233d     // Catch: java.lang.Throwable -> Lb1
            java.lang.System.arraycopy(r4, r2, r0, r2, r3)     // Catch: java.lang.Throwable -> Lb1
            y93.i r3 = r7.f433232c     // Catch: java.lang.Throwable -> Lb1
            int r4 = r7.f433234e     // Catch: java.lang.Throwable -> Lb1
            long r4 = (long) r4     // Catch: java.lang.Throwable -> Lb1
            int r6 = r7.f433235f     // Catch: java.lang.Throwable -> Lb1
            r3.e(r0, r4, r6)     // Catch: java.lang.Throwable -> Lb1
            y93.d r0 = r7.f433231b     // Catch: java.lang.Throwable -> Lb1
            int r3 = r7.f433234e     // Catch: java.lang.Throwable -> Lb1
            int r4 = r7.f433235f     // Catch: java.lang.Throwable -> Lb1
            int[] r0 = r0.c(r3, r4)     // Catch: java.lang.Throwable -> Lb1
            if (r0 != 0) goto L34
            java.lang.String r0 = "MicroMsg.Music.FileBytesCacheMgr"
            java.lang.String r1 = "flushBufferAll, range is null"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r3)     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r7)
            return r2
        L34:
            r3 = r0[r2]     // Catch: java.lang.Throwable -> Lb1
            r4 = -1
            if (r3 == r4) goto L93
            r5 = r0[r1]     // Catch: java.lang.Throwable -> Lb1
            if (r5 != r4) goto L3e
            goto L93
        L3e:
            r5 = r0[r1]     // Catch: java.lang.Throwable -> Lb1
            if (r3 > r5) goto L4c
            y93.d r5 = r7.f433231b     // Catch: java.lang.Throwable -> Lb1
            java.util.BitSet r5 = r5.f433242a     // Catch: java.lang.Throwable -> Lb1
            r5.set(r3)     // Catch: java.lang.Throwable -> Lb1
            int r3 = r3 + 1
            goto L3e
        L4c:
            r3 = r0[r2]     // Catch: java.lang.Throwable -> Lb1
            if (r3 > 0) goto L51
            goto L7f
        L51:
            int r3 = r3 + r4
            y93.d r4 = r7.f433231b     // Catch: java.lang.Throwable -> Lb1
            java.util.BitSet r4 = r4.f433242a     // Catch: java.lang.Throwable -> Lb1
            boolean r4 = r4.get(r3)     // Catch: java.lang.Throwable -> Lb1
            if (r4 == 0) goto L5d
            goto L7f
        L5d:
            int r4 = r7.f433236g     // Catch: java.lang.Throwable -> Lb1
            int r5 = r7.f433237h     // Catch: java.lang.Throwable -> Lb1
            int r4 = r4 + r5
            int r6 = r7.f433234e     // Catch: java.lang.Throwable -> Lb1
            if (r4 != r6) goto L7f
            int r4 = r7.f433235f     // Catch: java.lang.Throwable -> Lb1
            if (r4 <= 0) goto L7f
            r4 = 8192(0x2000, float:1.148E-41)
            if (r5 < r4) goto L7f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r4 = "MicroMsg.Music.FileBytesCacheMgr"
            java.lang.String r5 = "isCanSavePreviousIndex, save index :%d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)     // Catch: java.lang.Throwable -> Lb1
            r3 = r1
            goto L80
        L7f:
            r3 = r2
        L80:
            if (r3 == 0) goto L8c
            y93.d r3 = r7.f433231b     // Catch: java.lang.Throwable -> Lb1
            r0 = r0[r2]     // Catch: java.lang.Throwable -> Lb1
            int r0 = r0 - r1
            java.util.BitSet r2 = r3.f433242a     // Catch: java.lang.Throwable -> Lb1
            r2.set(r0)     // Catch: java.lang.Throwable -> Lb1
        L8c:
            y93.d r0 = r7.f433231b     // Catch: java.lang.Throwable -> Lb1
            r0.d()     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r7)
            return r1
        L93:
            r0 = r0[r1]     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r7)
            return r2
        L97:
            java.lang.String r3 = "MicroMsg.Music.FileBytesCacheMgr"
            java.lang.String r4 = "flushBufferAll(), mOffset:%d, mSize:%d"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lb1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lb1
            r5[r2] = r0     // Catch: java.lang.Throwable -> Lb1
            int r0 = r7.f433235f     // Catch: java.lang.Throwable -> Lb1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lb1
            r5[r1] = r0     // Catch: java.lang.Throwable -> Lb1
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r5)     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r7)
            return r2
        Lb1:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y93.a.b():boolean");
    }

    public long c() {
        return this.f433230a.getSize();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean d(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f433234e     // Catch: java.lang.Throwable -> Lf
            if (r0 > r3) goto Lc
            int r1 = r2.f433235f     // Catch: java.lang.Throwable -> Lf
            int r0 = r0 + r1
            if (r3 > r0) goto Lc
            r3 = 1
            goto Ld
        Lc:
            r3 = 0
        Ld:
            monitor-exit(r2)
            return r3
        Lf:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y93.a.d(int):boolean");
    }

    public final synchronized boolean e(int i16) {
        int i17;
        i17 = this.f433234e;
        return i17 <= i16 && i16 <= i17 + 81920;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int f(byte[] r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y93.a.f(byte[], int, int):int");
    }

    public final synchronized void g(int i16) {
        this.f433236g = this.f433234e;
        this.f433237h = this.f433235f;
        this.f433234e = i16;
        this.f433235f = 0;
    }

    public int h(byte[] bArr, int i16, int i17) {
        if (bArr == null || i16 < 0 || i17 < 0) {
            m2.e("MicroMsg.Music.FileBytesCacheMgr", "write() params is invalid, offset:%d, size:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            return -1;
        }
        if (c() <= 0) {
            m2.e("MicroMsg.Music.FileBytesCacheMgr", "write() fileLength is error, file length is " + c(), null);
            return -1;
        }
        int i18 = i16 + i17;
        long j16 = i18;
        if (j16 > c()) {
            m2.e("MicroMsg.Music.FileBytesCacheMgr", "write() endOffset is error, endOffset:%d, file length:%d", Integer.valueOf(i18), Long.valueOf(c()));
            return -1;
        }
        if (e(i16) && e(i18)) {
            if (!d(i16) || !d(i18)) {
                if (d(i16)) {
                    a(bArr, i16, i17);
                    if (this.f433235f == 81920) {
                        b();
                        g(i18);
                    }
                } else {
                    b();
                    g(i16);
                    a(bArr, i16, i17);
                }
            }
        } else if (e(i16) && !e(i18) && d(i16)) {
            int i19 = 81920 - this.f433235f;
            int i26 = i17 - i19;
            if (i19 > 0) {
                a(bArr, i16, i19);
            }
            b();
            int i27 = i16 + i19;
            g(i27);
            if (i26 > 0) {
                synchronized (this) {
                    int i28 = i27 - this.f433234e;
                    this.f433235f = i28 + i26;
                    System.arraycopy(bArr, i19, this.f433233d, i28, i26);
                }
            }
        } else {
            b();
            g(i16);
            a(bArr, i16, i17);
        }
        if (j16 != c()) {
            return 1;
        }
        b();
        g(i18);
        return 1;
    }
}
