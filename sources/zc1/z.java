package zc1;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class z {

    /* renamed from: b, reason: collision with root package name */
    public static Float f443519b;

    /* renamed from: a, reason: collision with root package name */
    public static final DisplayMetrics f443518a = a3.f181960a.getResources().getDisplayMetrics();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f443520c = true;

    public static int a(String str) {
        try {
            return l(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int b(JSONArray jSONArray) {
        ue.z zVar;
        if (jSONArray == null || jSONArray.length() < 3) {
            return 0;
        }
        int iRgb = jSONArray.length() == 3 ? Color.rgb(jSONArray.optInt(0) & 255, jSONArray.optInt(1) & 255, jSONArray.optInt(2) & 255) : Color.argb(jSONArray.optInt(3) & 255, jSONArray.optInt(0) & 255, jSONArray.optInt(1) & 255, jSONArray.optInt(2) & 255);
        return (!f443520c || (zVar = ue.y.f372556b) == null) ? iRgb : zVar.b(iRgb);
    }

    public static int c(int i16) {
        return Math.round(f() * i16);
    }

    public static int d(int i16) {
        return (int) (i16 / f());
    }

    public static int e(int i16) {
        return (int) Math.ceil(i16 / f());
    }

    public static float f() {
        Float f16 = f443519b;
        if (f16 != null) {
            return f16.floatValue();
        }
        DisplayMetrics displayMetrics = f443518a;
        if (displayMetrics == null) {
            return 1.0f;
        }
        return displayMetrics.density;
    }

    public static float g(JSONArray jSONArray, int i16) {
        if (jSONArray == null) {
            return 0.0f;
        }
        try {
            return f() * ((float) jSONArray.getDouble(i16));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public static float h(JSONObject jSONObject, String str, float f16) {
        if (jSONObject == null) {
            return f16;
        }
        try {
            return f() * ((float) jSONObject.optDouble(str, f16));
        } catch (Exception unused) {
            return f16;
        }
    }

    public static int i(JSONArray jSONArray, int i16) {
        if (jSONArray == null) {
            return 0;
        }
        try {
            return Math.round(f() * ((float) jSONArray.getDouble(i16)));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int j(JSONObject jSONObject, String str, int i16) {
        if (jSONObject == null) {
            return i16;
        }
        try {
            return Math.round(f() * ((float) jSONObject.getDouble(str)));
        } catch (Exception unused) {
            return i16;
        }
    }

    public static int k(JSONObject jSONObject, String str) {
        return Math.round(f() * ((float) jSONObject.getDouble(str)));
    }

    public static int l(String str) {
        long j16;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("colorString isEmpty");
        }
        Map map = w.f443517a;
        if (((HashMap) map).containsKey(str)) {
            return ((Integer) ((HashMap) map).get(str)).intValue();
        }
        if (str.charAt(0) != '#') {
            return Color.parseColor(str);
        }
        if (str.length() == 4) {
            StringBuilder sb6 = new StringBuilder(str);
            sb6.insert(2, str.charAt(1));
            sb6.insert(4, str.charAt(2));
            sb6.insert(6, str.charAt(3));
            str = sb6.toString();
        }
        if (str.length() == 7) {
            j16 = Long.parseLong(str.substring(1), 16) | (-16777216);
        } else {
            if (str.length() != 9) {
                m2.o("MicroMsg.JsValueUtil", "hy: Unknown color, given string is %s", str);
                throw new IllegalArgumentException("Unknown color");
            }
            j16 = (Long.parseLong(str.substring(7, 9), 16) << 24) | Long.parseLong(str.substring(1, 7), 16);
        }
        return (int) j16;
    }
}
