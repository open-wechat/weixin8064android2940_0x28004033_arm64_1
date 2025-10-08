package ye1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class f extends a {

    /* renamed from: a, reason: collision with root package name */
    public float f435053a = -1.0f;

    /* renamed from: b, reason: collision with root package name */
    public int f435054b = -1;

    /* renamed from: c, reason: collision with root package name */
    public String f435055c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f435056d;

    @Override // ou4.a
    public ou4.a a(JSONObject jsonObj) {
        kotlin.jvm.internal.o.g(jsonObj, "jsonObj");
        JSONObject jSONObjectOptJSONObject = jsonObj.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            m2.s("MicroMsg.FlattenEyeShadowInfo", "fromJson, paramsJsonObj is null", null);
            return this;
        }
        this.f435053a = (float) jSONObjectOptJSONObject.optDouble("alpha", -1.0d);
        this.f435054b = jSONObjectOptJSONObject.optInt("blend_mode", -1);
        String strOptString = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f435055c = strOptString;
        this.f435056d = jSONObjectOptJSONObject.optString("shimmer_position", null);
        return this;
    }

    @Override // ye1.a, ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alpha", Float.valueOf(this.f435053a));
        jSONObject.put("blend_mode", this.f435054b);
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.f435055c);
        String str = this.f435056d;
        if (str != null) {
            jSONObject.put("shimmer_position", str);
        }
        jSONObject.put("eyeshadow_type", this.f435056d != null ? 1 : 0);
        jSONObjectB.put("params", jSONObject);
        return jSONObjectB;
    }

    @Override // ye1.a
    public String c() {
        return "EyeShadowV2";
    }
}
