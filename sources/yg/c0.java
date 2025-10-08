package yg;

import android.content.Context;

/* loaded from: classes11.dex */
public class c0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f436307a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f436308b;

    public c0(c1 c1Var, o3 o3Var) {
        this.f436308b = c1Var;
        this.f436307a = o3Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        l3 l3Var;
        c1 c1Var = this.f436308b;
        Context contextD = c1Var.f436319k.d();
        this.f436307a.getClass();
        dh.v1 v1VarA = dh.x1.a(contextD);
        if (v1VarA == null) {
            l3Var = null;
        } else {
            l3 l3Var2 = new l3();
            l3Var2.f436436d = x2.b(Long.valueOf(v1VarA.f211457a));
            l3Var2.f436437e = x2.b(Long.valueOf(v1VarA.f211458b));
            l3Var2.f436438f = x2.b(Long.valueOf(v1VarA.f211459c));
            l3Var2.f436439g = x2.b(Long.valueOf(v1VarA.f211460d));
            l3Var = l3Var2;
        }
        if (l3Var != null) {
            w0 w0Var = c1Var.f436324p;
            w0Var.f436523a++;
            w0Var.f436524b += ((Long) l3Var.f436436d.f436542a).longValue();
            w0Var.f436525c += ((Long) l3Var.f436437e.f436542a).longValue();
            w0Var.f436526d += ((Long) l3Var.f436438f.f436542a).longValue();
            w0Var.f436527e += ((Long) l3Var.f436439g.f436542a).longValue();
        }
        return 0;
    }
}
