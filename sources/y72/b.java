package y72;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import xh0.t;
import xh0.w;

/* loaded from: classes9.dex */
public final class b implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ d f432715d;

    /* renamed from: e */
    public final /* synthetic */ w f432716e;

    /* renamed from: f */
    public final /* synthetic */ LiveVideoView f432717f;

    public b(d dVar, w wVar, LiveVideoView liveVideoView) {
        this.f432715d = dVar;
        this.f432716e = wVar;
        this.f432717f = liveVideoView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        sb5.d dVar;
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f432715d.getClass();
        m2.j("FinderFluentShopWindowDirector", "switchInLiveRoom switch view success. #1", null);
        w wVar = this.f432716e;
        if (wVar != null) {
            wVar.q(this.f432717f, i16, i17);
        }
        if (wVar == null || (dVar = ((t) wVar).f423677f) == null) {
            return;
        }
        dVar.f354646h = null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
