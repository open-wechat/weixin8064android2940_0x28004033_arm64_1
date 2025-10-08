package yq3;

import android.util.Log;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rq3.o;

/* loaded from: classes4.dex */
public class b implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils$1");
        try {
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.DeviceInfoUtils", "UaInfo.getWebViewUAInfo, exp=" + Log.getStackTraceString(th6), null);
        }
        synchronized (c.class) {
            try {
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
                String str = c.f438689c;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
                if (!x8.K0(str)) {
                    m2.s("AdDeviceInfo.DeviceInfoUtils", "UaInfo.getWebViewUAInfo, already inited", null);
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils$1");
                    return;
                }
                String strA = c.a();
                if (!x8.K0(strA)) {
                    SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
                    c.f438689c = strA;
                    SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils");
                    o.g("wv_ua_info", strA);
                    m2.j("AdDeviceInfo.DeviceInfoUtils", "UaInfo.getWebViewUAInfo, refresh", null);
                }
            } finally {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.device.utils.DeviceInfoUtils$1");
            }
        }
    }
}
