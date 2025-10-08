package zx;

import android.content.Context;
import org.json.JSONObject;
import ox.a2;
import ox.y1;

/* loaded from: classes.dex */
public interface n {
    e a();

    default boolean b() {
        return false;
    }

    void c(int i16, Context context, JSONObject jSONObject, y1 y1Var, JSONObject jSONObject2);

    default JSONObject d(int i16, Context context, JSONObject data, a2 envHandler) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(envHandler, "envHandler");
        return null;
    }

    default boolean e() {
        return false;
    }
}
