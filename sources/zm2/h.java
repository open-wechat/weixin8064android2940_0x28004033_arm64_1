package zm2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class h implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d */
    public final f f446319d;

    /* renamed from: e */
    public final SurfaceTexture f446320e;

    /* renamed from: f */
    public final Surface f446321f;

    public h(f render, int i16) {
        o.g(render, "render");
        this.f446319d = render;
        SurfaceTexture surfaceTexture = new SurfaceTexture(i16);
        this.f446320e = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f446321f = new Surface(surfaceTexture);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        o.g(surfaceTexture, "surfaceTexture");
        surfaceTexture.updateTexImage();
        this.f446319d.a();
    }
}
