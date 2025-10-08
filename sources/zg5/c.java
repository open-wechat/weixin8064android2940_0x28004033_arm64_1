package zg5;

import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConnectivityBroadcastReceiver f444760d;

    public c(ConnectivityBroadcastReceiver connectivityBroadcastReceiver) {
        this.f444760d = connectivityBroadcastReceiver;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConnectivityBroadcastReceiver connectivityBroadcastReceiver = this.f444760d;
        connectivityBroadcastReceiver.f210820f.success(connectivityBroadcastReceiver.f210819e.a());
    }
}
