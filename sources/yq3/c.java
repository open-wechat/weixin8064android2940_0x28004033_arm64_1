package yq3;

import com.tencent.mm.plugin.appbrand.jsapi.b6;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import pw3.d0;
import rd5.t0;
import rq3.o;
import vn.w0;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static String f438687a = "";

    /* renamed from: b, reason: collision with root package name */
    public static String f438688b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile String f438689c;

    static {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        f438689c = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a() {
        /*
            java.lang.String r1 = "access$100"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            java.lang.String r3 = "webview_ua_info"
            java.lang.String r4 = "AdDeviceInfo.DeviceInfoUtils"
            java.lang.String r5 = ""
            java.lang.String r0 = "UaInfo.doGetWebViewUAInfo, visitDexOrODex="
            java.lang.String r6 = "doGetWebViewUAInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r2)
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L68
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68
            boolean r11 = yq3.a.e()     // Catch: java.lang.Throwable -> L68
            java.lang.String r12 = zq3.a.b(r8, r11)     // Catch: java.lang.Throwable -> L68
            long r13 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68
            org.json.JSONObject r8 = zq3.b.a(r8)     // Catch: java.lang.Throwable -> L68
            java.lang.String r15 = "chrome_version"
            boolean r16 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L68
            if (r12 != 0) goto L32
            r12 = r5
        L32:
            r8.put(r15, r12)     // Catch: java.lang.Throwable -> L68
            long r15 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68
            r17 = r8
            long r7 = r13 - r9
            long r13 = r15 - r13
            r18 = 2000(0x7d0, double:9.88E-321)
            int r18 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r18 >= 0) goto L4f
            r18 = 1000(0x3e8, double:4.94E-321)
            int r18 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r18 < 0) goto L4c
            goto L4f
        L4c:
            r19 = r1
            goto L6c
        L4f:
            long r18 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68
            r20 = 10
            long r18 = r18 % r20
            r20 = 0
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 != 0) goto L4c
            java.lang.String r12 = "ua_time_cost"
            r19 = r1
            int r1 = (int) r7
            int r13 = (int) r13
            pw3.d0.a(r3, r12, r1, r13, r5)     // Catch: java.lang.Throwable -> L9f
            goto L6c
        L68:
            r0 = move-exception
            r19 = r1
            goto La0
        L6c:
            java.lang.String r1 = r17.toString()     // Catch: java.lang.Throwable -> L9f
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9f
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L9f
            r12.append(r11)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r0 = ", chromeVerCost="
            r12.append(r0)     // Catch: java.lang.Throwable -> L9f
            r12.append(r7)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r0 = ", total="
            r12.append(r0)     // Catch: java.lang.Throwable -> L9f
            long r7 = r15 - r9
            r12.append(r7)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r0 = ", info="
            r12.append(r0)     // Catch: java.lang.Throwable -> L9f
            r12.append(r1)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r0 = r12.toString()     // Catch: java.lang.Throwable -> L9f
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r7)     // Catch: java.lang.Throwable -> L9f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r2)
            r5 = r1
            goto Lcc
        L9f:
            r0 = move-exception
        La0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "UaInfo.doGetWebViewUAInfo, exp="
            r1.<init>(r7)
            java.lang.String r7 = android.util.Log.getStackTraceString(r0)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r7)
            com.tencent.mm.plugin.report.service.g0 r1 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 1893(0x765, float:2.653E-42)
            r7 = 5
            r1.y(r4, r7)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r4 = "webViewUAInfoErr"
            pw3.d0.a(r3, r4, r1, r1, r0)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r2)
        Lcc:
            r1 = r19
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yq3.c.a():java.lang.String");
    }

    public static String b() {
        SnsMethodCalculate.markStartTimeMs("getAndroidUserAgent", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
        try {
            if (!x8.K0(f438688b)) {
                String str = f438688b;
                SnsMethodCalculate.markEndTimeMs("getAndroidUserAgent", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
                return str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String property = System.getProperty("http.agent");
            if (property == null) {
                property = "";
            }
            f438688b = property;
            m2.j("AdDeviceInfo.DeviceInfoUtils", "UaInfo.getAndroidUserAgent, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", sysUa" + f438688b, null);
            String str2 = f438688b;
            SnsMethodCalculate.markEndTimeMs("getAndroidUserAgent", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
            return str2;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.DeviceInfoUtils", "UaInfo.getAndroidUserAgent: " + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getAndroidUserAgent", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
            return "";
        }
    }

    public static String c() {
        SnsMethodCalculate.markStartTimeMs(b6.NAME, "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
        if (!x8.K0(f438687a)) {
            String str = f438687a;
            SnsMethodCalculate.markEndTimeMs(b6.NAME, "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
            return str;
        }
        try {
            String strN = w0.n();
            f438687a = strN;
            if (x8.K0(strN)) {
                m2.s("AdDeviceInfo.DeviceInfoUtils", "oaid is empty", null);
            }
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.DeviceInfoUtils", "AdDeviceInfo.DeviceInfoUtils.getOAID: " + th6.toString(), null);
            g0.INSTANCE.y(1896, 12);
            d0.a("oaid_empty2", "exp", 0, 0, "");
        }
        String str2 = f438687a;
        SnsMethodCalculate.markEndTimeMs(b6.NAME, "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
        return str2;
    }

    public static String d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getWebViewUaBuildInfo", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
        if (z16) {
            g0.INSTANCE.y(1893, 8);
        } else {
            g0.INSTANCE.y(1893, 9);
        }
        if (!x8.K0(f438689c)) {
            if (z16) {
                g0.INSTANCE.y(1893, 10);
            } else {
                g0.INSTANCE.y(1893, 11);
            }
            String str = f438689c;
            SnsMethodCalculate.markEndTimeMs("getWebViewUaBuildInfo", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
            return str;
        }
        ((t0) t0.f344539d).g(new b());
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strC = o.c("wv_ua_info");
        m2.j("AdDeviceInfo.DeviceInfoUtils", "UaInfo.getWebViewUAInfo, useLocal, cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", value=" + strC, null);
        SnsMethodCalculate.markEndTimeMs("getWebViewUaBuildInfo", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
        return strC;
    }
}
