package zd2;

import android.view.ViewGroup;
import dz0.ra;
import qb2.nc;
import wq4.d62;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f444075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d62 f444076e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, d62 d62Var) {
        super(0);
        this.f444075d = wVar;
        this.f444076e = d62Var;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f444075d;
        h hVar = wVar.f444285p;
        if (hVar != null) {
            hVar.B = System.currentTimeMillis();
            hVar.getPlayer().a(false);
        }
        h hVar2 = wVar.f444285p;
        d62 d62Var = this.f444076e;
        if (hVar2 != null) {
            hVar2.setOnVideoError(new q(wVar, d62Var));
        }
        h hVar3 = wVar.f444285p;
        if (hVar3 != null) {
            hVar3.setOnVideoComplete(new r(wVar, d62Var));
        }
        h hVar4 = wVar.f444285p;
        if (hVar4 != null) {
            hVar4.setOnProgressChange(new s(wVar));
        }
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        ei0.v0 v0Var = nc.f334685c;
        h hVar5 = wVar.f444285p;
        if (hVar5 != null) {
            hVar5.setOnVideoSizeChange(wVar.f444289t);
        }
        qi0.n nVarM = v0Var != null ? v0Var.M() : null;
        if (nVarM != null) {
            h hVar6 = wVar.f444285p;
            Object parent = hVar6 != null ? hVar6.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(wVar.f444285p);
            }
            h hVar7 = wVar.f444285p;
            if (hVar7 != null) {
                nVarM.d(hVar7);
            }
        }
        return oh5.f0.f319900a;
    }
}
