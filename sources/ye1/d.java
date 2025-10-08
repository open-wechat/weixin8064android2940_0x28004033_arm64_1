package ye1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class d extends a {

    /* renamed from: b, reason: collision with root package name */
    public int f435045b;

    /* renamed from: a, reason: collision with root package name */
    public float f435044a = -1.0f;

    /* renamed from: c, reason: collision with root package name */
    public int f435046c = -1;

    /* renamed from: d, reason: collision with root package name */
    public String f435047d = "";

    @Override // ou4.a
    public ou4.a a(JSONObject jsonObj) {
        kotlin.jvm.internal.o.g(jsonObj, "jsonObj");
        JSONObject jSONObjectOptJSONObject = jsonObj.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            m2.s("MicroMsg.FlattenBlusherStickInfo", "fromJson, paramsJsonObj is null", null);
            return this;
        }
        this.f435044a = (float) jSONObjectOptJSONObject.optDouble("alpha", -1.0d);
        this.f435045b = jSONObjectOptJSONObject.optInt("face_model", 0);
        this.f435046c = jSONObjectOptJSONObject.optInt("blend_mode", -1);
        String strOptString = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f435047d = strOptString;
        return this;
    }

    @Override // ye1.a, ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alpha", Float.valueOf(this.f435044a));
        jSONObject.put("face_model", this.f435045b);
        jSONObject.put("blend_mode", this.f435046c);
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.f435047d);
        jSONObjectB.put("params", jSONObject);
        return jSONObjectB;
    }

    @Override // ye1.a
    public String c() {
        return "BlusherStick";
    }
}
