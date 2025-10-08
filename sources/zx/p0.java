package zx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import ox.x1;
import ox.y1;
import ux.d1;

/* loaded from: classes.dex */
public final class p0 implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447820h;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (context == null) {
            m2.s("MicroMsg.SendThanksActionHandler", "handleAction context null", null);
            callback.a();
            return;
        }
        String strOptString = data.optString("orderId");
        if (strOptString == null || strOptString.length() == 0) {
            callback.a();
            return;
        }
        x1 x1Var = (x1) bv4.n0.c(x1.class);
        kotlin.jvm.internal.o.d(strOptString);
        ((d1) x1Var).sa(context, strOptString, new o0(callback));
    }
}
