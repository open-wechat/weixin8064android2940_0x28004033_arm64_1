package z7;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public class d implements MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f442237d;

    public d(g gVar) {
        this.f442237d = gVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        char c16 = '\uffff';
        switch (str.hashCode()) {
            case -2079769446:
                if (str.equals("getOrientation")) {
                    c16 = 0;
                    break;
                }
                break;
            case -934426579:
                if (str.equals("resume")) {
                    c16 = 1;
                    break;
                }
                break;
            case 106440182:
                if (str.equals("pause")) {
                    c16 = 2;
                    break;
                }
                break;
        }
        g gVar = this.f442237d;
        switch (c16) {
            case 0:
                Boolean bool = (Boolean) methodCall.argument("useSensor");
                if (bool != null && bool.booleanValue()) {
                    o oVar = gVar.f442243g;
                    ((LinkedList) oVar.f442273b).add(new c(this, result));
                    if (oVar.f442274c == null) {
                        n nVar = new n(oVar.f442272a, oVar, m.fastest);
                        oVar.f442274c = nVar;
                        nVar.a();
                        break;
                    }
                } else {
                    result.success(gVar.f442242f.a().name());
                    break;
                }
                break;
            case 1:
                b bVar = gVar.f442246m;
                if (bVar != null) {
                    bVar.a();
                }
                result.success(null);
                break;
            case 2:
                b bVar2 = gVar.f442246m;
                if (bVar2 != null) {
                    bVar2.b();
                }
                result.success(null);
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
