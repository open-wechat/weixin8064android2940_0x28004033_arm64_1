package ym0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class h extends CameraCaptureSession.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f437769a;

    public h(j jVar) {
        this.f437769a = jVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession session) {
        o.g(session, "session");
        super.onClosed(session);
        j jVar = this.f437769a;
        m2.j(jVar.f437773y, "session on close", null);
        jVar.K = true;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigureFailed(CameraCaptureSession session) {
        o.g(session, "session");
        m2.j(this.f437769a.f437773y, "configure failed ", null);
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenFailed", null);
        g0.INSTANCE.B(985L, 5L, 1L);
        m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2OpenFailed", null);
        g0.INSTANCE.B(1099L, 2L, 1L);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession session) throws CameraAccessException {
        o.g(session, "session");
        j jVar = this.f437769a;
        m2.j(jVar.f437773y, "session on onConfigured", null);
        if (jVar.D == null) {
            return;
        }
        jVar.K = false;
        jVar.F = session;
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markCameraOpenSuccess", null);
        g0 g0Var = g0.INSTANCE;
        g0Var.B(985L, 4L, 1L);
        m2.j("MicroMsg.Camera2ProcessIDKeyStat", "markCamera2OpenSuccess", null);
        g0Var.B(1099L, 1L, 1L);
        try {
            CaptureRequest.Builder builder = jVar.E;
            o.d(builder);
            CaptureRequest captureRequestBuild = builder.build();
            o.f(captureRequestBuild, "build(...)");
            jVar.G = captureRequestBuild;
            CameraCaptureSession cameraCaptureSession = jVar.F;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.setRepeatingRequest(captureRequestBuild, jVar.T, jVar.f393503e.f424783d);
            }
        } catch (CameraAccessException unused) {
        }
    }
}
