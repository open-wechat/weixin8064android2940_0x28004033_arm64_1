package yj2;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class e implements o {

    /* renamed from: a, reason: collision with root package name */
    public final View f437295a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f437296b;

    /* renamed from: c, reason: collision with root package name */
    public e0 f437297c;

    /* renamed from: d, reason: collision with root package name */
    public to.p f437298d;

    /* renamed from: e, reason: collision with root package name */
    public long f437299e;

    /* renamed from: f, reason: collision with root package name */
    public float f437300f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f437301g;

    /* renamed from: h, reason: collision with root package name */
    public to.o f437302h;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e(android.view.View r6, tb2.e r7, yj2.e0 r8) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yj2.e.<init>(android.view.View, tb2.e, yj2.e0):void");
    }

    @Override // yj2.o
    public void a(int i16) {
    }

    @Override // yj2.o
    public to.p b() {
        return i();
    }

    @Override // yj2.o
    public void d(List list) {
        String strJ = j();
        StringBuilder sb6 = new StringBuilder("onAttach: ");
        FinderObject finderObject = ((zd2.v0) this.f437296b.a(zd2.v0.class)).f444180m;
        sb6.append(finderObject != null ? qd2.a.f335566a.x(finderObject, -1) : null);
        sb6.append("\uff0c this=");
        sb6.append(hashCode());
        m2.j(strJ, sb6.toString(), null);
        onDetach();
        boolean z16 = true;
        l(true);
        to.o oVar = this.f437302h;
        if (oVar != null) {
            i().f366092d.K = oVar;
        }
        i().f366092d.f366079u = false;
        if (list != null && !list.isEmpty()) {
            z16 = false;
        }
        if (!z16) {
            to.j jVar = i().f366092d;
            jVar.L.b(9);
            to.l lVar = jVar.f366070i;
            if (lVar != null) {
                lVar.b();
            }
            c(list, "onAttach");
        }
        this.f437300f = 1.0f;
    }

    @Override // yj2.o
    public void e(float f16, boolean z16) {
    }

    @Override // yj2.o
    public void f(long j16, long j17) {
    }

    @Override // yj2.o
    public void g(List list, long j16, boolean z16) {
    }

    public long h() {
        return this.f437299e;
    }

    public final to.p i() {
        to.p pVar = this.f437298d;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.o.o("danmakuManager");
        throw null;
    }

    public abstract String j();

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(boolean r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.j()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onConfigurationChange: isLandscape="
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            vo.i r0 = vo.d.d()
            yj2.e0 r1 = r4.f437297c
            vo.a r1 = r1.f437308c
            if (r5 == 0) goto L25
            if (r1 == 0) goto L2a
            int r1 = r1.f385202b
            goto L2b
        L25:
            if (r1 == 0) goto L2a
            int r1 = r1.f385201a
            goto L2b
        L2a:
            r1 = 2
        L2b:
            r0.f385243c = r1
            r5 = r5 ^ 1
            r0.b(r5)
            yj2.e0 r5 = r4.f437297c
            boolean r1 = r0.f385256p
            float r3 = r4.f437300f
            int r5 = r5.a(r1, r3)
            r0.f385241a = r5
            java.lang.String r5 = r4.j()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "setDanmakuRow: rowCount="
            r1.<init>(r3)
            int r3 = r0.f385243c
            r1.append(r3)
            java.lang.String r3 = ", isVertical="
            r1.append(r3)
            boolean r3 = r0.f385256p
            r1.append(r3)
            java.lang.String r3 = ", duration="
            r1.append(r3)
            int r0 = r0.f385241a
            r1.append(r0)
            java.lang.String r0 = ", playSpeedRatio="
            r1.append(r0)
            float r0 = r4.f437300f
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r2)
            vo.c r5 = new vo.c
            r5.<init>(r2)
            yj2.c r0 = new yj2.c
            r0.<init>(r4)
            r5.f385220a = r0
            yj2.e0 r0 = r4.f437297c
            vo.a r1 = r0.f437308c
            r5.f385225f = r1
            vo.e r1 = r0.f437306a
            r5.f385223d = r1
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            tb2.e r3 = r4.f437296b
            yj2.n r0 = r0.f437307b
            wo.a r0 = r0.a(r1, r3)
            java.util.List r1 = r5.f385222c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            yj2.d r0 = yj2.d.f437294a
            r5.f385221b = r0
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            vo.d r0 = new vo.d
            r0.<init>(r5, r2)
            to.p r5 = r4.i()
            to.j r5 = r5.f366092d
            to.w r1 = r5.L
            vo.d r2 = r5.G
            r2.getClass()
            r2 = 0
            r1.c(r2)
            to.w r5 = r5.L
            r5.getClass()
            android.os.Message r1 = android.os.Message.obtain()
            r2 = 7
            r1.what = r2
            r1.obj = r0
            boolean r0 = r5.a()
            if (r0 == 0) goto Ld4
            android.os.Handler r5 = r5.f366104a
            r5.sendMessage(r1)
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yj2.e.k(boolean):void");
    }

    public final void l(boolean z16) {
        if (z16 != this.f437301g) {
            m2.j(j(), hashCode() + " isAttached from " + this.f437301g + " to " + z16, null);
        }
        this.f437301g = z16;
    }

    public void m(long j16) {
        if (j16 >= 0) {
            j16 += this.f437297c.f437308c != null ? r0.f385206f : 0;
        }
        this.f437299e = j16;
    }

    public void n() {
        if (this.f437301g) {
            String strJ = j();
            StringBuilder sb6 = new StringBuilder("stop: ");
            FinderObject finderObject = ((zd2.v0) this.f437296b.a(zd2.v0.class)).f444180m;
            sb6.append(finderObject != null ? qd2.a.f335566a.x(finderObject, -1) : null);
            m2.j(strJ, sb6.toString(), null);
            to.j jVar = i().f366092d;
            m2.j(jVar.f366065d, "clearDrawingCache()", null);
            jVar.L.b(11);
            to.j jVar2 = i().f366092d;
            jVar2.L.b(9);
            to.l lVar = jVar2.f366070i;
            if (lVar != null) {
                lVar.b();
            }
            i().f366092d.n();
        }
    }

    @Override // yj2.o
    public void onDetach() {
        if (this.f437301g) {
            l(false);
            m(-1L);
            String strJ = j();
            StringBuilder sb6 = new StringBuilder("onDetach: ");
            FinderObject finderObject = ((zd2.v0) this.f437296b.a(zd2.v0.class)).f444180m;
            sb6.append(finderObject != null ? qd2.a.f335566a.x(finderObject, -1) : null);
            sb6.append("\uff0c this=");
            sb6.append(hashCode());
            m2.j(strJ, sb6.toString(), null);
            i().i();
        }
    }
}
