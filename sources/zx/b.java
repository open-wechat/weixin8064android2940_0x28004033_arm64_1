package zx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import ox.y1;

/* loaded from: classes.dex */
public final class b implements n {

    /* renamed from: a */
    public static final a f447806a = new a(null);

    /* renamed from: b */
    public static final JSONObject f447807b;

    /* renamed from: c */
    public static final JSONObject f447808c;

    static {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", true);
        f447807b = jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("result", false);
        f447808c = jSONObject2;
    }

    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447814b;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        oh5.f0 f0Var = null;
        if (jSONObjectOptJSONObject == null) {
            m2.s("MicroMsg.CheckActionEcsActionHandler", "params not set", null);
            callback.a();
            return;
        }
        JSONObject jSONObjectA = f447806a.a(jSONObjectOptJSONObject, i16);
        if (jSONObjectA != null) {
            callback.c(jSONObjectA);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            callback.a();
        }
    }
}
