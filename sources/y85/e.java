package y85;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ h f432924a;

    public e(h hVar) {
        this.f432924a = hVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        o.g(network, "network");
        h.b(this.f432924a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        o.g(network, "network");
        o.g(networkCapabilities, "networkCapabilities");
        h.b(this.f432924a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        o.g(network, "network");
        h.b(this.f432924a);
    }
}
