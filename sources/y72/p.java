package y72;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class p implements TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final String f432764d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f432765e;

    public p(String source, boolean z16) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f432764d = source;
        this.f432765e = z16;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("FluentSwitchTextureView", this.f432764d + " onSurfaceTextureAvailable surface:" + surface, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("FluentSwitchTextureView", this.f432764d + " onSurfaceTextureDestroyed surface:" + surface, null);
        return this.f432765e;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        m2.j("FluentSwitchTextureView", this.f432764d + " onSurfaceTextureSizeChanged surface:" + surface, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
