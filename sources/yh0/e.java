package yh0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ h f436865d;

    public e(h hVar) {
        this.f436865d = hVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        h hVar = this.f436865d;
        m2.j(hVar.f436868d, "onSurfaceTextureAvailable " + hVar.f436880s + " " + hVar.f436881t, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        h hVar = this.f436865d;
        if (hVar.f436886y) {
            hVar.f436885x = surfaceTexture;
        } else {
            if (surfaceTexture == hVar.f436885x) {
                hVar.f436885x = null;
            }
            hVar.f436876o = null;
        }
        m2.j(hVar.f436868d, "onSurfaceTextureDestroyed", null);
        return hVar.f436885x == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        h hVar = this.f436865d;
        hVar.l(i16, i17);
        m2.j(hVar.f436868d, "onSurfaceTextureSizeChanged " + hVar.f436880s + " " + hVar.f436881t, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        m2.j(this.f436865d.f436868d, "onSurfaceTextureUpdated", null);
    }
}
