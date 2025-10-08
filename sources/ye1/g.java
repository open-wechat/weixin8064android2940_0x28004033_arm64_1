package ye1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class g extends a {

    /* renamed from: a, reason: collision with root package name */
    public int f435057a;

    /* renamed from: b, reason: collision with root package name */
    public float f435058b = -1.0f;

    /* renamed from: c, reason: collision with root package name */
    public String f435059c = "";

    @Override // ou4.a
    public ou4.a a(JSONObject jsonObj) {
        kotlin.jvm.internal.o.g(jsonObj, "jsonObj");
        JSONObject jSONObjectOptJSONObject = jsonObj.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            m2.s("MicroMsg.FlattenFaceContourInfo", "fromJson, paramsJsonObj is null", null);
            return this;
        }
        this.f435057a = jSONObjectOptJSONObject.optInt("face_model", 0);
        this.f435058b = (float) jSONObjectOptJSONObject.optDouble("alpha", -1.0d);
        String strOptString = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f435059c = strOptString;
        return this;
    }

    @Override // ye1.a, ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("face_model", this.f435057a);
        jSONObject.put("alpha", Float.valueOf(this.f435058b));
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.f435059c);
        jSONObjectB.put("params", jSONObject);
        return jSONObjectB;
    }

    @Override // ye1.a
    public String c() {
        return "FaceContour";
    }
}
