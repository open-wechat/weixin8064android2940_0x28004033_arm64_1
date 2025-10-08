package ym0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f437768a;

    public g(j jVar) {
        this.f437768a = jVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01af A[EDGE_INSN: B:204:0x01af->B:121:0x01af BREAK  A[LOOP:0: B:98:0x0173->B:207:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[LOOP:0: B:98:0x0173->B:207:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0209 A[EDGE_INSN: B:209:0x0209->B:149:0x0209 BREAK  A[LOOP:1: B:133:0x01db->B:212:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[LOOP:1: B:133:0x01db->B:212:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.hardware.camera2.CaptureResult r12) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ym0.g.a(android.hardware.camera2.CaptureResult):void");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession session, CaptureRequest request, TotalCaptureResult result) throws CameraAccessException {
        o.g(session, "session");
        o.g(request, "request");
        o.g(result, "result");
        a(result);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession session, CaptureRequest request, CaptureResult partialResult) throws CameraAccessException {
        o.g(session, "session");
        o.g(request, "request");
        o.g(partialResult, "partialResult");
        a(partialResult);
    }
}
