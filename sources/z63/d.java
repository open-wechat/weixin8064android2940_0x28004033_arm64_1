package z63;

import android.opengl.GLSurfaceView;
import com.tencent.mm.plugin.mmsight.ui.cameraglview.MMSightCameraGLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes13.dex */
public class d implements GLSurfaceView.EGLConfigChooser {

    /* renamed from: a */
    public final int[] f442089a = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

    /* renamed from: b */
    public final int[] f442090b = new int[1];

    public d(MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView, int i16, int i17, int i18, int i19, int i26, int i27) {
    }

    public final int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i16, int i17) {
        int[] iArr = this.f442090b;
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i16, iArr) ? iArr[0] : i17;
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplay, this.f442089a, null, 0, iArr);
        int i16 = iArr[0];
        if (i16 <= 0) {
            throw new IllegalArgumentException("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i16];
        egl10.eglChooseConfig(eGLDisplay, this.f442089a, eGLConfigArr, i16, iArr);
        Object[] objArr = null;
        m2.j("GLConfigChooser", String.format("%d configurations", Integer.valueOf(i16)), null);
        int i17 = 0;
        while (i17 < i16) {
            m2.j("GLConfigChooser", String.format("Configuration %d:\n", Integer.valueOf(i17)), objArr);
            EGLConfig eGLConfig = eGLConfigArr[i17];
            int[] iArr2 = {12320, 12321, 12322, 12323, 12324, 12325, 12326, 12327, 12328, 12329, 12330, 12331, 12332, 12333, 12334, 12335, 12336, 12337, 12338, 12339, 12340, 12343, 12342, 12341, 12345, 12346, 12347, 12348, 12349, 12350, 12351, 12352, 12354};
            String[] strArr = {"EGL_BUFFER_SIZE", "EGL_ALPHA_SIZE", "EGL_BLUE_SIZE", "EGL_GREEN_SIZE", "EGL_RED_SIZE", "EGL_DEPTH_SIZE", "EGL_STENCIL_SIZE", "EGL_CONFIG_CAVEAT", "EGL_CONFIG_ID", "EGL_LEVEL", "EGL_MAX_PBUFFER_HEIGHT", "EGL_MAX_PBUFFER_PIXELS", "EGL_MAX_PBUFFER_WIDTH", "EGL_NATIVE_RENDERABLE", "EGL_NATIVE_VISUAL_ID", "EGL_NATIVE_VISUAL_TYPE", "EGL_PRESERVED_RESOURCES", "EGL_SAMPLES", "EGL_SAMPLE_BUFFERS", "EGL_SURFACE_TYPE", "EGL_TRANSPARENT_TYPE", "EGL_TRANSPARENT_RED_VALUE", "EGL_TRANSPARENT_GREEN_VALUE", "EGL_TRANSPARENT_BLUE_VALUE", "EGL_BIND_TO_TEXTURE_RGB", "EGL_BIND_TO_TEXTURE_RGBA", "EGL_MIN_SWAP_INTERVAL", "EGL_MAX_SWAP_INTERVAL", "EGL_LUMINANCE_SIZE", "EGL_ALPHA_MASK_SIZE", "EGL_COLOR_BUFFER_TYPE", "EGL_RENDERABLE_TYPE", "EGL_CONFORMANT"};
            int[] iArr3 = new int[1];
            for (int i18 = 0; i18 < 33; i18++) {
                int i19 = iArr2[i18];
                String str = strArr[i18];
                egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i19, iArr3);
            }
            i17++;
            objArr = null;
        }
        for (int i26 = 0; i26 < i16; i26++) {
            EGLConfig eGLConfig2 = eGLConfigArr[i26];
            int iA = a(egl10, eGLDisplay, eGLConfig2, 12325, 0);
            int iA2 = a(egl10, eGLDisplay, eGLConfig2, 12326, 0);
            if (iA >= 0 && iA2 >= 0) {
                int iA3 = a(egl10, eGLDisplay, eGLConfig2, 12324, 0);
                int iA4 = a(egl10, eGLDisplay, eGLConfig2, 12323, 0);
                int iA5 = a(egl10, eGLDisplay, eGLConfig2, 12322, 0);
                int iA6 = a(egl10, eGLDisplay, eGLConfig2, 12321, 0);
                if (iA3 == 5 && iA4 == 6 && iA5 == 5 && iA6 == 0) {
                    return eGLConfig2;
                }
            }
        }
        return null;
    }
}
