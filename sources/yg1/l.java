package yg1;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.tencent.mm.sdk.platformtools.m2;
import wk5.i0;

/* loaded from: classes8.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f436611a = new l();

    public final String a(Context context) {
        WifiInfo wifiInfo;
        kotlin.jvm.internal.o.g(context, "context");
        if (u3.j.a(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            m2.j("RoamBackup.NetworkUtils", "Permission of ACCESS_FINE_LOCATION not granted.", null);
            return "<unknown ssid>";
        }
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wifiManager = (WifiManager) systemService;
        if (!wifiManager.isWifiEnabled() || (wifiInfo = (WifiInfo) ie0.a.j(wifiManager, "com/tencent/mm/plugin/backup/roambackup/helper/NetworkUtils", "getCurrentSsid", "(Landroid/content/Context;)Ljava/lang/String;", "android/net/wifi/WifiManager", "getConnectionInfo", "()Landroid/net/wifi/WifiInfo;")) == null) {
            return "<unknown ssid>";
        }
        String ssid = wifiInfo.getSSID();
        kotlin.jvm.internal.o.f(ssid, "getSSID(...)");
        m2.j("RoamBackup.NetworkUtils", "getCurrentSsid: ".concat(ssid), null);
        if (!i0.w(ssid, "\"", false) || !i0.l(ssid, "\"", false)) {
            return ssid;
        }
        String strSubstring = ssid.substring(1, ssid.length() - 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }
}
