package yl0;

import androidx.camera.core.impl.utils.futures.Futures;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutionException;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ma.a f437567d;

    public i(ma.a aVar) {
        this.f437567d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Futures.getDone(this.f437567d);
        } catch (Error e16) {
            m2.j("MicroMsg.Camera.CameraXImpl", "focusOn error:" + e16, null);
        } catch (RuntimeException e17) {
            m2.j("MicroMsg.Camera.CameraXImpl", "focusOn error:" + e17, null);
        } catch (ExecutionException e18) {
            m2.j("MicroMsg.Camera.CameraXImpl", "focusOn error:" + e18.getCause(), null);
        }
    }
}
