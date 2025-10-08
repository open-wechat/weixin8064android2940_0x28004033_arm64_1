package z63;

import com.tencent.mm.plugin.mmsight.ui.cameraglview.MMSightCameraGLSurfaceView;
import v63.o;

/* loaded from: classes13.dex */
public class a implements o {

    /* renamed from: d */
    public final /* synthetic */ b f442060d;

    public a(b bVar) {
        this.f442060d = bVar;
    }

    @Override // v63.o
    public boolean a(byte[] bArr) {
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = this.f442060d.f442062b;
        if (mMSightCameraGLSurfaceView == null) {
            return false;
        }
        if (bArr == null) {
            mMSightCameraGLSurfaceView.getClass();
            return false;
        }
        c cVar = mMSightCameraGLSurfaceView.f140505d;
        if (cVar == null || cVar.f442068c) {
            return false;
        }
        cVar.a(bArr, mMSightCameraGLSurfaceView.f140506e, mMSightCameraGLSurfaceView.f140507f, mMSightCameraGLSurfaceView.f140508g, false);
        mMSightCameraGLSurfaceView.requestRender();
        return false;
    }
}
