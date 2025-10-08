package ym0;

import android.hardware.camera2.CameraDevice;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f437767a;

    public f(j jVar) {
        this.f437767a = jVar;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onDisconnected(CameraDevice camera) {
        o.g(camera, "camera");
        j jVar = this.f437767a;
        jVar.B.release();
        camera.close();
        jVar.D = null;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onError(CameraDevice camera, int i16) {
        o.g(camera, "camera");
        onDisconnected(camera);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public void onOpened(CameraDevice camera) {
        o.g(camera, "camera");
        j jVar = this.f437767a;
        jVar.B.release();
        jVar.D = camera;
    }
}
