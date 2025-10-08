package zn;

import android.os.Build;
import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class a {
    public static void a(int i16, String str, Throwable th6, Map map, String... strArr) {
        b(i16, str, th6 != null ? Log.getStackTraceString(th6).replace('\n', ';').replace("\t", "") : "", map, strArr);
    }

    public static void b(int i16, String str, String str2, Map map, String... strArr) {
        String strA = d.a();
        String str3 = strArr.length >= 1 ? strArr[0] : "";
        String str4 = strArr.length >= 2 ? strArr[1] : "";
        String str5 = strArr.length >= 3 ? strArr[2] : "";
        String str6 = strArr.length >= 4 ? strArr[3] : "";
        String str7 = strArr.length >= 5 ? strArr[4] : "";
        if (map == null) {
            map = new HashMap();
        }
        Map map2 = map;
        map2.put("key5", str7);
        map2.put("dev-fingerprint", Build.FINGERPRINT);
        String strB = c.b(map);
        m2.j("MicroMsg.CompatReporter", "#reportCommon: " + str, null);
        c.a(i16, 0, str, strA, str2, str3, str4, str5, str6, strB);
    }
}
