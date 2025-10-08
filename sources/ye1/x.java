package ye1;

import android.opengl.GLES20;
import bv4.n0;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.google.android.gms.gcm.Task;
import java.util.ArrayList;
import lc0.a0;
import wm4.k4;

/* loaded from: classes13.dex */
public class x implements ff.t {

    /* renamed from: b, reason: collision with root package name */
    public lc0.y f435091b = null;

    /* renamed from: c, reason: collision with root package name */
    public boolean f435092c = false;

    /* renamed from: d, reason: collision with root package name */
    public float f435093d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public float f435094e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public float f435095f = 0.0f;

    /* renamed from: g, reason: collision with root package name */
    public float f435096g = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    public String f435097h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f435098i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f435099j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f435100k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f435101l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f435102m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f435103n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f435104o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f435105p = 0;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f435106q = new int[1];

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f435107r = new ArrayList();

    @Override // ff.t
    public void a(ff.s sVar, String str) {
        d(new t(this, str, sVar));
    }

    @Override // ff.t
    public void b(ff.r rVar, String str) {
        d(new v(this, rVar, str));
    }

    public final void c() {
        this.f435091b = ((kc0.k) ((a0) n0.c(a0.class))).aa(1, lc0.u.f297416n, null, false);
        int[] iArr = this.f435106q;
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, Task.EXTRAS_LIMIT_BYTES, 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindTexture(3553, 0);
        ((k4) ((lc0.z) this.f435091b)).F.f60017d = 2;
        this.f435092c = true;
    }

    @Override // ff.t
    public void clearFilters() {
        j("", 0.0f);
    }

    public final void d(Runnable runnable) {
        if (runnable == null) {
            throw new IllegalArgumentException("runnable must not be null");
        }
        synchronized (this) {
            this.f435107r.add(runnable);
        }
    }

    @Override // ff.t
    public void f() {
        d(new w(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005 A[PHI: r0
  0x0005: PHI (r0v5 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0003, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // ff.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(ff.q r3, float r4) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
        L5:
            r4 = r0
            goto Le
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            goto L5
        Le:
            r0 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 * r4
            int r0 = (int) r0
            ye1.r r1 = new ye1.r
            r1.<init>(r2, r3, r0, r4)
            r2.d(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ye1.x.h(ff.q, float):void");
    }

    @Override // ff.t
    public boolean isEnabled() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005 A[PHI: r0
  0x0005: PHI (r0v9 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0003, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // ff.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(java.lang.String r10, float r11) {
        /*
            r9 = this;
            r0 = 0
            int r1 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
        L5:
            r11 = r0
            goto Le
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            goto L5
        Le:
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L4f
            com.tencent.mm.vfs.z7 r0 = com.tencent.mm.vfs.z7.a(r10)     // Catch: java.lang.Exception -> L4e
            r1 = 0
            java.lang.String r2 = r0.f199965f
            if (r2 == 0) goto L36
            java.lang.String r6 = com.tencent.mm.vfs.e8.k(r2, r1, r1)     // Catch: java.lang.Exception -> L4e
            boolean r2 = r2.equals(r6)     // Catch: java.lang.Exception -> L4e
            if (r2 != 0) goto L36
            com.tencent.mm.vfs.z7 r2 = new com.tencent.mm.vfs.z7     // Catch: java.lang.Exception -> L4e
            java.lang.String r4 = r0.f199963d     // Catch: java.lang.Exception -> L4e
            java.lang.String r5 = r0.f199964e     // Catch: java.lang.Exception -> L4e
            java.lang.String r7 = r0.f199966g     // Catch: java.lang.Exception -> L4e
            java.lang.String r8 = r0.f199967h     // Catch: java.lang.Exception -> L4e
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L4e
            r0 = r2
        L36:
            com.tencent.mm.vfs.b3 r2 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Exception -> L4e
            r3 = 0
            com.tencent.mm.vfs.z2 r0 = r2.o(r0, r3)     // Catch: java.lang.Exception -> L4e
            boolean r2 = r0.a()     // Catch: java.lang.Exception -> L4e
            if (r2 != 0) goto L44
            goto L4c
        L44:
            com.tencent.mm.vfs.q2 r1 = r0.f199952a     // Catch: java.lang.Exception -> L4e
            java.lang.String r0 = r0.f199953b     // Catch: java.lang.Exception -> L4e
            boolean r1 = r1.B(r0)     // Catch: java.lang.Exception -> L4e
        L4c:
            if (r1 != 0) goto L4f
        L4e:
            return
        L4f:
            ye1.s r0 = new ye1.s
            r0.<init>(r9, r10, r11)
            r9.d(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ye1.x.j(java.lang.String, float):void");
    }

    @Override // ff.t
    public void k() {
        d(new u(this));
    }

    @Override // com.tencent.rtmp.TXLivePusher.VideoCustomProcessListener
    public void onDetectFacePoints(float[] fArr) {
    }

    @Override // com.tencent.rtmp.TXLivePusher.VideoCustomProcessListener
    public int onTextureCustomProcess(int i16, int i17, int i18) {
        synchronized (this) {
            if (!this.f435092c) {
                c();
            }
            while (!this.f435107r.isEmpty()) {
                ((Runnable) this.f435107r.remove(0)).run();
            }
            if (!((this.f435093d == 0.0f && this.f435094e == 0.0f && this.f435095f == 0.0f && this.f435096g == 0.0f && this.f435097h.isEmpty() && this.f435098i == 0 && this.f435099j == 0 && this.f435100k == 0 && this.f435101l == 0 && this.f435102m == 0 && this.f435103n == 0 && this.f435104o == 0 && this.f435105p == 0) ? false : true)) {
                return i16;
            }
            GLES20.glBindTexture(3553, this.f435106q[0]);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, i17, i18, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            ((k4) this.f435091b).K(i17, i18);
            ((k4) this.f435091b).q(i16, false, 0, false);
            ((k4) this.f435091b).x(i16, this.f435106q[0], 0L, 0, false, true, false);
            return this.f435106q[0];
        }
    }

    @Override // com.tencent.rtmp.TXLivePusher.VideoCustomProcessListener
    public void onTextureDestoryed() {
        synchronized (this) {
            if (this.f435092c) {
                ((k4) this.f435091b).o();
                GLES20.glDeleteTextures(1, this.f435106q, 0);
                this.f435092c = false;
            }
        }
    }
}
