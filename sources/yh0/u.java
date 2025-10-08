package yh0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class u extends h implements p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f436868d = "OptCustomRender_" + hashCode();
    }

    @Override // yh0.h, yh0.o
    public void P3(int i16) {
        this.N = i16;
        this.f436869e = i16 == 2;
    }

    @Override // yh0.h
    public boolean a(b bVar, Object obj) {
        return false;
    }

    @Override // yh0.h, yh0.o
    public void f(boolean z16) {
        m2.j(this.f436868d, "pause: ", null);
        e(z16);
    }

    @Override // yh0.h
    public void g(b bVar, SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        try {
            Surface surface = this.f436878q;
            if (surface == null) {
                surface = new Surface(surfaceTexture);
            }
            this.f436879r = surface;
            if (bVar != null) {
                bVar.i(surface);
            }
        } catch (Exception e16) {
            m2.n(this.f436868d, e16, "CustomGLRenderImp eglSetupSurface failed!", new Object[0]);
        }
    }

    @Override // yh0.p
    public EGLContext getEGLContext() {
        b bVar = this.A;
        if (bVar != null) {
            return bVar.E;
        }
        return null;
    }

    @Override // yh0.h
    public void h(TXLivePlayer.TXLiteAVTexture tXLiteAVTexture) {
        b bVar = this.A;
        boolean z16 = false;
        if (bVar != null && bVar.f436857w) {
            z16 = true;
        }
        if (!z16) {
            String str = this.f436868d;
            StringBuilder sb6 = new StringBuilder("renderInternal: render error, has not init, isIsEGLInit=");
            b bVar2 = this.A;
            sb6.append(bVar2 != null ? Boolean.valueOf(bVar2.f436857w) : null);
            m2.s(str, sb6.toString(), null);
            return;
        }
        if (bVar.E != null) {
            super.h(tXLiteAVTexture);
            return;
        }
        String str2 = this.f436868d;
        StringBuilder sb7 = new StringBuilder("renderInternal: render error, egl context is null, mCustomGLRenderImp.eglContext14=");
        sb7.append(this.A.E);
        sb7.append(", txLiteAVTexture?.eglContext=");
        sb7.append(tXLiteAVTexture != null ? tXLiteAVTexture.eglContext : null);
        m2.s(str2, sb7.toString(), null);
    }

    @Override // yh0.p
    public void i2(di5.a afterInit) {
        kotlin.jvm.internal.o.g(afterInit, "afterInit");
        c();
        t tVar = new t(this, afterInit);
        g gVar = this.f436872h;
        if (gVar == null) {
            m2.e(this.f436868d, "queue: gl handler is null", null);
        } else {
            gVar.post(tVar);
        }
    }

    @Override // yh0.p
    public void release() {
        g gVar;
        m2.j(this.f436868d, "release: ", null);
        synchronized (this) {
            b bVar = this.A;
            if (bVar != null && (gVar = this.f436872h) != null) {
                gVar.obtainMessage(3, bVar).sendToTarget();
            }
        }
        i();
    }

    @Override // yh0.h, yh0.o
    public void startPlay() {
        m2.j(this.f436868d, "startPlay: ", null);
        d();
    }

    @Override // yh0.h, yh0.o
    public void stopPlay(boolean z16) {
        m2.j(this.f436868d, "stopPlay: ", null);
        e(z16);
    }
}
