package z63;

import com.tencent.mm.plugin.mmsight.ui.cameraglview.MMSightCameraGLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import v63.o;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final o f442061a = new a(this);

    /* renamed from: b, reason: collision with root package name */
    public final MMSightCameraGLSurfaceView f442062b;

    public b(MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView) {
        this.f442062b = mMSightCameraGLSurfaceView;
    }

    public void a(byte[] bArr, boolean z16, int i16) {
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = this.f442062b;
        if (mMSightCameraGLSurfaceView != null) {
            if (bArr == null) {
                mMSightCameraGLSurfaceView.getClass();
                return;
            }
            c cVar = mMSightCameraGLSurfaceView.f140505d;
            if (cVar == null || cVar.f442068c) {
                return;
            }
            cVar.a(bArr, mMSightCameraGLSurfaceView.f140506e, mMSightCameraGLSurfaceView.f140507f, i16, z16);
            mMSightCameraGLSurfaceView.requestRender();
        }
    }

    public void b(int i16, int i17, int i18) {
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = this.f442062b;
        if (mMSightCameraGLSurfaceView != null) {
            int i19 = (i18 == 0 || i18 == 180) ? i16 : i17;
            if (i18 == 0 || i18 == 180) {
                i16 = i17;
            }
            mMSightCameraGLSurfaceView.getClass();
            m2.j("MicroMsg.MMSightCameraGLSurfaceView", "setFrameInfo, width: %s, height: %s, rotate: %s this: %s", Integer.valueOf(i19), Integer.valueOf(i16), Integer.valueOf(i18), mMSightCameraGLSurfaceView);
            mMSightCameraGLSurfaceView.f140506e = i19;
            mMSightCameraGLSurfaceView.f140507f = i16;
            mMSightCameraGLSurfaceView.f140508g = i18;
        }
    }
}
