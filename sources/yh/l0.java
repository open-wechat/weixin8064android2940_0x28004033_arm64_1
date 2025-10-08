package yh;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class l0 {
    public static final JSONObject a(Map map) {
        kotlin.jvm.internal.o.g(map, "<this>");
        try {
            return new JSONObject(map);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String b(JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        try {
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return wk5.i0.r(string, ",", ";", false);
        } catch (Throwable th6) {
            vi.j.d("Matrix.Safe", th6, "", new Object[0]);
            return "";
        }
    }
}
