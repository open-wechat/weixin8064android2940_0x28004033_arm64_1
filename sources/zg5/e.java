package zg5;

import android.content.Context;
import android.net.ConnectivityManager;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes12.dex */
public class e implements FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f444762d;

    /* renamed from: e, reason: collision with root package name */
    public EventChannel f444763e;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        this.f444762d = new MethodChannel(binaryMessenger, "dev.fluttercommunity.plus/connectivity");
        this.f444763e = new EventChannel(binaryMessenger, "dev.fluttercommunity.plus/connectivity_status");
        a aVar = new a((ConnectivityManager) applicationContext.getSystemService("connectivity"));
        d dVar = new d(aVar);
        ConnectivityBroadcastReceiver connectivityBroadcastReceiver = new ConnectivityBroadcastReceiver(applicationContext, aVar);
        this.f444762d.setMethodCallHandler(dVar);
        this.f444763e.setStreamHandler(connectivityBroadcastReceiver);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f444762d.setMethodCallHandler(null);
        this.f444763e.setStreamHandler(null);
        this.f444762d = null;
        this.f444763e = null;
    }
}
