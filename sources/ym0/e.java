package ym0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f437766a;

    public e(j jVar) {
        this.f437766a = jVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) throws NoSuchMethodException, SecurityException {
        o.g(session, "session");
        o.g(request, "request");
        o.g(result, "result");
        c cVar = c.f437746a;
        CaptureRequest.Builder builder = this.f437766a.E;
        o.d(builder);
        cVar.e(builder);
    }
}
