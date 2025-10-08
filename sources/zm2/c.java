package zm2;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLException;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f446293d;

    public c(f fVar) {
        this.f446293d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f446293d;
        h hVar = fVar.f446306g;
        if (hVar != null) {
            hVar.f446321f.release();
            hVar.f446320e.release();
        }
        int i16 = fVar.f446305f;
        if (i16 != 0) {
            GLES20.glDeleteTextures(1, new int[i16], 0);
            fVar.f446305f = 0;
        }
        if (!o.b(fVar.f446302c, EGL14.eglGetCurrentContext())) {
            vc5.g.d("FinderGLRender", "detachCurrent return for eglContext:" + fVar.f446302c + " current:" + EGL14.eglGetCurrentContext());
        } else if (o.b(fVar.f446304e, EGL14.EGL_NO_SURFACE)) {
            vc5.g.d("FinderGLRender", "detachCurrent return for eglSurface");
        } else {
            EGLDisplay eGLDisplay = fVar.f446303d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
                throw new GLException(EGL14.eglGetError(), "eglDetachCurrent failed: 0x" + Integer.toHexString(EGL14.eglGetError()));
            }
        }
        if (!o.b(fVar.f446304e, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(fVar.f446303d, fVar.f446304e);
            EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
            o.f(EGL_NO_SURFACE, "EGL_NO_SURFACE");
            fVar.f446304e = EGL_NO_SURFACE;
        }
        if (!o.b(fVar.f446302c, EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext(fVar.f446303d, fVar.f446302c);
        }
        EGL14.eglReleaseThread();
        EGL14.eglTerminate(fVar.f446303d);
    }
}
