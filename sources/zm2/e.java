package zm2;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLException;
import android.view.Surface;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f446295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f446296e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Surface f446297f;

    public e(f fVar, di5.a aVar, Surface surface) {
        this.f446295d = fVar;
        this.f446296e = aVar;
        this.f446297f = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f446295d;
        fVar.f446309j = this.f446296e;
        if (!o.b(fVar.f446304e, EGL14.EGL_NO_SURFACE)) {
            EGLDisplay eGLDisplay = fVar.f446303d;
            EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
            o.f(EGL_NO_SURFACE, "EGL_NO_SURFACE");
            EGLSurface EGL_NO_SURFACE2 = EGL14.EGL_NO_SURFACE;
            o.f(EGL_NO_SURFACE2, "EGL_NO_SURFACE");
            fVar.b(eGLDisplay, EGL_NO_SURFACE, EGL_NO_SURFACE2, fVar.f446302c);
            EGL14.eglDestroySurface(fVar.f446303d, fVar.f446304e);
        }
        int[] iArr = {12344};
        EGLDisplay eGLDisplay2 = fVar.f446303d;
        o.d(eGLDisplay2);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(eGLDisplay2, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new RuntimeException("Unable to find suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        o.d(eGLConfig);
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay2, eGLConfig, this.f446297f, iArr, 0);
        if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
            throw new GLException(EGL14.eglGetError(), "Failed to create window surface: 0x" + Integer.toHexString(EGL14.eglGetError()));
        }
        o.d(eGLSurfaceEglCreateWindowSurface);
        fVar.f446304e = eGLSurfaceEglCreateWindowSurface;
        EGLDisplay eGLDisplay3 = fVar.f446303d;
        EGLSurface eGLSurface = fVar.f446304e;
        fVar.b(eGLDisplay3, eGLSurface, eGLSurface, fVar.f446302c);
        if (fVar.f446308i) {
            fVar.a();
        }
    }
}
