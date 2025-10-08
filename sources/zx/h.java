package zx;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import ox.v1;
import ox.y1;
import ux.y0;

/* loaded from: classes.dex */
public final class h implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447815c;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        String strFa = ((y0) ((v1) bv4.n0.c(v1.class))).fa();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", strFa);
        callback.c(jSONObject2);
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
