package yn5;

import rn5.m;
import sn5.f;
import un5.i;
import un5.j;

/* loaded from: classes14.dex */
public class c implements m {

    /* renamed from: d, reason: collision with root package name */
    public final m f437925d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f437926e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f437927f;

    /* renamed from: g, reason: collision with root package name */
    public b f437928g;

    public c(m mVar) {
        this.f437925d = mVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x002d, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0073 A[LOOP:1: B:32:0x003f->B:51:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0070 A[SYNTHETIC] */
    @Override // rn5.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r11) {
        /*
            r10 = this;
            boolean r0 = r10.f437927f
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r10)
            boolean r0 = r10.f437927f     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto Lc
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L92
            return
        Lc:
            boolean r0 = r10.f437926e     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L24
            yn5.b r0 = r10.f437928g     // Catch: java.lang.Throwable -> L92
            if (r0 != 0) goto L1b
            yn5.b r0 = new yn5.b     // Catch: java.lang.Throwable -> L92
            r0.<init>()     // Catch: java.lang.Throwable -> L92
            r10.f437928g = r0     // Catch: java.lang.Throwable -> L92
        L1b:
            if (r11 != 0) goto L1f
            java.lang.Object r11 = un5.j.f374472c     // Catch: java.lang.Throwable -> L92
        L1f:
            r0.a(r11)     // Catch: java.lang.Throwable -> L92
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L92
            return
        L24:
            r0 = 1
            r10.f437926e = r0     // Catch: java.lang.Throwable -> L92
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L92
            rn5.m r1 = r10.f437925d     // Catch: java.lang.Throwable -> L89
            r1.a(r11)     // Catch: java.lang.Throwable -> L89
        L2d:
            monitor-enter(r10)
            yn5.b r1 = r10.f437928g     // Catch: java.lang.Throwable -> L86
            r2 = 0
            if (r1 != 0) goto L37
            r10.f437926e = r2     // Catch: java.lang.Throwable -> L86
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L86
            return
        L37:
            r3 = 0
            r10.f437928g = r3     // Catch: java.lang.Throwable -> L86
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L86
            java.lang.Object[] r1 = r1.f437923a
            int r4 = r1.length
            r5 = r2
        L3f:
            if (r5 >= r4) goto L2d
            r6 = r1[r5]
            if (r6 != 0) goto L46
            goto L2d
        L46:
            rn5.m r7 = r10.f437925d     // Catch: java.lang.Throwable -> L76
            java.lang.Object r8 = un5.j.f374471b     // Catch: java.lang.Throwable -> L76
            if (r6 != r8) goto L51
            r7.d()     // Catch: java.lang.Throwable -> L76
        L4f:
            r6 = r0
            goto L6e
        L51:
            java.lang.Object r8 = un5.j.f374472c     // Catch: java.lang.Throwable -> L76
            if (r6 != r8) goto L5a
            r7.a(r3)     // Catch: java.lang.Throwable -> L76
        L58:
            r6 = r2
            goto L6e
        L5a:
            java.lang.Class r8 = r6.getClass()     // Catch: java.lang.Throwable -> L76
            java.lang.Class<un5.i> r9 = un5.i.class
            if (r8 != r9) goto L6a
            un5.i r6 = (un5.i) r6     // Catch: java.lang.Throwable -> L76
            java.lang.Throwable r6 = r6.f374469d     // Catch: java.lang.Throwable -> L76
            r7.onError(r6)     // Catch: java.lang.Throwable -> L76
            goto L4f
        L6a:
            r7.a(r6)     // Catch: java.lang.Throwable -> L76
            goto L58
        L6e:
            if (r6 == 0) goto L73
            r10.f437927f = r0     // Catch: java.lang.Throwable -> L76
            return
        L73:
            int r5 = r5 + 1
            goto L3f
        L76:
            r1 = move-exception
            r10.f437927f = r0
            sn5.f.b(r1)
            rn5.m r0 = r10.f437925d
            java.lang.Throwable r11 = sn5.m.a(r1, r11)
            r0.onError(r11)
            return
        L86:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L86
            throw r11
        L89:
            r1 = move-exception
            r10.f437927f = r0
            rn5.m r0 = r10.f437925d
            sn5.f.d(r1, r0, r11)
            return
        L92:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L92
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: yn5.c.a(java.lang.Object):void");
    }

    @Override // rn5.m
    public void d() {
        if (this.f437927f) {
            return;
        }
        synchronized (this) {
            if (this.f437927f) {
                return;
            }
            this.f437927f = true;
            if (!this.f437926e) {
                this.f437926e = true;
                this.f437925d.d();
                return;
            }
            b bVar = this.f437928g;
            if (bVar == null) {
                bVar = new b();
                this.f437928g = bVar;
            }
            bVar.a(j.f374471b);
        }
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        f.b(th6);
        if (this.f437927f) {
            return;
        }
        synchronized (this) {
            if (this.f437927f) {
                return;
            }
            this.f437927f = true;
            if (!this.f437926e) {
                this.f437926e = true;
                this.f437925d.onError(th6);
                return;
            }
            b bVar = this.f437928g;
            if (bVar == null) {
                bVar = new b();
                this.f437928g = bVar;
            }
            bVar.a(new i(th6));
        }
    }
}
