package zx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gf5.c50;
import gf5.e50;
import gf5.u4;
import org.json.JSONObject;
import ox.s1;
import ox.u1;
import ox.v1;
import ox.x1;
import ox.y1;
import ux.b1;
import ux.d1;
import ux.y0;
import z30.i;

/* loaded from: classes4.dex */
public final class m implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447816d;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        String str;
        u1 u1Var;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        x1 x1Var = (x1) bv4.n0.c(x1.class);
        l lVar = new l(callback);
        ((d1) x1Var).getClass();
        m2.j("MicroMsg.EcsGiftService", "handleJsApiGiveGift data:" + data, null);
        String strOptString = data.optString("ticket");
        y0 y0Var = (y0) ((v1) bv4.n0.c(v1.class));
        y0Var.aa();
        m2.j("MicroMsg.EcsGiftSendSessionMgr", "getSendGiftSessionRecipientUsernameByTicket passedTicket:" + strOptString + " currentTicket:" + strOptString, null);
        if (!y0Var.da(strOptString) || (u1Var = (u1) y0Var.ma().get(strOptString)) == null || (str = u1Var.f322804a) == null) {
            str = "";
        }
        String strGa = ((y0) ((v1) bv4.n0.c(v1.class))).ga(strOptString);
        int iOptInt = data.optInt("recipientType", -1);
        if (x8.K0(strGa) && iOptInt <= 1) {
            lVar.a();
            return;
        }
        long jF1 = x8.F1(data.optString("orderId"), 0L);
        m2.j("MicroMsg.EcsGiftService", "handleJsApiGiveGift orderId:" + jF1, null);
        c50 c50Var = new c50();
        c50Var.f238801d = jF1;
        boolean[] zArr = c50Var.f238814t;
        zArr[2] = true;
        c50Var.f238804g = data.optString("wishMessage");
        zArr[5] = true;
        c50Var.f238808n = x8.F1(data.optString("participantCount"), 0L);
        zArr[9] = true;
        c50Var.f238812r = data.optInt("lotteryDrawTime", 0);
        zArr[13] = true;
        if (iOptInt == 3) {
            c50Var.b(3);
        } else {
            int iOptInt2 = data.optInt("giveGiftScene", 0);
            if (iOptInt2 == 1) {
                c50Var.b(0);
                c50Var.f238802e = strGa;
                zArr[3] = true;
            } else {
                if (iOptInt2 == 2 || iOptInt2 == 3) {
                    c50Var.b(1);
                    c50Var.f238806i = strGa;
                    zArr[7] = true;
                } else if (iOptInt2 == 4) {
                    c50Var.b(1);
                    c50Var.f238806i = strGa;
                    zArr[7] = true;
                    c50Var.f238802e = str;
                    zArr[3] = true;
                } else if (d3.A4(strGa)) {
                    c50Var.b(1);
                    c50Var.f238806i = strGa;
                    zArr[7] = true;
                } else {
                    c50Var.b(0);
                    c50Var.f238802e = strGa;
                    zArr[3] = true;
                }
            }
        }
        c50Var.f238810p = x8.D1(data.optString("disableReceive"), 0);
        zArr[11] = true;
        c50Var.f238811q = x8.F1(data.optString("merchantCoverId"), 0L);
        zArr[12] = true;
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("addressInfo");
        if (jSONObjectOptJSONObject != null) {
            u4 u4Var = new u4();
            u4Var.f244873d = jSONObjectOptJSONObject.optString("userName");
            boolean[] zArr2 = u4Var.f244882p;
            zArr2[1] = true;
            u4Var.f244874e = jSONObjectOptJSONObject.optString("postalCode");
            zArr2[2] = true;
            u4Var.f244879m = jSONObjectOptJSONObject.optString("nationalCode");
            zArr2[7] = true;
            u4Var.f244880n = jSONObjectOptJSONObject.optString("telNumber");
            zArr2[8] = true;
            u4Var.f244875f = jSONObjectOptJSONObject.optString("provinceName");
            zArr2[3] = true;
            u4Var.f244876g = jSONObjectOptJSONObject.optString("cityName");
            zArr2[4] = true;
            u4Var.f244877h = jSONObjectOptJSONObject.optString("countyName");
            zArr2[5] = true;
            u4Var.f244878i = !x8.K0(jSONObjectOptJSONObject.optString("detailInfoNew")) ? jSONObjectOptJSONObject.optString("detailInfoNew") : jSONObjectOptJSONObject.optString("detailInfo");
            zArr2[6] = true;
            c50Var.f238803f = u4Var;
            zArr[4] = true;
        }
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = c50Var;
        lVar2.f66575b = new e50();
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/mmec_sendpresent";
        lVar2.f66577d = 16449;
        ((ux.s0) ((s1) bv4.n0.c(s1.class))).aa(1, "");
        ((i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar2.a(), new b1(strOptString, lVar, str, strGa, jF1));
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
