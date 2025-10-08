package yq3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import oy1.e;

/* loaded from: classes4.dex */
public abstract class a {
    public static boolean a() {
        SnsMethodCalculate.markStartTimeMs("isReportHarmonyOSInfo", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        try {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_ad_harmony_os_info_switch, 1);
            if (iSa == 0) {
                m2.j("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportHarmonyOSInfo is false", null);
            }
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isReportHarmonyOSInfo", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportHarmonyOSInfo, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isReportHarmonyOSInfo", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return false;
        }
    }

    public static boolean b() {
        SnsMethodCalculate.markStartTimeMs("isReportOAID", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        try {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_ad_oaid_switch, 1);
            if (iSa == 0) {
                m2.j("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportOAID is false", null);
            }
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isReportOAID", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportOAID, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isReportOAID", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return false;
        }
    }

    public static boolean c() {
        SnsMethodCalculate.markStartTimeMs("isReportSysUA", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        try {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_ad_sys_ua_switch, 1);
            if (iSa == 0) {
                m2.j("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportSysUA is false", null);
            }
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isReportSysUA", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportSysUA, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isReportSysUA", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return false;
        }
    }

    public static boolean d() {
        SnsMethodCalculate.markStartTimeMs("isReportWebViewUABuildInfo", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        try {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_ad_webview_ua_build_info_switch, 0);
            if (iSa == 0) {
                m2.j("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportWebViewUABuildInfo is false", null);
            }
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isReportWebViewUABuildInfo", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.AdDeviceIdSwitchHelper", "isReportWebViewUABuildInfo, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isReportWebViewUABuildInfo", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return false;
        }
    }

    public static boolean e() {
        SnsMethodCalculate.markStartTimeMs("isVisitDexOrODexForWebViewUA", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
        try {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_timeline_ad_chrome_ver_visit_dex_switch, 1);
            if (iSa == 0) {
                m2.j("AdDeviceInfo.AdDeviceIdSwitchHelper", "isVisitDexOrODexForWebViewUA is false", null);
            }
            boolean z16 = iSa == 1;
            SnsMethodCalculate.markEndTimeMs("isVisitDexOrODexForWebViewUA", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.AdDeviceIdSwitchHelper", "isVisitDexOrODexForWebViewUA, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isVisitDexOrODexForWebViewUA", "com.tencent.mm.plugin.sns.ad.device.utils.AdDeviceIdSwitchHelper");
            return false;
        }
    }
}
