package z7;

import io.flutter.plugin.common.EventChannel;

/* loaded from: classes14.dex */
public class e implements a {

    /* renamed from: a */
    public final /* synthetic */ EventChannel.EventSink f442238a;

    public e(f fVar, EventChannel.EventSink eventSink) {
        this.f442238a = eventSink;
    }

    @Override // z7.a
    public void a(h hVar) {
        this.f442238a.success(hVar.name());
    }
}
