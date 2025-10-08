package yh0;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.ui.TXCloudVideoView;

/* loaded from: classes13.dex */
public interface o extends n3 {
    void C(TXCloudVideoView tXCloudVideoView, c0 c0Var);

    void D2(sm0.a aVar);

    TXCloudVideoView G0();

    void J1(RectF rectF);

    void K1(SurfaceTexture surfaceTexture);

    void P3(int i16);

    a V8();

    void X8(RectF[] rectFArr);

    void f(boolean z16);

    Bitmap h8(Bitmap.Config config);

    void l(int i16, int i17);

    void n(Surface surface, int i16, int i17);

    void q(TXCloudVideoView tXCloudVideoView, int i16, int i17);

    void r7(RectF rectF);

    void s(boolean z16);

    void s0(boolean z16);

    SurfaceTexture s5();

    void setPlayListener(ITXLivePlayListener iTXLivePlayListener);

    void setRenderMode(int i16);

    void setRenderRotation(int i16);

    void startPlay();

    void stopPlay(boolean z16);

    void w7(SurfaceTexture surfaceTexture, int i16, int i17);
}
