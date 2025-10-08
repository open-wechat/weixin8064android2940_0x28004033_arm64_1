package zt;

import bu0.x2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import java.util.ArrayList;
import java.util.HashMap;
import nt0.s9;
import r53.i3;
import r53.z3;

/* loaded from: classes7.dex */
public class g implements z3 {
    /* JADX WARN: Removed duplicated region for block: B:162:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:267:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f2  */
    @Override // r53.z3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d0(com.tencent.mm.storage.i8 r27, com.tencent.mm.storage.p3 r28, boolean r29, s53.d0 r30) {
        /*
            Method dump skipped, instructions count: 1536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zt.g.d0(com.tencent.mm.storage.i8, com.tencent.mm.storage.p3, boolean, s53.d0):void");
    }

    @Override // r53.z3
    public void j(i8 i8Var, s53.d0 d0Var, boolean[] zArr) {
        ((bu0.b1) bv4.n0.c(bu0.b1.class)).da().getClass();
    }

    @Override // r53.z3
    public void r0(i8 i8Var, p3 p3Var, boolean z16, s53.d0 d0Var) {
        ((bu0.b1) bv4.n0.c(bu0.b1.class)).da().getClass();
        if (d0Var == null) {
            m2.e("MicroMsg.BizConversationStorage", "compose notifyInfo is null", null);
            return;
        }
        String username = d0Var.f351944a;
        if (z16) {
            if (i8Var != null && i8Var.J0() != 1 && (s9.g(i8Var) & 1) != 0) {
                m2.j("MicroMsg.BizConversationStorage", "create a temp session conversation.", null);
                p3Var.f2(4194304);
            }
            if (i8Var != null && bu0.z.f(username)) {
                m2.j("MicroMsg.BizConversationStorage", "create a bitChat conversation.", null);
                p3Var.f2(8388608);
            }
        } else {
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(username, true);
            if (d3VarN != null && d3VarN.o2() && !d3VarN.u2() && i8Var != null && i8Var.J0() != 1 && !p3Var.g2(4194304) && (p3Var.F0() < x2.hb() || (s9.g(i8Var) & 1) != 0)) {
                p3Var.f2(4194304);
                m2.j("MicroMsg.BizConversationStorage", "onNotifyChange is old temp session, %s", username);
            }
            if (i8Var != null && bu0.z.f(username)) {
                m2.j("MicroMsg.BizConversationStorage", "onNotifyChange a bitChat conversation, %s", username);
                p3Var.f2(8388608);
            }
        }
        ArrayList arrayList = d0Var.f351946c;
        if (arrayList.isEmpty() || arrayList.get(0) == null) {
            return;
        }
        p3Var.P1(((i8) arrayList.get(0)).J0());
        if (d0Var.f351945b.equals("insert")) {
            p3Var.L1 = (i8) arrayList.get(arrayList.size() - 1);
            if (!bu0.z.l(username) || arrayList.get(arrayList.size() - 1) == null) {
                return;
            }
            long msgId = ((i8) arrayList.get(arrayList.size() - 1)).getMsgId();
            xi1.r rVar = xi1.r.f424013a;
            kotlin.jvm.internal.o.g(username, "username");
            ((HashMap) xi1.r.f424015c).put(username, Long.valueOf(msgId));
            m2.j("MicroMsg.BrandServiceConversationReporter", username + " receive new message, msgId=" + msgId, null);
        }
    }
}
