package zx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import ox.r1;
import ox.s1;
import ox.u1;
import ox.v1;
import ox.x1;
import ox.y1;
import ux.d1;
import ux.y0;

/* loaded from: classes4.dex */
public final class p implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447817e;
    }

    @Override // zx.n
    public void c(int i16, Context context, JSONObject data, y1 callback, JSONObject jSONObject) {
        u1 u1Var;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        ((d1) ((x1) bv4.n0.c(x1.class))).getClass();
        m2.j("MicroMsg.EcsGiftService", "handleJsApiNotifyPaySuc data:" + data, null);
        String strOptString = data.optString("ticket");
        long jF1 = x8.F1(data.optString("orderId"), 0L);
        int iOptInt = data.optInt("recipientType", -1);
        int i17 = uy.c.f376844a;
        if (iOptInt >= 3) {
            callback.c(new JSONObject());
            return;
        }
        s1 s1Var = (s1) bv4.n0.c(s1.class);
        int i18 = uy.d.f376845a;
        ((ux.s0) s1Var).aa(5, "");
        y0 y0Var = (y0) ((v1) bv4.n0.c(v1.class));
        y0Var.aa();
        m2.j("MicroMsg.EcsGiftSendSessionMgr", "getSendGiftSessionInfoByTicket ticket:" + strOptString, null);
        if (y0Var.da(strOptString)) {
            u1 u1Var2 = (u1) y0Var.ma().get(strOptString);
            m2.j("MicroMsg.EcsGiftSendSessionMgr", "getSendGiftSessionInfoByTicket ticket:" + strOptString + ", orderId: " + jF1 + ", currentOrderId:" + (u1Var2 != null ? Long.valueOf(u1Var2.f322807d) : null), null);
            u1Var = (u1) y0Var.ma().get(strOptString);
        } else {
            u1Var = null;
        }
        if (u1Var == null) {
            m2.e("MicroMsg.EcsGiftService", "handleJsApiNotifyPaySuc sendSessionInfo null ticket:" + strOptString + ", orderId:" + jF1, null);
            callback.a();
            return;
        }
        boolean z16 = data.optInt("isJumpChatting", 1) == 1;
        m2.j("MicroMsg.EcsGiftService", "handleJsApiNotifyPaySuc endSendGiftSession needJump:" + z16, null);
        y0 y0Var2 = (y0) ((v1) bv4.n0.c(v1.class));
        y0Var2.aa();
        m2.j("MicroMsg.EcsGiftSendSessionMgr", "endSendGiftSession ticket:" + strOptString, null);
        kotlin.jvm.internal.m0.c(y0Var2.ma()).remove(strOptString);
        r1 r1Var = (r1) bv4.n0.c(r1.class);
        String str = u1Var.f322806c;
        String str2 = u1Var.f322805b;
        ux.o0 o0Var = (ux.o0) r1Var;
        o0Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new ux.j0(o0Var, str, str2, z16), "MicroMsg.EcsGiftMsgService");
        callback.c(new JSONObject());
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
