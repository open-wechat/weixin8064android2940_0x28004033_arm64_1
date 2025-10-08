package yl0;

import androidx.camera.core.SurfaceRequest;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class o implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ql0.y f437581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f437582b;

    public o(ql0.y yVar, z zVar) {
        this.f437581a = yVar;
        this.f437582b = zVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        m2.j("MicroMsg.Camera.CameraXImpl", "provideSurface result:" + ((SurfaceRequest.Result) obj), null);
        ((sl0.m) this.f437581a).l("ProvideSurfaceCallback", new n(this.f437582b, null));
    }
}
