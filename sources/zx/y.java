package zx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class y implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447818f;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("logInfo");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("logStr") : null;
        if (!x8.K0(strOptString)) {
            String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("logLevel") : null;
            if (kotlin.jvm.internal.o.b(strOptString2, "warning")) {
                m2.s("[Ecs jsapi log]", strOptString, null);
            } else if (kotlin.jvm.internal.o.b(strOptString2, "error")) {
                m2.e("[Ecs jsapi log]", strOptString, null);
            } else {
                m2.j("[Ecs jsapi log]", strOptString, null);
            }
        }
        callback.c(null);
    }
}
