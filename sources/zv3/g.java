package zv3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final i f447669a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f447670b;

    /* renamed from: c, reason: collision with root package name */
    public final Point f447671c = new Point();

    /* renamed from: d, reason: collision with root package name */
    public final a f447672d;

    /* renamed from: e, reason: collision with root package name */
    public f f447673e;

    /* renamed from: f, reason: collision with root package name */
    public Point f447674f;

    /* renamed from: g, reason: collision with root package name */
    public Rect f447675g;

    /* renamed from: h, reason: collision with root package name */
    public final int f447676h;

    public g(Context context, FrameLayout frameLayout, a aVar, int i16) {
        this.f447669a = new i(context, frameLayout);
        this.f447670b = frameLayout;
        this.f447672d = aVar;
        this.f447676h = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0070 A[Catch: all -> 0x0089, TryCatch #0 {all -> 0x0089, blocks: (B:7:0x000e, B:10:0x0016, B:15:0x0024, B:18:0x002a, B:14:0x001e, B:19:0x0030, B:21:0x0046, B:30:0x005a, B:32:0x005e, B:33:0x0062, B:35:0x0068, B:36:0x006c, B:37:0x0070, B:39:0x0074, B:42:0x007d, B:41:0x007a, B:43:0x0085), top: B:49:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.MotionEvent r10) {
        /*
            r9 = this;
            java.lang.String r0 = "handleTouchEvent"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimProxy"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r10 != 0) goto Ld
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        Ld:
            r2 = 0
            r10.getAction()     // Catch: java.lang.Throwable -> L89
            zv3.a r3 = r9.f447672d
            r4 = 2
            if (r3 == 0) goto L30
            android.graphics.Point r5 = r9.f447674f     // Catch: java.lang.Throwable -> L89
            int r6 = r9.f447676h
            if (r5 == 0) goto L1e
            if (r6 != r4) goto L24
        L1e:
            android.graphics.Point r5 = r3.b()     // Catch: java.lang.Throwable -> L89
            r9.f447674f = r5     // Catch: java.lang.Throwable -> L89
        L24:
            android.graphics.Rect r5 = r9.f447675g     // Catch: java.lang.Throwable -> L89
            if (r5 == 0) goto L2a
            if (r6 != r4) goto L30
        L2a:
            android.graphics.Rect r3 = r3.a()     // Catch: java.lang.Throwable -> L89
            r9.f447675g = r3     // Catch: java.lang.Throwable -> L89
        L30:
            float r3 = r10.getX()     // Catch: java.lang.Throwable -> L89
            int r3 = (int) r3     // Catch: java.lang.Throwable -> L89
            android.graphics.Point r5 = r9.f447674f     // Catch: java.lang.Throwable -> L89
            int r5 = r5.x     // Catch: java.lang.Throwable -> L89
            int r3 = r3 + r5
            float r5 = r10.getY()     // Catch: java.lang.Throwable -> L89
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L89
            android.graphics.Point r6 = r9.f447674f     // Catch: java.lang.Throwable -> L89
            int r6 = r6.y     // Catch: java.lang.Throwable -> L89
            int r5 = r5 + r6
            android.graphics.Point r6 = r9.f447671c
            r6.set(r3, r5)     // Catch: java.lang.Throwable -> L89
            int r10 = r10.getAction()     // Catch: java.lang.Throwable -> L89
            zv3.i r7 = r9.f447669a
            if (r10 == 0) goto L85
            r8 = 1
            if (r10 == r8) goto L70
            if (r10 == r4) goto L5a
            r4 = 3
            if (r10 == r4) goto L70
            goto La1
        L5a:
            android.graphics.Rect r10 = r9.f447675g     // Catch: java.lang.Throwable -> L89
            if (r10 != 0) goto L62
            r7.a(r6)     // Catch: java.lang.Throwable -> L89
            goto La1
        L62:
            boolean r10 = r10.contains(r3, r5)     // Catch: java.lang.Throwable -> L89
            if (r10 == 0) goto L6c
            r7.a(r6)     // Catch: java.lang.Throwable -> L89
            goto La1
        L6c:
            r7.h()     // Catch: java.lang.Throwable -> L89
            goto La1
        L70:
            android.graphics.Rect r10 = r9.f447675g     // Catch: java.lang.Throwable -> L89
            if (r10 == 0) goto L7a
            boolean r10 = r10.contains(r3, r5)     // Catch: java.lang.Throwable -> L89
            if (r10 == 0) goto L7d
        L7a:
            r7.a(r6)     // Catch: java.lang.Throwable -> L89
        L7d:
            r7.h()     // Catch: java.lang.Throwable -> L89
            r9.f447675g = r2     // Catch: java.lang.Throwable -> L89
            r9.f447674f = r2     // Catch: java.lang.Throwable -> L89
            goto La1
        L85:
            r7.h()     // Catch: java.lang.Throwable -> L89
            goto La1
        L89:
            r10 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "handleTouchEvent, exp="
            r3.<init>(r4)
            java.lang.String r10 = r10.toString()
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            java.lang.String r3 = "ParticleAnimProxy"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r10, r2)
        La1:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.g.a(android.view.MotionEvent):void");
    }

    public void b(f fVar) {
        i iVar = this.f447669a;
        SnsMethodCalculate.markStartTimeMs("setAnimConfig", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimProxy");
        try {
            if (this.f447673e != fVar) {
                m2.j("ParticleAnimProxy", "setAnimConfig, old=" + this.f447673e, null);
                m2.j("ParticleAnimProxy", "setAnimConfig, new=" + fVar, null);
                iVar.getClass();
                SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
                m2.j("ParticleGenerator", "clear", null);
                iVar.f447680b.clear();
                iVar.f447681c.clear();
                SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
                ViewGroup viewGroup = this.f447670b;
                viewGroup.removeAllViews();
                if (fVar != null) {
                    iVar.j(fVar);
                    viewGroup.setVisibility(0);
                } else {
                    viewGroup.setVisibility(8);
                }
                this.f447673e = fVar;
            } else {
                m2.j("ParticleAnimProxy", "setAnimConfig, config not change", null);
            }
        } catch (Throwable th6) {
            m2.e("ParticleAnimProxy", "setAnimConfig, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setAnimConfig", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimProxy");
    }
}
