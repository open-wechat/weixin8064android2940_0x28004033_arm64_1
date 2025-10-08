package zx;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.brand_service.l1;
import gf5.t40;
import gf5.u40;
import java.util.ArrayList;
import java.util.Iterator;
import ji5.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ox.a2;
import ox.y1;
import urgen.ur_E2DE.UR_C62C;
import xy.i;

/* loaded from: classes7.dex */
public final class v0 implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447825m;
    }

    @Override // zx.n
    public boolean b() {
        return true;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        ArrayList<String> arrayList;
        boolean z16;
        ArrayList arrayList2;
        String str;
        JSONArray jSONArrayOptJSONArray;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        u0 u0Var = new u0();
        u0Var.f447865a = callback;
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("params");
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("encryptUserNames")) == null) {
            arrayList = null;
        } else {
            ji5.k kVarL = ji5.p.l(0, jSONArrayOptJSONArray.length());
            arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
            Iterator it = kVarL.iterator();
            while (((j) it).hasNext()) {
                arrayList.add(jSONArrayOptJSONArray.optString(((ph5.x0) it).b()));
            }
        }
        if (context == null) {
            return;
        }
        l1 l1Var = l1.EcsShareUserNameDecryptFail;
        if (arrayList != null) {
            arrayList2 = new ArrayList();
            z16 = false;
            for (String encryptUserName : arrayList) {
                kotlin.jvm.internal.o.g(encryptUserName, "encryptUserName");
                et1.d dVarA = et1.f.B.a();
                String strUR_48E7 = dVarA != null ? UR_C62C.UR_48E7(((et1.f) dVarA).getCppPointer(), encryptUserName) : null;
                if (strUR_48E7 == null || strUR_48E7.length() == 0) {
                    com.tencent.wechat.aff.brand_service.a.f202667b.d(l1Var, 0, "genDecryptUserName empty, encryptUserName=".concat(encryptUserName));
                    strUR_48E7 = null;
                }
                if (strUR_48E7 == null || strUR_48E7.length() == 0) {
                    z16 = true;
                }
                if (strUR_48E7 != null) {
                    arrayList2.add(strUR_48E7);
                }
            }
        } else {
            z16 = false;
            arrayList2 = null;
        }
        if (z16) {
            com.tencent.wechat.aff.brand_service.a.f202667b.c(l1Var, 2);
            u0Var.a("Failed to decrypt userName");
            return;
        }
        if (jSONObjectOptJSONObject == null || jSONObject == null) {
            u0Var.a("params or extraData is null");
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("ecsSharMsgType");
        xy.a[] aVarArr = xy.a.f428239d;
        if (iOptInt != 1) {
            if (iOptInt == 2) {
                xy.f fVar = new xy.f(jSONObject, jSONObjectOptJSONObject, arrayList2, u0Var);
                if (fVar.f428261d == null) {
                    return;
                }
                kotlinx.coroutines.l.d(fVar.f428243c, null, null, new xy.e(fVar, context, null), 3, null);
                return;
            }
            if (iOptInt != 3) {
                u0Var.a("ecsSharMsgType is invalid");
                return;
            }
            i iVar = new i(jSONObject, jSONObjectOptJSONObject, arrayList2, u0Var);
            if (iVar.f428268d == null) {
                return;
            }
            if (arrayList2 == null || (str = (String) ph5.n0.Y(arrayList2, 0)) == null) {
                str = "";
            }
            kotlinx.coroutines.l.d(iVar.f428243c, null, null, new xy.h(context, iVar, str, null), 3, null);
            return;
        }
        xy.q qVar = new xy.q(jSONObject, jSONObjectOptJSONObject, arrayList2, u0Var);
        xy.j jVar = qVar.f428298d;
        if (jVar == null) {
            return;
        }
        ((ArrayList) qVar.f428299e).clear();
        cn4.e eVar = jVar.f428283o;
        if (!(eVar != null && eVar.t())) {
            qVar.e(context);
            return;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ecs_bulkbuy_appmsg_signature_enable_android, 0);
        m2.j("EcsShareToContactLogicWAAPPMsg", "enableSign: " + iSa, null);
        if (!(iSa > 0)) {
            m2.j("EcsShareToContactLogicWAAPPMsg", "bulk buy sign is not enabled, skip get bulk buy share info", null);
            qVar.e(context);
            return;
        }
        t40 t40Var = new t40();
        cn4.e eVar2 = jVar.f428283o;
        t40Var.f244522d = eVar2 != null ? eVar2.s() : null;
        boolean[] zArr = t40Var.f244526h;
        zArr[2] = true;
        cn4.e eVar3 = jVar.f428283o;
        t40Var.f244523e = eVar3 != null ? eVar3.k() : 0L;
        zArr[3] = true;
        cn4.e eVar4 = jVar.f428283o;
        t40Var.f244524f = eVar4 != null ? eVar4.m() : 0L;
        zArr[4] = true;
        t40Var.f244525g = 1L;
        zArr[5] = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = t40Var;
        lVar.f66575b = new u40();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_getbulkbuyshareinfo";
        lVar.f66577d = 21104;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new xy.k(qVar, context));
    }

    @Override // zx.n
    public JSONObject d(int i16, Context context, JSONObject data, a2 envHandler) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(envHandler, "envHandler");
        com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.l) envHandler;
        AppBrandSysConfigWC appBrandSysConfigWCI0 = lVar.f76069a.I0().i0();
        AppBrandInitConfigWC appBrandInitConfigWCA0 = lVar.f76069a.I0().a0();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sourceAppID", appBrandSysConfigWCI0.f258267e);
        jSONObject.put("sourceAppName", appBrandSysConfigWCI0.f258266d);
        jSONObject.put("sourceUsername", appBrandInitConfigWCA0.f28810x);
        jSONObject.put("sourceVersion", appBrandSysConfigWCI0.f258277r.pkgVersion);
        jSONObject.put("sourceBrandIconUrl", appBrandSysConfigWCI0.f258268f);
        jSONObject.put("sourceMD5", appBrandSysConfigWCI0.f258277r.f71012md5);
        jSONObject.put("sourcePkgType", appBrandSysConfigWCI0.f258277r.f71036d);
        return jSONObject;
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
