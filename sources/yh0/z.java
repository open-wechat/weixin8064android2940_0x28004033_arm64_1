package yh0;

import android.content.Context;
import android.opengl.EGLContext;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes13.dex */
public final class z extends s implements p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f436911d = "Finder.OptSVCustomRender_" + hashCode();
    }

    @Override // yh0.s, yh0.o
    public void P3(int i16) {
        this.A = i16;
        ai0.b bVar = this.f436916i;
        if (bVar != null) {
            ((ai0.a) bVar).f3625e = i16;
        }
        this.f436912e = i16 == 2;
    }

    @Override // yh0.s
    public boolean a(b bVar, Object obj) {
        return false;
    }

    @Override // yh0.s, yh0.o
    public void f(boolean z16) {
        m2.j(this.f436911d, "pause: ", null);
        g(z16);
    }

    @Override // yh0.p
    public EGLContext getEGLContext() {
        b bVar = this.f436922r;
        if (bVar != null) {
            return bVar.E;
        }
        return null;
    }

    @Override // yh0.s
    public void h(b bVar, Surface surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        if (bVar != null) {
            try {
                bVar.i(surface);
            } catch (Exception e16) {
                m2.n(this.f436911d, e16, "CustomGLRenderImp eglSetupSurface failed!", new Object[0]);
            }
        }
    }

    @Override // yh0.s
    public void i(TXLivePlayer.TXLiteAVTexture tXLiteAVTexture) {
        b bVar = this.f436922r;
        boolean z16 = false;
        if (bVar != null && bVar.f436857w) {
            z16 = true;
        }
        if (!z16) {
            String str = this.f436911d;
            StringBuilder sb6 = new StringBuilder("renderInternal: render error, has not init, isIsEGLInit=");
            b bVar2 = this.f436922r;
            sb6.append(bVar2 != null ? Boolean.valueOf(bVar2.f436857w) : null);
            m2.s(str, sb6.toString(), null);
            return;
        }
        if (bVar.E != null) {
            super.i(tXLiteAVTexture);
            return;
        }
        String str2 = this.f436911d;
        StringBuilder sb7 = new StringBuilder("renderInternal: render error, egl context is null, mCustomGLRenderImp.eglContext14=");
        sb7.append(this.f436922r.E);
        sb7.append(", txLiteAVTexture?.eglContext=");
        sb7.append(tXLiteAVTexture != null ? tXLiteAVTexture.eglContext : null);
        m2.s(str2, sb7.toString(), null);
    }

    @Override // yh0.p
    public void i2(di5.a afterInit) {
        kotlin.jvm.internal.o.g(afterInit, "afterInit");
        d();
        y yVar = new y(this, afterInit);
        q qVar = this.f436915h;
        if (qVar == null) {
            m2.e(this.f436911d, "queue: gl handler is null", null);
        } else {
            qVar.post(yVar);
        }
    }

    @Override // yh0.p
    public void release() {
        q qVar;
        m2.j(this.f436911d, "release: ", null);
        synchronized (this) {
            b bVar = this.f436922r;
            if (bVar != null && (qVar = this.f436915h) != null) {
                qVar.obtainMessage(3, bVar).sendToTarget();
            }
        }
        k();
    }

    @Override // yh0.s, yh0.o
    public void startPlay() {
        m2.j(this.f436911d, "startPlay: ", null);
        e();
    }

    @Override // yh0.s, yh0.o
    public void stopPlay(boolean z16) {
        m2.j(this.f436911d, "stopPlay: ", null);
        g(z16);
    }
}
