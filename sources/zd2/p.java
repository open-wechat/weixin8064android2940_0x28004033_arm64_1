package zd2;

/* loaded from: classes3.dex */
public final class p implements xh0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f443977a;

    public p(w wVar) {
        this.f443977a = wVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    @Override // xh0.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r15 = this;
            zd2.w r0 = r15.f443977a
            zd2.h r1 = r0.f444285p
            if (r1 == 0) goto Lce
            wq4.d62 r2 = r1.getCurLiveAdInfo()
            if (r2 == 0) goto Lce
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r1.getCurStartPlayTime()
            long r5 = r3 - r5
            long r7 = r1.getVideoTotalTime()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            long r8 = r7.longValue()
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r9 = 1
            r10 = 0
            if (r8 == 0) goto L2c
            r8 = r9
            goto L2d
        L2c:
            r8 = r10
        L2d:
            r11 = 0
            if (r8 == 0) goto L31
            goto L32
        L31:
            r7 = r11
        L32:
            r8 = 2
            if (r7 == 0) goto L3a
            long r12 = r7.longValue()
            goto L3e
        L3a:
            long r12 = r2.getLong(r8)
        L3e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r14 = "onLive PlayerResume startPos: "
            r7.<init>(r14)
            r7.append(r5)
            java.lang.String r14 = " curTime: "
            r7.append(r14)
            r7.append(r3)
            java.lang.String r3 = " startTime: "
            r7.append(r3)
            long r3 = r2.getLong(r9)
            r7.append(r3)
            java.lang.String r3 = " duration: "
            r7.append(r3)
            r7.append(r12)
            java.lang.String r3 = " curStartPlayTime: "
            r7.append(r3)
            long r3 = r1.getCurStartPlayTime()
            r7.append(r3)
            java.lang.String r3 = " live_ad_id: "
            r7.append(r3)
            java.lang.String r3 = r2.getString(r10)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            java.lang.String r4 = "LiveAdVideoSlice"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r11)
            int r3 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r3 <= 0) goto L95
            java.lang.String r1 = r2.getString(r10)
            if (r1 != 0) goto L91
            java.lang.String r1 = ""
        L91:
            zd2.w.A3(r0, r1)
            goto Lce
        L95:
            j63.o r0 = r1.getPlayer()
            int r0 = r0.getState()
            if (r0 == 0) goto Lc5
            if (r0 == r9) goto Laf
            if (r0 == r8) goto Laf
            switch(r0) {
                case 6: goto La7;
                case 7: goto Laf;
                case 8: goto Laf;
                case 9: goto Laf;
                case 10: goto Laf;
                case 11: goto Lc5;
                default: goto La6;
            }
        La6:
            goto Lc7
        La7:
            j63.o r0 = r1.getPlayer()
            r0.start()
            goto Lc7
        Laf:
            java.lang.String r2 = r1.getFTPPTag()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "pause return for state:"
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r11)
            goto Lc7
        Lc5:
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
        Lc7:
            j63.o r0 = r1.getPlayer()
            r0.seekTo(r5)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.p.a():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // xh0.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            r3 = this;
            zd2.w r0 = r3.f443977a
            zd2.h r1 = r0.f444285p
            if (r1 == 0) goto L12
            j63.o r1 = r1.getPlayer()
            boolean r1 = r1.isPlaying()
            r2 = 1
            if (r1 != r2) goto L12
            goto L13
        L12:
            r2 = 0
        L13:
            if (r2 == 0) goto L1c
            zd2.h r0 = r0.f444285p
            if (r0 == 0) goto L1c
            r0.q()
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.p.b():void");
    }
}
