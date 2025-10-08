package yl0;

import androidx.camera.core.Preview;
import androidx.camera.core.SurfaceRequest;

/* loaded from: classes7.dex */
public final class r implements Preview.SurfaceProvider {

    /* renamed from: a */
    public final /* synthetic */ ql0.y f437593a;

    /* renamed from: b */
    public final /* synthetic */ z f437594b;

    /* renamed from: c */
    public final /* synthetic */ ql0.x f437595c;

    public r(ql0.y yVar, z zVar, ql0.x xVar) {
        this.f437593a = yVar;
        this.f437594b = zVar;
        this.f437595c = xVar;
    }

    @Override // androidx.camera.core.Preview.SurfaceProvider
    public final void onSurfaceRequested(SurfaceRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        ql0.y yVar = this.f437593a;
        ((sl0.m) yVar).l("SurfaceProviderCallback", new q(request, this.f437594b, this.f437595c, yVar, null));
    }
}
