package yq3;

import android.provider.Settings;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static int f438690a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static String f438691b = "";

    public static String a(String str) {
        SnsMethodCalculate.markStartTimeMs("getHarmonyInfoFromSystemProperties", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
        try {
            if (c()) {
                if (!x8.K0(f438691b)) {
                    String str2 = f438691b;
                    SnsMethodCalculate.markEndTimeMs("getHarmonyInfoFromSystemProperties", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
                    return str2;
                }
                if (x8.K0(str)) {
                    m2.e("AdDeviceInfo.HarmonyOSUtils", "AdDeviceInfo.HarmonyOSUtils.getHarmonyInfoFromSystemProperties: this aPhone supports HarmonyOS but propertyName is null or nil", null);
                    SnsMethodCalculate.markEndTimeMs("getHarmonyInfoFromSystemProperties", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
                    return "0.0.0";
                }
                f438691b = "0.0.0";
                Class<?> cls = Class.forName("android.os.SystemProperties");
                String str3 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
                if (x8.K0(str3)) {
                    m2.e("AdDeviceInfo.HarmonyOSUtils", "AdDeviceInfo.HarmonyOSUtils.getHarmonyInfoFromSystemProperties: propertyName is " + str + ", this aPhone supports HarmonyOS but harmonyOSVersion is null or nil", null);
                } else {
                    f438691b = str3;
                }
            }
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.HarmonyOSUtils", "AdDeviceInfo.HarmonyOSUtils.getHarmonyInfoFromSystemProperties: propertyName is " + str + ", " + th6.toString(), null);
        }
        String str4 = f438691b;
        SnsMethodCalculate.markEndTimeMs("getHarmonyInfoFromSystemProperties", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
        return str4;
    }

    public static int b() {
        SnsMethodCalculate.markStartTimeMs("getPureMode", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
        try {
            if (c()) {
                int i16 = Settings.Secure.getInt(a3.f181960a.getContentResolver(), "pure_mode_state", -1);
                SnsMethodCalculate.markEndTimeMs("getPureMode", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
                return i16;
            }
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.HarmonyOSUtils", "AdDeviceInfo.HarmonyOSUtils.getPureMode: " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getPureMode", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
        return -1;
    }

    public static boolean c() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("isSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
        try {
            i16 = f438690a;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.HarmonyOSUtils", "AdDeviceInfo.HarmonyOSUtils.isSupportHarmonyOS: " + th6.toString(), null);
        }
        if (i16 == 1) {
            SnsMethodCalculate.markEndTimeMs("isSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
            return true;
        }
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("isSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
            return false;
        }
        f438690a = 2;
        Object objD = d("com.huawei.system.BuildEx", "getOsBrand");
        if (objD instanceof String) {
            String str = (String) objD;
            if (!x8.K0(str) && "harmony".equals(str)) {
                f438690a = 1;
                SnsMethodCalculate.markEndTimeMs("isSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
                return true;
            }
            m2.j("AdDeviceInfo.HarmonyOSUtils", "AdDeviceInfo.HarmonyOSUtils.isSupportHarmonyOS: this aPhone not supports HarmonyOS and osNameStr is " + str, null);
        }
        SnsMethodCalculate.markEndTimeMs("isSupportHarmonyOS", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
        return false;
    }

    public static Object d(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("reflectInvokeStatic", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
        try {
            Object objInvoke = Class.forName(str).getMethod(str2, new Class[0]).invoke(null, new Object[0]);
            SnsMethodCalculate.markEndTimeMs("reflectInvokeStatic", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
            return objInvoke;
        } catch (ClassNotFoundException e16) {
            m2.e("AdDeviceInfo.HarmonyOSUtils", "reflectInvokeStatic, error", e16);
            SnsMethodCalculate.markEndTimeMs("reflectInvokeStatic", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
            return null;
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.HarmonyOSUtils", "reflectInvokeStatic, error", th6);
            SnsMethodCalculate.markEndTimeMs("reflectInvokeStatic", "com.tencent.mm.plugin.sns.ad.device.utils.HarmonyOSUtils");
            return null;
        }
    }
}
