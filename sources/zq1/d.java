package zq1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.Map;
import rg0.j1;
import tq4.lf;
import vn.q;

/* loaded from: classes8.dex */
public class d implements tq1.b {

    /* renamed from: a, reason: collision with root package name */
    public long f446969a;

    /* renamed from: b, reason: collision with root package name */
    public int f446970b;

    /* renamed from: c, reason: collision with root package name */
    public String f446971c;

    /* renamed from: d, reason: collision with root package name */
    public String f446972d;

    /* renamed from: e, reason: collision with root package name */
    public String f446973e;

    public void a(Map map) {
        Object objL;
        String hostAddress;
        String hostAddress2;
        if (map == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f446969a >= 60000) {
            this.f446970b = zr1.a.e(a3.f181960a);
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                loop0: while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    if (!networkInterfaceNextElement.isLoopback() && !networkInterfaceNextElement.isVirtual()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if ((inetAddressNextElement instanceof Inet4Address) && !inetAddressNextElement.equals(InetAddress.getLocalHost())) {
                                hostAddress = inetAddressNextElement.getHostAddress();
                                break loop0;
                            }
                        }
                    }
                }
            } catch (SocketException | UnknownHostException | Exception unused) {
            }
            hostAddress = null;
            this.f446971c = hostAddress;
            try {
                Enumeration<NetworkInterface> networkInterfaces2 = NetworkInterface.getNetworkInterfaces();
                loop2: while (networkInterfaces2.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement2 = networkInterfaces2.nextElement();
                    if (!networkInterfaceNextElement2.isLoopback() && !networkInterfaceNextElement2.isVirtual()) {
                        Enumeration<InetAddress> inetAddresses2 = networkInterfaceNextElement2.getInetAddresses();
                        while (inetAddresses2.hasMoreElements()) {
                            InetAddress inetAddressNextElement2 = inetAddresses2.nextElement();
                            if (inetAddressNextElement2 instanceof Inet6Address) {
                                hostAddress2 = inetAddressNextElement2.getHostAddress();
                                break loop2;
                            }
                        }
                    }
                }
            } catch (SocketException | Exception unused2) {
            }
            hostAddress2 = null;
            this.f446972d = hostAddress2;
            this.f446969a = jCurrentTimeMillis;
        }
        map.put(TPDownloadProxyEnum.USER_NETWORK_TYPE, Integer.valueOf(this.f446970b));
        map.put("mode_flag", Integer.valueOf(zr1.a.d()));
        map.put(TPDownloadProxyEnum.USER_DEVICE_MODEL, lf.f366622c);
        map.put("device_brand", lf.f366621b);
        map.put("os_name", lf.f366624e);
        map.put(TPDownloadProxyEnum.USER_OS_VERSION, q.f384897f);
        map.put("ipv4", this.f446971c);
        map.put("ipv6", this.f446972d);
        if (this.f446973e == null && j1.a() && (objL = j1.u().d().l(274436, null)) != null && (objL instanceof String)) {
            String str = (String) objL;
            if (!TextUtils.isEmpty(str)) {
                this.f446973e = str;
            }
        }
        map.put("regcountry", this.f446973e);
    }
}
