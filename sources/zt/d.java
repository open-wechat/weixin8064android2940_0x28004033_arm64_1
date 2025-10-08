package zt;

import bu0.x2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.n7;
import com.tencent.mm.storage.o7;
import com.tencent.mm.storage.p3;
import gu.g2;
import r53.i3;

/* loaded from: classes7.dex */
public class d implements n7 {
    @Override // com.tencent.mm.storage.n7
    public void c(p3 p3Var, o7 o7Var) {
        String strL1;
        d3 d3VarN;
        Object obj = x2.A;
        if (p3Var == null || x8.K0(p3Var.l1()) || (d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n((strL1 = p3Var.l1()), true)) == null || !d3VarN.o2() || d3.q4(strL1)) {
            return;
        }
        vj.o oVarG1 = x2.Ka().g1(strL1);
        if (oVarG1.systemRowid == -1) {
            m2.j("MicroMsg.SubCoreBiz", "onMsgChangeNotify: no bizInfo", null);
            return;
        }
        if (oVarG1.O0()) {
            if (oVarG1.K0(false) == null) {
                p3Var.W1(null);
                m2.e("MicroMsg.SubCoreBiz", "getExtInfo() == null", null);
                return;
            }
            if (oVarG1.K0(false).d() == null) {
                p3Var.W1(null);
                m2.e("MicroMsg.SubCoreBiz", "enterpriseBizInfo == null", null);
                return;
            }
            String strG0 = oVarG1.G0();
            if (strG0 == null) {
                strG0 = "";
            }
            p3Var.W1(strG0);
            if (x8.K0(oVarG1.G0())) {
                m2.s("MicroMsg.SubCoreBiz", "Enterprise belong is null:%s", p3Var.l1());
                return;
            }
            return;
        }
        if (oVarG1.V0() || oVarG1.P0() || d3.c4(strL1)) {
            p3Var.W1(null);
        } else {
            p3Var.W1("officialaccounts");
        }
        if (d3VarN.p2()) {
            if (((g2) ((iu.j) bv4.n0.c(iu.j.class))).fa(d3VarN.h1())) {
                ((g2) ((iu.j) bv4.n0.c(iu.j.class))).getClass();
                if (!gu.r.f256012a.e()) {
                    p3Var.W1(null);
                } else if (!d3VarN.z2()) {
                    p3Var.W1("service_officialaccounts");
                } else if ("service_officialaccounts".equals(p3Var.Z0())) {
                    ((u1) ((i3) rg0.j1.s(i3.class))).ga().O(strL1);
                }
            }
        }
    }
}
