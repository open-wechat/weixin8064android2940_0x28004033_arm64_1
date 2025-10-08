package zg5;

import android.net.ConnectivityManager;
import android.net.Network;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;

/* loaded from: classes12.dex */
public class b extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ ConnectivityBroadcastReceiver f444759a;

    public b(ConnectivityBroadcastReceiver connectivityBroadcastReceiver) {
        this.f444759a = connectivityBroadcastReceiver;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        int i16 = ConnectivityBroadcastReceiver.f210817i;
        ConnectivityBroadcastReceiver connectivityBroadcastReceiver = this.f444759a;
        connectivityBroadcastReceiver.getClass();
        connectivityBroadcastReceiver.f210821g.post(new c(connectivityBroadcastReceiver));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        int i16 = ConnectivityBroadcastReceiver.f210817i;
        ConnectivityBroadcastReceiver connectivityBroadcastReceiver = this.f444759a;
        connectivityBroadcastReceiver.getClass();
        connectivityBroadcastReceiver.f210821g.post(new c(connectivityBroadcastReceiver));
    }
}
