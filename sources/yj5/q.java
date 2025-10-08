package yj5;

import java.util.Iterator;
import java.util.List;
import kk5.d3;
import kk5.n2;
import kk5.o0;
import kk5.r2;
import kk5.z0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f437464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar) {
        super(0);
        this.f437464d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = true;
        s sVar = this.f437464d;
        z0 z0VarK = sVar.h().k("Comparable").k();
        kotlin.jvm.internal.o.f(z0VarK, "getDefaultType(...)");
        List listK = ph5.c0.k(r2.d(z0VarK, ph5.b0.c(new n2(d3.f291135g, sVar.f437469d)), null, 2, null));
        v0 v0Var = sVar.f437467b;
        kotlin.jvm.internal.o.g(v0Var, "<this>");
        z0[] z0VarArr = new z0[4];
        qi5.o oVarH = v0Var.h();
        oVarH.getClass();
        z0 z0VarT = oVarH.t(qi5.r.f337510p);
        if (z0VarT == null) {
            qi5.o.a(59);
            throw null;
        }
        z0VarArr[0] = z0VarT;
        qi5.o oVarH2 = v0Var.h();
        oVarH2.getClass();
        z0 z0VarT2 = oVarH2.t(qi5.r.f337512r);
        if (z0VarT2 == null) {
            qi5.o.a(60);
            throw null;
        }
        z0VarArr[1] = z0VarT2;
        qi5.o oVarH3 = v0Var.h();
        oVarH3.getClass();
        z0 z0VarT3 = oVarH3.t(qi5.r.f337508n);
        if (z0VarT3 == null) {
            qi5.o.a(57);
            throw null;
        }
        z0VarArr[2] = z0VarT3;
        qi5.o oVarH4 = v0Var.h();
        oVarH4.getClass();
        z0 z0VarT4 = oVarH4.t(qi5.r.f337509o);
        if (z0VarT4 == null) {
            qi5.o.a(58);
            throw null;
        }
        z0VarArr[3] = z0VarT4;
        List listI = ph5.c0.i(z0VarArr);
        if (!listI.isEmpty()) {
            Iterator it = listI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!(!sVar.f437468c.contains((o0) it.next()))) {
                    z16 = false;
                    break;
                }
            }
        }
        if (!z16) {
            z0 z0VarK2 = sVar.h().k("Number").k();
            if (z0VarK2 == null) {
                qi5.o.a(56);
                throw null;
            }
            listK.add(z0VarK2);
        }
        return listK;
    }
}
