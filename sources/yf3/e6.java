package yf3;

import co.a;

/* loaded from: classes7.dex */
public class e6 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f435512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h6 f435513e;

    public e6(h6 h6Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f435513e = h6Var;
        this.f435512d = r3Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vj.o oVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetMiniShopHelper", "onSceneEnd, errType: %d, errCode: %d, errMsg: %s, scene: %d", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (n1Var instanceof com.tencent.mm.pluginsdk.model.a3) {
            rg0.j1.d().s(30, this);
            h6 h6Var = this.f435513e;
            if (i16 == 0 && i17 == 0) {
                String strL = ((com.tencent.mm.pluginsdk.model.a3) n1Var).L();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetMiniShopHelper", "onSceneEnd, respUsername: " + strL, null);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_579db1f2cf89", true);
                h6Var.getClass();
                if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetMiniShopHelper", "updateContact, contact: %s, respUsername: %s", d3VarN, strL);
                } else {
                    if (com.tencent.mm.storage.d3.u4(d3VarN.h1())) {
                        String strH1 = d3VarN.h1();
                        if (strH1 == null) {
                            strH1 = "";
                        }
                        ((nt0.n0) ((vj.u6) bv4.n0.c(vj.u6.class))).getClass();
                        oVarB = bu0.z.b(strH1);
                        if (oVarB == null) {
                            oVarB.field_username = strL;
                        }
                        ((nt0.n0) ((vj.u6) bv4.n0.c(vj.u6.class))).getClass();
                        bu0.x2.Ka().e(strH1);
                        d3VarN.P1(strH1);
                    } else {
                        oVarB = null;
                    }
                    d3VarN.c2(strL);
                    if (((int) d3VarN.f61774x2) == 0) {
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().i0(d3VarN);
                    }
                    if (((int) d3VarN.f61774x2) <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactWidgetMiniShopHelper", "updateContact, insert contact fail", null);
                    } else {
                        nt0.b2.k0(d3VarN);
                        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3VarN.h1(), true);
                        if (oVarB != null) {
                            ((nt0.n0) ((vj.u6) bv4.n0.c(vj.u6.class))).getClass();
                            bu0.x2.Ka().insert(oVarB);
                        } else {
                            vj.u6 u6Var = (vj.u6) bv4.n0.c(vj.u6.class);
                            String strH12 = d3VarN2.h1();
                            ((nt0.n0) u6Var).getClass();
                            vj.o oVarB2 = bu0.z.b(strH12);
                            if (oVarB2 == null || oVarB2.Z0()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetMiniShopHelper", "updateBizInfoInNeed, shouldUpdate", null);
                                ((nt0.w6) nt0.x7.a()).f(d3VarN2.h1(), "");
                                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                            } else if (d3VarN2.J4()) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetMiniShopHelper", "updateBizInfoInNeed, last check time:" + d3VarN2.f248406p1, null);
                                ((nt0.w6) nt0.x7.a()).f(d3VarN2.h1(), "");
                                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                            }
                        }
                    }
                }
                vj.u6 u6Var2 = (vj.u6) bv4.n0.c(vj.u6.class);
                String strH13 = d3VarN.h1();
                ((nt0.n0) u6Var2).getClass();
                vj.o oVarB3 = bu0.z.b(strH13);
                if (oVarB3 != null) {
                    ((nt0.n0) ((vj.u6) bv4.n0.c(vj.u6.class))).getClass();
                    bu0.x2.Ka().replace(oVarB3);
                }
                rg0.j1.u().d().w(327825, Boolean.TRUE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ContactWidgetMiniShopHelper", "onSceneEnd, fail", null);
                if (4 == i16 && -24 == i17 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, str, 1).show();
                }
            }
            this.f435512d.dismiss();
            h6Var.d();
        }
    }
}
