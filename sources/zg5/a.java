package zg5;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f444758a;

    public a(ConnectivityManager connectivityManager) {
        this.f444758a = connectivityManager;
    }

    public String a() {
        ConnectivityManager connectivityManager = this.f444758a;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return LiteAppCenter.FRAMEWORK_TYPE_NONE;
        }
        if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3)) {
            return "wifi";
        }
        if (networkCapabilities.hasTransport(0)) {
            return "mobile";
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return LiteAppCenter.FRAMEWORK_TYPE_NONE;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 4 && type != 5) {
                    if (type != 6 && type != 9) {
                        return LiteAppCenter.FRAMEWORK_TYPE_NONE;
                    }
                }
            }
            return "wifi";
        }
        return "mobile";
    }
}
