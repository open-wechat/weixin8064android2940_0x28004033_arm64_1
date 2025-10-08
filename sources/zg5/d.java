package zg5;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes12.dex */
public class d implements MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public final a f444761d;

    public d(a aVar) {
        this.f444761d = aVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        if (str.equals("check")) {
            result.success(this.f444761d.a());
        } else {
            result.notImplemented();
        }
    }
}
