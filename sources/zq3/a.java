package zq3;

import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class a {
    public static String a(byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("findVersionFromData", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        String str = "";
        if (bArr == null) {
            SnsMethodCalculate.markEndTimeMs("findVersionFromData", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
            return "";
        }
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i16 >= bArr.length) {
                break;
            }
            if (i17 > 50000) {
                m2.e("AdDeviceInfo.ua.ChromeInfoUtils", "findVersionFromData strCount > 20000", null);
                break;
            }
            if (bArr[i16] == 0) {
                int i19 = i16 - i18;
                if (i19 < 8 || i19 > 20) {
                    i18 = i16 + 1;
                } else {
                    try {
                        byte[] bArr2 = new byte[i19];
                        System.arraycopy(bArr, i18, bArr2, 0, i19);
                        i18 = i16 + 1;
                        int i26 = i19 - 1;
                        if ((bArr2[0] & 255) == i26) {
                            byte[] bArr3 = new byte[i26];
                            System.arraycopy(bArr2, 1, bArr3, 0, i26);
                            bArr2 = bArr3;
                        }
                        if (ar3.b.a(bArr2)) {
                            str = new String(bArr2, rv.f32703b);
                            break;
                        }
                        i17++;
                    } catch (Throwable th6) {
                        m2.e("AdDeviceInfo.ua.ChromeInfoUtils", "findVersionFromData got Exception:" + th6.toString(), null);
                    }
                }
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("findVersionFromData", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x00dd, code lost:
    
        if (r5 < 0) goto L110;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0266  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v29, types: [int] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.content.Context r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zq3.a.b(android.content.Context, boolean):java.lang.String");
    }

    public static String c() {
        String str;
        Object objInvoke;
        Method declaredMethod;
        SnsMethodCalculate.markStartTimeMs("getWebViewPackageName", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        SnsMethodCalculate.markStartTimeMs("getWebViewPackageName4More", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        try {
            Object[] objArr = new Object[0];
            SnsMethodCalculate.markStartTimeMs("invokeStaticMethod", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ReflectUtils");
            try {
                declaredMethod = Class.forName("android.webkit.WebViewFactory").getDeclaredMethod("getWebViewContextAndSetProvider", null);
            } catch (Exception e16) {
                m2.e("AdDeviceInfo.ua.ReflectUtils", "invokeStaticMethod exp=" + e16.toString(), null);
            }
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                objInvoke = declaredMethod.invoke(null, objArr);
                SnsMethodCalculate.markEndTimeMs("invokeStaticMethod", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ReflectUtils");
            } else {
                SnsMethodCalculate.markEndTimeMs("invokeStaticMethod", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ReflectUtils");
                objInvoke = null;
            }
            str = ((Context) objInvoke).getApplicationInfo().packageName;
            SnsMethodCalculate.markEndTimeMs("getWebViewPackageName4More", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        } catch (Throwable th6) {
            m2.e("AdDeviceInfo.ua.ChromeInfoUtils", "getWebViewPackageName4More failed!" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getWebViewPackageName4More", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
            str = "com.google.android.webview";
        }
        SnsMethodCalculate.markEndTimeMs("getWebViewPackageName", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        return str;
    }

    public static ByteBuffer d(String str) {
        ByteBuffer byteBufferAllocate;
        ZipFile zipFile;
        InputStream inputStream;
        int iAvailable;
        SnsMethodCalculate.markStartTimeMs("readDexFile", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        try {
            zipFile = new ZipFile(str);
            ZipEntry entry = zipFile.getEntry(ShareConstants.DEX_IN_JAR);
            entry.toString();
            inputStream = zipFile.getInputStream(entry);
            iAvailable = inputStream.available();
        } catch (Throwable th6) {
            th = th6;
            byteBufferAllocate = null;
        }
        if (iAvailable > 10485760) {
            inputStream.close();
            zipFile.close();
            SnsMethodCalculate.markEndTimeMs("readDexFile", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
            return null;
        }
        byteBufferAllocate = ByteBuffer.allocate(iAvailable);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i16 = inputStream.read(bArr);
                if (i16 == -1) {
                    break;
                }
                byteBufferAllocate.put(bArr, 0, i16);
            }
            inputStream.close();
            zipFile.close();
        } catch (Throwable th7) {
            th = th7;
            m2.e("AdDeviceInfo.ua.ChromeInfoUtils", "readDexFile got Throwable:" + th.toString(), null);
            SnsMethodCalculate.markEndTimeMs("readDexFile", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
            return byteBufferAllocate;
        }
        SnsMethodCalculate.markEndTimeMs("readDexFile", "com.tencent.mm.plugin.sns.ad.device.utils.ua.ChromeInfoUtils");
        return byteBufferAllocate;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0202 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] e(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zq3.a.e(java.lang.String):byte[]");
    }
}
