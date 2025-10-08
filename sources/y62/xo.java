package y62;

import com.tencent.mm.plugin.finder.live.plugin.y70;
import org.json.JSONObject;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class xo implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zo f432186a;

    public xo(zo zoVar) {
        this.f432186a = zoVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        String str2;
        zo zoVar = this.f432186a;
        zoVar.getClass();
        String str3 = zoVar.f432360m;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "handleLiteAppAction:" + str + ", data:" + obj, null);
        try {
            try {
                if (kotlin.jvm.internal.o.b(str, "foldStatusChange")) {
                    JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                    if (jSONObject != null) {
                        int i17 = jSONObject.getBoolean("foldStatus") ? 1 : 2;
                        if (!zoVar.f432364q) {
                            zoVar.f432364q = true;
                            if (md2.k4.f304092a.A1()) {
                                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                pp2.qa qaVar = (pp2.qa) mVarC;
                                yc2.i4 i4Var = yc2.i4.f434010o;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("type", 30);
                                cu2 cu2Var = zoVar.f432362o;
                                jSONObject2.put("productid", ah0.v.t(cu2Var != null ? cu2Var.getLong(0) : 0L));
                                jSONObject2.put("banner_status", i17);
                                cu2 cu2Var2 = zoVar.f432362o;
                                jSONObject2.put("param_assistant_type", cu2Var2 != null ? cu2Var2.getInteger(59) : 0);
                                String string = jSONObject2.toString();
                                kotlin.jvm.internal.o.f(string, "toString(...)");
                                pp2.qa.L6(qaVar, i4Var, wk5.i0.r(string, ",", ";", false), null, 4, null);
                            } else {
                                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                                yc2.p0 p0Var = (yc2.p0) mVarC2;
                                yc2.q3 q3Var = yc2.q3.f434379s;
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("commerceAction", com.tencent.mm.plugin.appbrand.jsapi.pa.CTRL_INDEX);
                                cu2 cu2Var3 = zoVar.f432362o;
                                jSONObject3.put("productid", ah0.v.t(cu2Var3 != null ? cu2Var3.getLong(0) : 0L));
                                jSONObject3.put("banner_status", i17);
                                jSONObject3.put("is_assistant", ((zd2.v0) zoVar.business(zd2.v0.class)).Q ? 1 : 0);
                                cu2 cu2Var4 = zoVar.f432362o;
                                jSONObject3.put("is_chart", cu2Var4 != null && cu2Var4.getInteger(59) == 1 ? 1 : 0);
                                cu2 cu2Var5 = zoVar.f432362o;
                                jSONObject3.put("param_assistant_type", cu2Var5 != null ? cu2Var5.getInteger(59) : 0);
                                String string2 = jSONObject3.toString();
                                kotlin.jvm.internal.o.f(string2, "toString(...)");
                                yc2.p0.Ma(p0Var, q3Var, wk5.i0.r(string2, ",", ";", false), 0L, null, null, null, null, null, 252, null);
                            }
                        } else if (md2.k4.f304092a.A1()) {
                            bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
                            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                            pp2.qa qaVar2 = (pp2.qa) mVarC3;
                            yc2.i4 i4Var2 = yc2.i4.f434010o;
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("type", 31);
                            cu2 cu2Var6 = zoVar.f432362o;
                            jSONObject4.put("productid", ah0.v.t(cu2Var6 != null ? cu2Var6.getLong(0) : 0L));
                            jSONObject4.put("banner_status", i17);
                            cu2 cu2Var7 = zoVar.f432362o;
                            jSONObject4.put("param_assistant_type", cu2Var7 != null ? cu2Var7.getInteger(59) : 0);
                            String string3 = jSONObject4.toString();
                            kotlin.jvm.internal.o.f(string3, "toString(...)");
                            pp2.qa.L6(qaVar2, i4Var2, wk5.i0.r(string3, ",", ";", false), null, 4, null);
                        } else {
                            bv4.m mVarC4 = bv4.n0.c(yc2.p0.class);
                            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                            yc2.p0 p0Var2 = (yc2.p0) mVarC4;
                            yc2.q3 q3Var2 = yc2.q3.f434379s;
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("commerceAction", 1051);
                            cu2 cu2Var8 = zoVar.f432362o;
                            jSONObject5.put("productid", ah0.v.t(cu2Var8 != null ? cu2Var8.getLong(0) : 0L));
                            jSONObject5.put("banner_status", i17);
                            jSONObject5.put("is_assistant", ((zd2.v0) zoVar.business(zd2.v0.class)).Q ? 1 : 0);
                            cu2 cu2Var9 = zoVar.f432362o;
                            jSONObject5.put("is_chart", cu2Var9 != null && cu2Var9.getInteger(59) == 1 ? 1 : 0);
                            cu2 cu2Var10 = zoVar.f432362o;
                            jSONObject5.put("param_assistant_type", cu2Var10 != null ? cu2Var10.getInteger(59) : 0);
                            String string4 = jSONObject5.toString();
                            kotlin.jvm.internal.o.f(string4, "toString(...)");
                            yc2.p0.Ma(p0Var2, q3Var2, wk5.i0.r(string4, ",", ";", false), 0L, null, null, null, null, null, 252, null);
                        }
                    }
                } else if (kotlin.jvm.internal.o.b(str, "openProductDetail")) {
                    JSONObject jSONObject6 = obj instanceof JSONObject ? (JSONObject) obj : null;
                    String string5 = jSONObject6 != null ? jSONObject6.getString("productId") : null;
                    if (string5 != null) {
                        long jY = ah0.v.Y(string5);
                        JSONObject jSONObject7 = obj instanceof JSONObject ? (JSONObject) obj : null;
                        String string6 = jSONObject7 != null ? jSONObject7.getString("requestId") : null;
                        if (string6 != null) {
                            if (md2.k4.f304092a.A1()) {
                                bv4.m mVarC5 = bv4.n0.c(yc2.h0.class);
                                kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                                pp2.qa qaVar3 = (pp2.qa) mVarC5;
                                yc2.i4 i4Var3 = yc2.i4.f434010o;
                                JSONObject jSONObject8 = new JSONObject();
                                jSONObject8.put("type", 32);
                                cu2 cu2Var11 = zoVar.f432362o;
                                jSONObject8.put("productid", ah0.v.t(cu2Var11 != null ? cu2Var11.getLong(0) : 0L));
                                cu2 cu2Var12 = zoVar.f432362o;
                                jSONObject8.put("param_assistant_type", cu2Var12 != null ? cu2Var12.getInteger(59) : 0);
                                String string7 = jSONObject8.toString();
                                kotlin.jvm.internal.o.f(string7, "toString(...)");
                                pp2.qa.L6(qaVar3, i4Var3, wk5.i0.r(string7, ",", ";", false), null, 4, null);
                            } else {
                                bv4.m mVarC6 = bv4.n0.c(yc2.p0.class);
                                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                                yc2.p0 p0Var3 = (yc2.p0) mVarC6;
                                yc2.q3 q3Var3 = yc2.q3.f434379s;
                                JSONObject jSONObject9 = new JSONObject();
                                jSONObject9.put("commerceAction", 1052);
                                cu2 cu2Var13 = zoVar.f432362o;
                                jSONObject9.put("productid", ah0.v.t(cu2Var13 != null ? cu2Var13.getLong(0) : 0L));
                                jSONObject9.put("is_assistant", ((zd2.v0) zoVar.business(zd2.v0.class)).Q ? 1 : 0);
                                cu2 cu2Var14 = zoVar.f432362o;
                                jSONObject9.put("is_chart", cu2Var14 != null && cu2Var14.getInteger(59) == 1 ? 1 : 0);
                                cu2 cu2Var15 = zoVar.f432362o;
                                jSONObject9.put("param_assistant_type", cu2Var15 != null ? cu2Var15.getInteger(59) : 0);
                                String string8 = jSONObject9.toString();
                                kotlin.jvm.internal.o.f(string8, "toString(...)");
                                yc2.p0.Ma(p0Var3, q3Var3, wk5.i0.r(string8, ",", ";", false), 0L, null, null, null, null, null, 252, null);
                            }
                            str2 = str3;
                            try {
                                com.tencent.mm.sdk.platformtools.m2.j(str2, "productId:" + jY + ", requestId:" + string6, null);
                                y70 y70Var = (y70) zoVar.E3(y70.class);
                                if (y70Var != null) {
                                    y70Var.z1(false, true);
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                com.tencent.mm.sdk.platformtools.m2.n(str2, th, "", new Object[0]);
                                return false;
                            }
                        }
                    }
                }
                return false;
            } catch (Throwable th7) {
                th = th7;
                str2 = str3;
            }
        } catch (Throwable th8) {
            th = th8;
            str2 = str3;
        }
    }
}
