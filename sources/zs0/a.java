package zs0;

import org.chromium.base.BaseSwitches;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class a extends ou4.a {

    /* renamed from: a, reason: collision with root package name */
    public int f447274a;

    /* renamed from: b, reason: collision with root package name */
    public int f447275b;

    @Override // ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("st", this.f447274a);
        jSONObject.put(BaseSwitches.V, this.f447275b);
        return jSONObject;
    }
}
