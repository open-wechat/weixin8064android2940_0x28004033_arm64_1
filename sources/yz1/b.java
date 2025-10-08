package yz1;

import wq4.wk0;

/* loaded from: classes15.dex */
public abstract class b {
    public static final wk0 a(a appBrandItem) {
        kotlin.jvm.internal.o.g(appBrandItem, "appBrandItem");
        wk0 wk0Var = new wk0();
        wk0Var.f413500d = appBrandItem.u();
        wk0Var.f413501e = appBrandItem.getAppid();
        wk0Var.f413502f = appBrandItem.p();
        wk0Var.f413503g = appBrandItem.getIconUrl();
        wk0Var.f413504h = appBrandItem.getType();
        wk0Var.f413505i = appBrandItem.o();
        wk0Var.f413506m = appBrandItem.s();
        wk0Var.f413507n = appBrandItem.w();
        wk0Var.f413508o = appBrandItem.k();
        wk0Var.f413509p = appBrandItem.t();
        wk0Var.f413512s = appBrandItem.r();
        wk0Var.f413510q = appBrandItem.m();
        wk0Var.f413511r = appBrandItem.getSubType();
        return wk0Var;
    }

    public static final a b(wk0 originAppBrand) {
        kotlin.jvm.internal.o.g(originAppBrand, "originAppBrand");
        a aVar = new a();
        aVar.K(originAppBrand.f413500d);
        aVar.x(originAppBrand.f413501e);
        aVar.C(originAppBrand.f413502f);
        aVar.z(originAppBrand.f413503g);
        aVar.J(originAppBrand.f413504h);
        aVar.B(originAppBrand.f413505i);
        aVar.E(originAppBrand.f413506m);
        aVar.L(originAppBrand.f413507n);
        aVar.y(originAppBrand.f413508o);
        aVar.H(originAppBrand.f413509p);
        aVar.D(originAppBrand.f413512s);
        aVar.A(originAppBrand.f413510q);
        aVar.G(originAppBrand.f413511r);
        return aVar;
    }
}
