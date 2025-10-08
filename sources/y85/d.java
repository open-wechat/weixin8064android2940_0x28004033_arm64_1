package y85;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Parcel;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class d extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ h f432923a;

    public d(h hVar) {
        this.f432923a = hVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        o.g(network, "network");
        super.onAvailable(network);
        Parcel parcelObtain = Parcel.obtain();
        o.f(parcelObtain, "obtain(...)");
        network.writeToParcel(parcelObtain, 0);
        m2.j("MicroMsg.VoIPMPNetWorkController", "found requested network. netid: " + parcelObtain.readInt() + " toString: " + network, null);
        if (eo.h.c(28)) {
            Object systemService = a3.f181960a.getSystemService("connectivity");
            o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            try {
                m2.j("MicroMsg.VoIPMPNetWorkController", "getMultipathPreference ret " + connectivityManager.getMultipathPreference(network), null);
            } catch (Exception unused) {
                m2.j("MicroMsg.VoIPMPNetWorkController", "getMultipathPreference  Error", null);
                try {
                    connectivityManager.unregisterNetworkCallback(this);
                    return;
                } catch (Exception unused2) {
                    m2.j("MicroMsg.VoIPMPNetWorkController", "unregisterNetworkCallback Error", null);
                    return;
                }
            }
        }
        h hVar = this.f432923a;
        hVar.f432927a = network;
        int size = hVar.f432929c.size();
        for (int i16 = 0; i16 < size; i16++) {
            Object obj = hVar.f432929c.get(i16);
            o.f(obj, "get(...)");
            hVar.c(((Number) obj).intValue(), true);
        }
        hVar.f432928b = this;
        StringBuilder sb6 = new StringBuilder("networkcallback hashCode: ");
        ConnectivityManager.NetworkCallback networkCallback = hVar.f432928b;
        sb6.append(networkCallback != null ? networkCallback.hashCode() : 0);
        m2.j("MicroMsg.VoIPMPNetWorkController", sb6.toString(), null);
    }
}
