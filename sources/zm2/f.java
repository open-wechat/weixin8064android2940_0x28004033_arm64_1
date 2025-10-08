package zm2;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.os.Handler;
import android.os.HandlerThread;
import java.nio.Buffer;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.o;
import wd5.i;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: q, reason: collision with root package name */
    public static final b f446298q = new b(null);

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f446299r = {12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344};

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f446300a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f446301b;

    /* renamed from: c, reason: collision with root package name */
    public EGLContext f446302c;

    /* renamed from: d, reason: collision with root package name */
    public EGLDisplay f446303d;

    /* renamed from: e, reason: collision with root package name */
    public EGLSurface f446304e;

    /* renamed from: f, reason: collision with root package name */
    public int f446305f;

    /* renamed from: g, reason: collision with root package name */
    public h f446306g;

    /* renamed from: h, reason: collision with root package name */
    public final CountDownLatch f446307h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f446308i;

    /* renamed from: j, reason: collision with root package name */
    public di5.a f446309j;

    /* renamed from: k, reason: collision with root package name */
    public g f446310k;

    /* renamed from: l, reason: collision with root package name */
    public int f446311l;

    /* renamed from: m, reason: collision with root package name */
    public int f446312m;

    /* renamed from: n, reason: collision with root package name */
    public int f446313n;

    /* renamed from: o, reason: collision with root package name */
    public final String f446314o;

    /* renamed from: p, reason: collision with root package name */
    public final String f446315p;

    public f() {
        int i16 = i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("TP-ProcessSurface-RenderThread", 0);
        this.f446300a = handlerThreadA;
        EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
        o.f(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
        this.f446302c = EGL_NO_CONTEXT;
        EGLDisplay EGL_NO_DISPLAY = EGL14.EGL_NO_DISPLAY;
        o.f(EGL_NO_DISPLAY, "EGL_NO_DISPLAY");
        this.f446303d = EGL_NO_DISPLAY;
        EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
        o.f(EGL_NO_SURFACE, "EGL_NO_SURFACE");
        this.f446304e = EGL_NO_SURFACE;
        this.f446307h = new CountDownLatch(1);
        this.f446314o = "vPosition";
        this.f446315p = "vTexCoord";
        handlerThreadA.start();
        this.f446301b = new Handler(handlerThreadA.getLooper());
    }

    public final void a() {
        EGLDisplay eGLDisplay = this.f446303d;
        EGLSurface eGLSurface = this.f446304e;
        b(eGLDisplay, eGLSurface, eGLSurface, this.f446302c);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f446305f);
        g gVar = this.f446310k;
        b bVar = f446298q;
        if (gVar == null) {
            g gVar2 = new g();
            gVar2.c();
            int i16 = gVar2.f446318a;
            if (i16 == -1) {
                throw new RuntimeException("The program has been released");
            }
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(i16, "sTexture");
            if (iGlGetUniformLocation < 0) {
                throw new RuntimeException("Could not locate uniform 'sTexture' in program");
            }
            this.f446313n = iGlGetUniformLocation;
            this.f446311l = gVar2.b(this.f446314o);
            this.f446312m = gVar2.b(this.f446315p);
            bVar.a("Create shader");
            this.f446310k = gVar2;
        }
        g gVar3 = this.f446310k;
        if (gVar3 != null) {
            gVar3.c();
            GLES20.glEnableVertexAttribArray(this.f446311l);
            GLES20.glVertexAttribPointer(this.f446311l, 2, 5126, false, 0, (Buffer) g.f446316b);
            GLES20.glEnableVertexAttribArray(this.f446312m);
            GLES20.glVertexAttribPointer(this.f446312m, 2, 5126, false, 0, (Buffer) g.f446317c);
            GLES20.glUniform1i(this.f446313n, 0);
            bVar.a("Prepare shader");
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.f446303d, this.f446304e, 12375, iArr, 0);
        int i17 = iArr[0];
        int[] iArr2 = new int[1];
        EGL14.eglQuerySurface(this.f446303d, this.f446304e, 12374, iArr2, 0);
        GLES20.glViewport(0, 0, i17, iArr2[0]);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(36197, 0);
        GLES20.glDisableVertexAttribArray(this.f446311l);
        GLES20.glDisableVertexAttribArray(this.f446312m);
        EGL14.eglSwapBuffers(this.f446303d, this.f446304e);
        di5.a aVar = this.f446309j;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f446309j = null;
        this.f446308i = true;
    }

    public final void b(EGLDisplay eGLDisplay, EGLSurface eGLSurface, EGLSurface eGLSurface2, EGLContext eGLContext) {
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface2, eGLContext)) {
            return;
        }
        throw new GLException(EGL14.eglGetError(), "eglMakeCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
    }

    public final void c() {
        this.f446301b.post(new c(this));
        this.f446300a.quitSafely();
    }

    public final void d() {
        this.f446301b.post(new d(this));
    }
}
