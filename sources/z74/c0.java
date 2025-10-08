package z74;

/* loaded from: classes9.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f442429d;

    /* renamed from: e */
    public final /* synthetic */ String f442430e;

    /* renamed from: f */
    public final /* synthetic */ int f442431f;

    public c0(q0 q0Var, String str, int i16) {
        this.f442429d = q0Var;
        this.f442430e = str;
        this.f442431f = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0034  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r9 = this;
            z74.q0 r0 = r9.f442429d
            byte[] r1 = r0.f442524o
            r2 = 0
            if (r1 != 0) goto L10
            java.lang.String r0 = r0.f442529t
            java.lang.String r1 = "onEventChanged contextBytes is null, can not call onPlayEvent"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
            return
        L10:
            java.util.concurrent.CopyOnWriteArraySet r3 = r0.f442517e
            java.util.Iterator r3 = r3.iterator()
        L16:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L8b
            java.lang.Object r4 = r3.next()
            com.tencent.unit_rc.WeakPtr r4 = (com.tencent.unit_rc.WeakPtr) r4
            r5 = 0
            java.lang.String r6 = r9.f442430e
            if (r6 == 0) goto L34
            int r7 = r6.length()
            r8 = 1
            if (r7 <= 0) goto L30
            r7 = r8
            goto L31
        L30:
            r7 = r5
        L31:
            if (r7 != r8) goto L34
            goto L35
        L34:
            r8 = r5
        L35:
            if (r8 == 0) goto L43
            java.nio.charset.Charset r5 = wk5.c.f393260a
            byte[] r5 = r6.getBytes(r5)
            java.lang.String r6 = "getBytes(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            goto L45
        L43:
            byte[] r5 = new byte[r5]
        L45:
            java.lang.String r6 = r0.f442529t
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "mPlayerStateListeners onEventChanged onPlayEvent event:"
            r7.<init>(r8)
            int r8 = r9.f442431f
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r2)
            java.lang.Object r6 = r4.lock()
            b94.x2 r6 = (b94.x2) r6
            if (r6 == 0) goto L66
            r6.e(r1, r8, r5)
        L66:
            r6 = 7
            if (r8 != r6) goto L7a
            boolean r6 = r0.f442521i
            if (r6 != 0) goto L7a
            java.lang.Object r6 = r4.lock()
            b94.x2 r6 = (b94.x2) r6
            if (r6 == 0) goto L7a
            r7 = 15
            r6.Q(r1, r7, r5)
        L7a:
            r6 = 2
            if (r8 != r6) goto L16
            java.lang.Object r4 = r4.lock()
            b94.x2 r4 = (b94.x2) r4
            if (r4 == 0) goto L16
            r6 = 14
            r4.Q(r1, r6, r5)
            goto L16
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z74.c0.run():void");
    }
}
