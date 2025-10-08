package zx;

import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final u f447864d = new u();

    public u() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) throws JSONException {
        kotlin.jvm.internal.o.g(it, "it");
        JSONObject jSONObject = it instanceof JSONObject ? (JSONObject) it : null;
        if (jSONObject != null) {
            return jSONObject;
        }
        if (!(it instanceof Integer)) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(d4.COL_ID, ((Number) it).intValue());
        return jSONObject2;
    }
}
