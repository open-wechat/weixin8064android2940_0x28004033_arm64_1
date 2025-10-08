package z7;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes14.dex */
public class g implements FlutterPlugin {

    /* renamed from: d */
    public MethodChannel f442240d;

    /* renamed from: e */
    public EventChannel f442241e;

    /* renamed from: f */
    public k f442242f;

    /* renamed from: g */
    public o f442243g;

    /* renamed from: h */
    public final d f442244h = new d(this);

    /* renamed from: i */
    public final f f442245i = new f(this);

    /* renamed from: m */
    public b f442246m;

    /* renamed from: n */
    public Context f442247n;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "com.github.rmtmckenzie/flutter_native_device_orientation/orientation");
        this.f442240d = methodChannel;
        methodChannel.setMethodCallHandler(this.f442244h);
        EventChannel eventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "com.github.rmtmckenzie/flutter_native_device_orientation/orientationevent");
        this.f442241e = eventChannel;
        eventChannel.setStreamHandler(this.f442245i);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        this.f442247n = applicationContext;
        this.f442242f = new k(applicationContext);
        this.f442243g = new o(applicationContext);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f442240d.setMethodCallHandler(null);
        this.f442241e.setStreamHandler(null);
    }
}
