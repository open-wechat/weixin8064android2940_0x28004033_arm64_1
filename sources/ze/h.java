package ze;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.XWebExtendPluginClient;

/* loaded from: classes8.dex */
public class h extends XWebExtendPluginClient implements d {

    /* renamed from: a, reason: collision with root package name */
    public nf.c f444403a;

    @Override // com.tencent.xweb.XWebExtendPluginClient
    public void onPluginDestroy(String str, int i16) {
        super.onPluginDestroy(str, i16);
        nf.c cVar = this.f444403a;
        if (cVar != null) {
            ((nf.a) cVar).f(str, i16);
        }
    }

    @Override // com.tencent.xweb.XWebExtendPluginClient
    public void onPluginReady(String str, int i16, SurfaceTexture surfaceTexture) {
        super.onPluginReady(str, i16, surfaceTexture);
        nf.c cVar = this.f444403a;
        if (cVar != null) {
            ((nf.a) cVar).g(str, i16, surfaceTexture);
        }
    }

    @Override // com.tencent.xweb.XWebExtendPluginClient
    public void onPluginReadyForGPUProcess(String str, int i16, Surface surface) {
        super.onPluginReadyForGPUProcess(str, i16, surface);
        nf.c cVar = this.f444403a;
        if (cVar != null) {
            nf.a aVar = (nf.a) cVar;
            aVar.getClass();
            String strD = i.d(str, i16);
            m2.j(aVar.b(), "onPluginReady, key:%s", strD);
            lf.b bVarC = aVar.c(str, i16, strD);
            if (bVarC == null) {
                m2.s(aVar.b(), "onPluginReady, key:%s, handler is null", strD);
            } else {
                m2.j(aVar.b(), "onPluginReady, key:%s, handler is ready", strD);
                bVarC.j(surface);
            }
        }
    }

    @Override // com.tencent.xweb.XWebExtendPluginClient
    public void onPluginScreenshotTaken(String str, int i16, Bitmap bitmap) {
        super.onPluginScreenshotTaken(str, i16, bitmap);
        nf.c cVar = this.f444403a;
        if (cVar != null) {
            nf.a aVar = (nf.a) cVar;
            aVar.getClass();
            String strD = i.d(str, i16);
            aVar.b();
            lf.b bVarC = aVar.c(str, i16, strD);
            if (bVarC == null) {
                m2.s(aVar.b(), "onPluginScreenshotTaken, key:%s, handler is null", strD);
            } else {
                bVarC.l(bitmap);
            }
        }
    }

    @Override // com.tencent.xweb.XWebExtendPluginClient
    public void onPluginTouch(String str, int i16, MotionEvent motionEvent) {
        super.onPluginTouch(str, i16, motionEvent);
        nf.c cVar = this.f444403a;
        if (cVar != null) {
            ((nf.a) cVar).h(str, i16, motionEvent);
        }
    }

    @Override // com.tencent.xweb.XWebExtendPluginClient, ze.d
    public void setPluginTextureScale(String str, int i16, float f16, float f17) {
        super.setPluginTextureScale(str, i16, f16, f17);
    }

    @Override // com.tencent.xweb.XWebExtendPluginClient, ze.d
    public void takePluginScreenshot(String str, int i16) {
        super.takePluginScreenshot(str, i16);
    }
}
