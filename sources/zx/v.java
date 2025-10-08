package zx;

import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class v implements wy.a {

    /* renamed from: a, reason: collision with root package name */
    public String f447866a;

    /* renamed from: b, reason: collision with root package name */
    public y1 f447867b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f447868c;

    public final void a(int i16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        if (!(str == null || wk5.n0.K(str))) {
            jSONObject.putOpt("encryptUserName", str);
        }
        jSONObject.putOpt("relayParams", this.f447866a);
        ay.a aVar = new ay.a(gy.a.f256995d, jSONObject);
        y1 y1Var = this.f447867b;
        if (y1Var != null) {
            y1Var.b(aVar);
        }
    }
}
