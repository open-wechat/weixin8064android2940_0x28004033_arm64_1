package z7;

import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes14.dex */
public class c implements a {

    /* renamed from: a */
    public final /* synthetic */ MethodChannel.Result f442236a;

    public c(d dVar, MethodChannel.Result result) {
        this.f442236a = result;
    }

    @Override // z7.a
    public void a(h hVar) {
        this.f442236a.success(hVar.name());
    }
}
