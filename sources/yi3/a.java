package yi3;

import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final JSONArray f437050a = new JSONArray();

    /* renamed from: b, reason: collision with root package name */
    public final Object f437051b = new Object();

    public final void a(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aid", i16);
        jSONObject.put("td", this.f437050a.length() + 1);
        if (this.f437050a.toString().length() + jSONObject.toString().length() <= 1000) {
            synchronized (this.f437051b) {
                this.f437050a.put(jSONObject);
            }
        }
    }

    public final String b() {
        String strR;
        synchronized (this.f437051b) {
            String string = this.f437050a.toString();
            o.f(string, "toString(...)");
            strR = i0.r(string, ",", ";", false);
        }
        return strR;
    }
}
