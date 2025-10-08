package yc2;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: a */
    public static final x0 f434680a = new x0();

    public static JSONObject b(x0 x0Var, JSONObject jSONObject, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            jSONObject = null;
        }
        x0Var.getClass();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        xj2.u0 u0Var = xj2.k1.f424159r;
        tb2.e eVar = u0Var.a().f424164c;
        String strT = ah0.v.t(eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444313m : 0L);
        s00.x0 x0Var2 = (s00.x0) bv4.n0.c(s00.x0.class);
        tb2.e eVar2 = u0Var.a().f424164c;
        boolean zZd = ((com.tencent.mm.feature.finder.live.v4) x0Var2).Zd(eVar2 != null ? ((zd2.x0) eVar2.a(zd2.x0.class)).f444317q : null);
        tb2.e eVar3 = u0Var.a().f424164c;
        String str = eVar3 != null ? ((zd2.v0) eVar3.a(zd2.v0.class)).f444185n : null;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zB = kotlin.jvm.internal.o.b(str, np2.c.e(context));
        jSONObject.put("object_id", strT);
        jSONObject.put("user_type", zB ? 1 : 2);
        jSONObject.put("object_type", zZd ? 1 : 2);
        f434680a.a(jSONObject);
        return jSONObject;
    }

    public final void a(JSONObject jObj) {
        Object obj;
        Object obj2;
        kotlin.jvm.internal.o.g(jObj, "jObj");
        xj2.u0 u0Var = xj2.k1.f424159r;
        ak2.c cVar = u0Var.a().f424163b;
        String str = cVar != null ? cVar.f4090e : null;
        ak2.c cVar2 = u0Var.a().f424163b;
        Integer numValueOf = cVar2 != null ? Integer.valueOf(cVar2.f4091f) : null;
        if (!(str == null || str.length() == 0)) {
            jObj.put("page_type", str);
        }
        if (numValueOf == null || numValueOf.intValue() != 0) {
            jObj.put("page_sub_type", numValueOf);
        }
        if (kotlin.jvm.internal.o.b(str, "program_real")) {
            dk2.j jVar = (dk2.j) u0Var.a().e(dk2.j.class);
            Object obj3 = "";
            if (jVar == null || (obj = jVar.f212136y) == null) {
                obj = "";
            }
            jObj.put("song_id", obj);
            dk2.j jVar2 = (dk2.j) u0Var.a().e(dk2.j.class);
            if (jVar2 != null && (obj2 = jVar2.f212137z) != null) {
                obj3 = obj2;
            }
            jObj.put("song_name", obj3);
        }
    }

    public final void c(boolean z16, boolean z17, long j16) throws JSONException {
        String str;
        if (!z17) {
            ((p0) bv4.n0.c(p0.class)).Hb(q3.f434377r1, z16 ? 1 : 3, System.currentTimeMillis() - ((p0) bv4.n0.c(p0.class)).f434214p);
            return;
        }
        if (z16) {
            f3[] f3VarArr = f3.f433863d;
            str = "watch_live_pay_click";
        } else {
            f3[] f3VarArr2 = f3.f433863d;
            str = "watch_live_pay_two_click";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("object_id", ah0.v.t(j16));
        f434680a.a(jSONObject);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd(str, string);
    }
}
