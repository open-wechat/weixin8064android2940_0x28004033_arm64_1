package ye1;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class h extends a {

    /* renamed from: a, reason: collision with root package name */
    public float f435060a = -1.0f;

    /* renamed from: b, reason: collision with root package name */
    public int f435061b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f435062c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f435063d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f435064e;

    /* renamed from: f, reason: collision with root package name */
    public int f435065f;

    /* renamed from: g, reason: collision with root package name */
    public int f435066g;

    @Override // ou4.a
    public ou4.a a(JSONObject jsonObj) throws JSONException {
        kotlin.jvm.internal.o.g(jsonObj, "jsonObj");
        JSONObject jSONObjectOptJSONObject = jsonObj.optJSONObject("params");
        if (jSONObjectOptJSONObject == null) {
            m2.s("MicroMsg.FlattenLipStickInfo", "fromJson, paramsJsonObj is null", null);
            return this;
        }
        this.f435060a = (float) jSONObjectOptJSONObject.optDouble("alpha", -1.0d);
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("color");
        if (jSONArrayOptJSONArray == null || 1 > jSONArrayOptJSONArray.length()) {
            m2.s("MicroMsg.FlattenLipStickInfo", "fromJson, colorJsonArr2d is illegal", null);
        } else {
            JSONArray jSONArray = jSONArrayOptJSONArray.getJSONArray(0);
            if (jSONArray == null || 3 != jSONArrayOptJSONArray.length()) {
                m2.s("MicroMsg.FlattenLipStickInfo", "fromJson, colorJsonArr is illegal", null);
            } else {
                this.f435061b = jSONArray.optInt(0, -1);
                this.f435062c = jSONArray.optInt(1, -1);
                this.f435063d = jSONArray.optInt(2, -1);
            }
        }
        this.f435064e = jSONObjectOptJSONObject.optInt("lipstick_type", 0);
        this.f435065f = jSONObjectOptJSONObject.optInt("face_model", 0);
        this.f435066g = jSONObjectOptJSONObject.optInt("mouth_shape", 0);
        return this;
    }

    @Override // ye1.a, ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alpha", Float.valueOf(this.f435060a));
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(this.f435061b);
        jSONArray2.put(this.f435062c);
        jSONArray2.put(this.f435063d);
        jSONArray.put(jSONArray2);
        jSONObject.put("color", jSONArray);
        jSONObject.put("lipstick_type", this.f435064e);
        jSONObject.put("face_model", this.f435065f);
        jSONObject.put("mouth_shape", this.f435066g);
        jSONObjectB.put("params", jSONObject);
        return jSONObjectB;
    }

    @Override // ye1.a
    public String c() {
        return "LipStickV2";
    }
}
