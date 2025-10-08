package yh;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f436821a = new SparseArray();

    public static String a(Map map) {
        try {
            return new JSONObject(map).toString().replace(",", ";");
        } catch (Exception e16) {
            vi.j.d("Matrix.battery.BatteryReporter", e16, "json error", new Object[0]);
            return e16.getMessage();
        }
    }

    public static void b(int i16, int i17, String str, String str2, int i18, int i19, String str3, long j16, String str4, long j17, String str5, long j18, String str6, String str7, long j19, long j26, long j27, String str8) {
        c(false, i16, i17, str, str2, i18, i19, str3, j16, str4, j17, str5, j18, str6, str7, j19, j26, j27, str8);
    }

    public static void c(boolean z16, int i16, int i17, String str, String str2, int i18, int i19, String str3, long j16, String str4, long j17, String str5, long j18, String str6, String str7, long j19, long j26, long j27, String str8) {
        if (z16) {
            m2.j("Matrix.battery.BatteryReporter", "#kvPost, data: \n\ttype = " + i16 + "\n, version = " + i17 + "\n, proc = " + str + "\n, extra = " + str2 + "\n, appStat = " + i18 + "\n, devStat = " + i19 + "\n, keyDgt1 = " + str3 + "\n, valDgt1 = " + j16 + "\n, keyDgt2 = " + str4 + "\n, valDgt2 = " + j17 + "\n, keyDgt3 = " + str5 + "\n, valDgt3 " + j18 + "\n, scene = " + str6 + "\n, stack = " + str7 + "\n, extraDigit1 = " + j19 + "\n, extraDigit2 = " + j26 + "\n, extraDigit3 = " + j27 + "\n, stackR = " + str8, null);
        }
        ql3.f.INSTANCE.c(21468, Integer.valueOf(i16), Integer.valueOf(i17), str, str2, Integer.valueOf(i18), Integer.valueOf(i19), str3, Long.valueOf(j16), str4, Long.valueOf(j17), str5, Long.valueOf(j18), str6, str7, Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j27), str8, com.tencent.mm.sdk.platformtools.z.f182620e);
    }
}
