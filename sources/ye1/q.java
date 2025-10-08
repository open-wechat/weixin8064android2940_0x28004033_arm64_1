package ye1;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class q extends ou4.f {

    /* renamed from: g, reason: collision with root package name */
    public JSONObject f435075g;

    @Override // ou4.f, ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectB = super.b();
        JSONObject jSONObjectOptJSONObject = jSONObjectB.optJSONObject("params");
        if (jSONObjectOptJSONObject != null && (jSONObject = this.f435075g) != null) {
            try {
                jSONObjectOptJSONObject.put("template_trans_set", jSONObject);
            } catch (Exception unused) {
            }
        }
        return jSONObjectB;
    }
}
