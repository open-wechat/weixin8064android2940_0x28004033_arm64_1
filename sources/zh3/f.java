package zh3;

import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class f {

    /* renamed from: a */
    public final SurfaceTexture f444884a;

    /* renamed from: b */
    public final Surface f444885b;

    /* renamed from: c */
    public final f0 f444886c;

    /* renamed from: d */
    public um0.h f444887d;

    /* renamed from: e */
    public HandlerThread f444888e;

    /* renamed from: f */
    public q3 f444889f;

    public f(SurfaceTexture surfaceTexture, f0 f0Var) {
        this.f444884a = surfaceTexture;
        this.f444886c = f0Var;
    }

    public void a(Runnable runnable) {
        m2.j("MicroMsg.Story.GLThread", "postJob", null);
        q3 q3Var = this.f444889f;
        if (q3Var == null) {
            m2.j("MicroMsg.Story.GLThread", "postJob but handler is null", null);
        } else {
            q3Var.post(runnable);
        }
    }

    public void b() {
        String str = "CameraPreviewTextureView_renderThread" + hashCode();
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, -2);
        this.f444888e = handlerThreadA;
        handlerThreadA.start();
        q3 q3Var = new q3(this.f444888e.getLooper());
        this.f444889f = q3Var;
        q3Var.post(new c(this));
    }

    public f(Surface surface, f0 f0Var) {
        this.f444885b = surface;
        this.f444886c = f0Var;
    }
}
