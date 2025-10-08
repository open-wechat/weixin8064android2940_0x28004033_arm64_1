package yh0;

import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final TextureView f436895a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f436896b;

    /* renamed from: c, reason: collision with root package name */
    public int f436897c;

    /* renamed from: d, reason: collision with root package name */
    public int f436898d;

    /* renamed from: e, reason: collision with root package name */
    public int f436899e = 640;

    /* renamed from: f, reason: collision with root package name */
    public int f436900f = 480;

    /* renamed from: g, reason: collision with root package name */
    public int f436901g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f436902h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f436903i = 1;

    /* renamed from: j, reason: collision with root package name */
    public int f436904j = 0;

    /* renamed from: k, reason: collision with root package name */
    public float f436905k = 1.0f;

    public m(TextureView textureView) {
        this.f436897c = 0;
        this.f436898d = 0;
        this.f436895a = textureView;
        this.f436897c = textureView.getWidth();
        this.f436898d = textureView.getHeight();
        this.f436896b = new Handler(textureView.getContext().getMainLooper());
    }

    public final void a() {
        try {
            l lVar = new l(this);
            if (Looper.getMainLooper() == Looper.myLooper()) {
                lVar.run();
            } else {
                this.f436896b.post(lVar);
            }
        } catch (Exception e16) {
            m2.e("CustomTextureViewWrapper", "adjust video size failed.", e16);
        }
    }

    public void b(int i16) {
        try {
            this.f436896b.post(new j(this, i16));
        } catch (Exception e16) {
            m2.e("CustomTextureViewWrapper", "set render mode failed", e16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033 A[PHI: r8
  0x0033: PHI (r8v11 float) = (r8v7 float), (r8v17 float) binds: [B:35:0x005a, B:18:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035 A[PHI: r2
  0x0035: PHI (r2v7 float) = (r2v3 float), (r2v6 float), (r2v10 float) binds: [B:38:0x0069, B:35:0x005a, B:18:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r8) {
        /*
            r7 = this;
            r7.f436903i = r8
            android.view.TextureView r0 = r7.f436895a
            if (r0 == 0) goto L82
            r1 = 1
            r2 = 90
            r3 = 270(0x10e, float:3.78E-43)
            r4 = 180(0xb4, float:2.52E-43)
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r8 != r1) goto L38
            int r8 = r7.f436904j
            if (r8 == 0) goto L6e
            if (r8 != r4) goto L18
            goto L6e
        L18:
            if (r8 == r3) goto L1c
            if (r8 != r2) goto L6e
        L1c:
            int r8 = r7.f436901g
            if (r8 == 0) goto L37
            int r1 = r7.f436902h
            if (r1 != 0) goto L25
            goto L37
        L25:
            int r2 = r7.f436898d
            float r2 = (float) r2
            float r8 = (float) r8
            float r2 = r2 / r8
            int r8 = r7.f436897c
            float r8 = (float) r8
            float r1 = (float) r1
            float r8 = r8 / r1
            int r1 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r1 <= 0) goto L35
        L33:
            r5 = r8
            goto L6e
        L35:
            r5 = r2
            goto L6e
        L37:
            return
        L38:
            if (r8 != 0) goto L6e
            int r8 = r7.f436901g
            if (r8 == 0) goto L6d
            int r1 = r7.f436902h
            if (r1 != 0) goto L43
            goto L6d
        L43:
            int r6 = r7.f436904j
            if (r6 == 0) goto L5d
            if (r6 != r4) goto L4a
            goto L5d
        L4a:
            if (r6 == r3) goto L4e
            if (r6 != r2) goto L6e
        L4e:
            int r2 = r7.f436898d
            float r2 = (float) r2
            float r8 = (float) r8
            float r2 = r2 / r8
            int r8 = r7.f436897c
            float r8 = (float) r8
            float r1 = (float) r1
            float r8 = r8 / r1
            int r1 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r1 >= 0) goto L35
            goto L33
        L5d:
            int r2 = r7.f436898d
            float r2 = (float) r2
            float r1 = (float) r1
            float r2 = r2 / r1
            int r1 = r7.f436897c
            float r1 = (float) r1
            float r8 = (float) r8
            float r1 = r1 / r8
            int r8 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r8 >= 0) goto L35
            r5 = r1
            goto L6e
        L6d:
            return
        L6e:
            float r8 = r7.f436905k
            r1 = 0
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 >= 0) goto L76
            float r5 = -r5
        L76:
            r0.setScaleX(r5)
            float r8 = java.lang.Math.abs(r5)
            r0.setScaleY(r8)
            r7.f436905k = r5
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yh0.m.c(int):void");
    }

    public void d(int i16) {
        try {
            this.f436896b.post(new k(this, i16));
        } catch (Exception e16) {
            m2.e("CustomTextureViewWrapper", "set render rotation failed.", e16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(int r6) {
        /*
            r5 = this;
            int r6 = r6 % 360
            r5.f436904j = r6
            android.view.TextureView r0 = r5.f436895a
            if (r0 == 0) goto L86
            r1 = 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L4b
            r3 = 180(0xb4, float:2.52E-43)
            if (r6 != r3) goto L12
            goto L4b
        L12:
            r3 = 270(0x10e, float:3.78E-43)
            if (r6 == r3) goto L1a
            r3 = 90
            if (r6 != r3) goto L72
        L1a:
            int r3 = r5.f436901g
            if (r3 == 0) goto L4a
            int r3 = r5.f436902h
            if (r3 != 0) goto L23
            goto L4a
        L23:
            int r6 = 360 - r6
            float r6 = (float) r6
            r0.setRotation(r6)
            int r6 = r5.f436898d
            float r6 = (float) r6
            int r3 = r5.f436901g
            float r3 = (float) r3
            float r6 = r6 / r3
            int r3 = r5.f436897c
            float r3 = (float) r3
            int r4 = r5.f436902h
            float r4 = (float) r4
            float r3 = r3 / r4
            int r4 = r5.f436903i
            if (r4 != r1) goto L43
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 <= 0) goto L41
        L3f:
            r2 = r3
            goto L72
        L41:
            r2 = r6
            goto L72
        L43:
            if (r4 != 0) goto L72
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 >= 0) goto L41
            goto L3f
        L4a:
            return
        L4b:
            int r6 = 360 - r6
            float r6 = (float) r6
            r0.setRotation(r6)
            int r6 = r5.f436903i
            if (r6 != r1) goto L56
            goto L72
        L56:
            if (r6 != 0) goto L72
            int r6 = r5.f436901g
            if (r6 == 0) goto L71
            int r1 = r5.f436902h
            if (r1 != 0) goto L61
            goto L71
        L61:
            int r2 = r5.f436898d
            float r2 = (float) r2
            float r1 = (float) r1
            float r2 = r2 / r1
            int r1 = r5.f436897c
            float r1 = (float) r1
            float r6 = (float) r6
            float r1 = r1 / r6
            int r6 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r6 >= 0) goto L72
            r2 = r1
            goto L72
        L71:
            return
        L72:
            float r6 = r5.f436905k
            r1 = 0
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 >= 0) goto L7a
            float r2 = -r2
        L7a:
            r0.setScaleX(r2)
            float r6 = java.lang.Math.abs(r2)
            r0.setScaleY(r6)
            r5.f436905k = r2
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yh0.m.e(int):void");
    }

    public void f(int i16, int i17) {
        m2.s("CustomTextureViewWrapper", "vrender: set video size:" + i16 + "," + i17, null);
        this.f436899e = i16;
        this.f436900f = i17;
        a();
    }

    public void g(int i16, int i17) {
        m2.s("CustomTextureViewWrapper", "vrender: set view size:" + i16 + "," + i17, null);
        this.f436897c = i16;
        this.f436898d = i17;
        a();
    }
}
