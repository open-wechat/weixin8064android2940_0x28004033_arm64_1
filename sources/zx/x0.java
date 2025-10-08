package zx;

import android.content.Context;
import gf5.q5;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import ox.y1;
import urgen.ur_E2DE.UR_0D25;

/* loaded from: classes7.dex */
public final class x0 implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447828p;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        data.toString();
        int i17 = et1.c.f223812d;
        et1.a aVar = (et1.a) UR_0D25.UR_1332();
        if (aVar == null) {
            callback.a();
            return;
        }
        JSONArray jSONArrayOptJSONArray = data.optJSONArray("itemList");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            callback.a();
            return;
        }
        LinkedList linkedList = new LinkedList();
        ys4.c.d(jSONArrayOptJSONArray, new w0(linkedList));
        q5 q5Var = new q5();
        q5Var.f243576d = linkedList;
        q5Var.f243577e[1] = true;
        linkedList.size();
        ((et1.c) aVar).g0(q5Var);
        callback.c(null);
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
