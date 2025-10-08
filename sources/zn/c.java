package zn;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class c {
    public static void a(int i16, int i17, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        ql3.f.INSTANCE.c(23773, Integer.valueOf(i16), Integer.valueOf(i17), str, str2, str3, str4, str5, str6, str7, str8, z.f182620e);
    }

    public static String b(Map map) {
        try {
            return new JSONObject(map).toString().replace(",", ";");
        } catch (Exception e16) {
            m2.n("MicroMsg.CompatReporter", e16, "json error", new Object[0]);
            return e16.getMessage();
        }
    }
}
