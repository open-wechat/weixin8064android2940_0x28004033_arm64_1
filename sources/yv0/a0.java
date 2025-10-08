package yv0;

import bv4.n0;
import com.tencent.mm.autogen.events.LbsSayHiEvent;
import com.tencent.mm.autogen.events.RadarSayHiMsgEvent;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.i1;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.m9;
import com.tencent.mm.storage.n9;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q6;
import com.tencent.mm.storage.t6;
import com.tencent.mm.storage.w7;
import com.tencent.mm.storage.x7;
import dl.kp;
import dl.oi;
import nt0.g9;
import nt0.n8;
import nt0.w1;
import nt0.w6;
import r53.i3;
import rt.c0;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class a0 implements i1 {
    @Override // com.tencent.mm.modelbase.t0
    public void S6(r0 r0Var) {
    }

    @Override // com.tencent.mm.modelbase.t0
    public q0 v5(p0 p0Var) {
        int i16;
        int i17;
        b4 b4Var = p0Var.f66635a;
        String strG = j1.g(b4Var.f395284e);
        if (!"fmessage".equals(strG) && b4Var.f395286g != 37) {
            return null;
        }
        String strG2 = j1.g(b4Var.f395287h);
        h8 h8VarF = h8.f(strG2);
        String strS = w1.s();
        String str = h8VarF.f183435a;
        if (str != null && str.equals(strS)) {
            m2.e("MicroMsg.VerifyMessageExtension", "fromUserName is self, simply drop this msg", null);
            return null;
        }
        com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
        q0Var.f66410a = h8VarF.f183435a;
        q0Var.f66411b = 3;
        q0Var.f66415f = 1;
        q0Var.f66418i = -1;
        q0Var.f66414e = h8VarF.f183455u;
        q0Var.f66413d = h8VarF.f183456v;
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        b1.ma().x0(q0Var);
        if (!x8.K0(h8VarF.f183435a)) {
            int i18 = h8VarF.f183442h;
            if (i18 == 18) {
                w7 w7Var = new w7();
                w7Var.field_content = j1.g(b4Var.f395287h);
                w7Var.field_createtime = x8.i1();
                w7Var.field_imgpath = "";
                w7Var.field_sayhicontent = h8VarF.f183440f;
                w7Var.field_sayhiuser = h8VarF.f183435a;
                w7Var.field_scene = h8VarF.f183442h;
                int i19 = b4Var.f395288i;
                if (i19 <= 3) {
                    i19 = 3;
                }
                w7Var.field_status = i19;
                w7Var.field_svrid = b4Var.f395294r;
                w7Var.field_talker = j1.g(b4Var.f395284e);
                w7Var.field_type = b4Var.f395286g;
                w7Var.field_isSend = 0;
                w7Var.field_sayhiencryptuser = h8VarF.f183458x;
                w7Var.field_ticket = h8VarF.f183454t;
                w7Var.field_flag = 1;
                ((x7) ((u1) ((i3) rg0.j1.s(i3.class))).Ca()).insert(w7Var);
                c0 c0Var = (c0) n0.c(c0.class);
                String str2 = w7Var.field_sayhiencryptuser;
                ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
                com.tencent.mm.modelavatar.g.f(str2, 3);
                n8.b().q().w(73729, 1);
                d3 d3VarN = ((o3) n8.b().r()).n(h8VarF.f183458x, true);
                if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                    ((w6) nt0.x7.a()).a(h8VarF.f183458x, null, new z(this, h8VarF));
                } else {
                    String strH1 = d3VarN.h1();
                    if (strH1 != null && !d3.u4(strH1)) {
                        d3VarN.c2(h8VarF.f183458x);
                        d3VarN.P1(null);
                        ((o3) n8.b().r()).o0(strH1, d3VarN);
                    }
                    LbsSayHiEvent lbsSayHiEvent = new LbsSayHiEvent();
                    String str3 = h8VarF.f183458x;
                    oi oiVar = lbsSayHiEvent.f51811g;
                    oiVar.f213767a = str3;
                    oiVar.f213768b = 1;
                    lbsSayHiEvent.e();
                }
                return null;
            }
            if (g9.y(i18)) {
                m9 m9Var = new m9();
                m9Var.field_content = j1.g(b4Var.f395287h);
                m9Var.field_createtime = x8.i1();
                m9Var.field_imgpath = "";
                m9Var.field_sayhicontent = h8VarF.f183440f;
                m9Var.field_sayhiuser = h8VarF.f183435a;
                m9Var.field_scene = h8VarF.f183442h;
                int i26 = b4Var.f395288i;
                if (i26 <= 3) {
                    i26 = 3;
                }
                m9Var.field_status = i26;
                m9Var.field_svrid = b4Var.f395294r;
                m9Var.field_talker = j1.g(b4Var.f395284e);
                m9Var.field_type = b4Var.f395286g;
                m9Var.field_isSend = 0;
                ((n9) ((u1) ((i3) rg0.j1.s(i3.class))).Pa()).insert(m9Var);
                c0 c0Var2 = (c0) n0.c(c0.class);
                String str4 = m9Var.field_sayhiuser;
                ((com.tencent.mm.feature.avatar.w) c0Var2).getClass();
                com.tencent.mm.modelavatar.g.f(str4, 3);
                n8.b().q().w(73730, 1);
                return null;
            }
            if (h8VarF.f183442h == 48) {
                RadarSayHiMsgEvent radarSayHiMsgEvent = new RadarSayHiMsgEvent();
                kp kpVar = radarSayHiMsgEvent.f51989g;
                kpVar.f213431a = strG2;
                kpVar.getClass();
                radarSayHiMsgEvent.e();
            }
        }
        t6 t6Var = new t6();
        t6Var.field_createTime = v.a(strG, b4Var.f395291o);
        if (b4Var.f395288i == 4) {
            i17 = 2;
            i16 = 0;
        } else {
            i16 = 0;
            i17 = 0;
        }
        t6Var.field_isSend = i17 + i16;
        t6Var.field_msgContent = j1.g(b4Var.f395287h);
        t6Var.field_svrId = b4Var.f395294r;
        t6Var.field_talker = h8VarF.f183435a;
        d3 d3VarN2 = ((o3) n8.b().r()).n(h8VarF.f183460z, true);
        if (d3VarN2 != null && ((int) d3VarN2.f61774x2) != -1) {
            t6Var.field_chatroomName = h8VarF.f183460z;
        }
        int i27 = h8VarF.f183457w;
        if (i27 == 2) {
            t6Var.field_type = 1;
        } else if (i27 == 5) {
            t6Var.field_type = 2;
        } else if (i27 != 6) {
            t6Var.field_type = 1;
        } else {
            t6Var.field_type = 3;
        }
        if (x8.K0(h8VarF.f183458x)) {
            m2.e("MicroMsg.VerifyMessageExtension", "it should not go in here", null);
            q6 q6VarG0 = w.aa().G0(t6Var.field_talker);
            if (q6VarG0 != null) {
                String str5 = q6VarG0.field_talker;
                t6Var.field_encryptTalker = str5;
                t6Var.field_talker = str5;
            }
            w.da().x0(t6Var);
            w.da().insert(t6Var);
        } else {
            t6Var.field_encryptTalker = h8VarF.f183458x;
            w.da().x0(t6Var);
            w.da().insert(t6Var);
        }
        return null;
    }
}
