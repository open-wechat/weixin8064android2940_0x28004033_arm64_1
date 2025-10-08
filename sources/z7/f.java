package z7;

import io.flutter.Log;
import io.flutter.plugin.common.EventChannel;
import java.util.Map;

/* loaded from: classes14.dex */
public class f implements EventChannel.StreamHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f442239d;

    public f(g gVar) {
        this.f442239d = gVar;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        g gVar = this.f442239d;
        gVar.f442246m.b();
        gVar.f442246m = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        Boolean bool;
        boolean z16 = false;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.containsKey("useSensor") && (bool = (Boolean) map.get("useSensor")) != null && bool.booleanValue()) {
                z16 = true;
            }
        }
        e eVar = new e(this, eventSink);
        g gVar = this.f442239d;
        if (z16) {
            Log.i("NDOP", "listening using sensor listener");
            gVar.f442246m = new n(gVar.f442247n, eVar, m.normal);
        } else {
            Log.i("NDOP", "listening using window listener");
            gVar.f442246m = new j(gVar.f442242f, gVar.f442247n, eVar);
        }
        gVar.f442246m.a();
    }
}
