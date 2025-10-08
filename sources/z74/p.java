package z74;

import b94.e2;
import f74.v4;
import gf5.hc0;
import gf5.jc0;
import java.util.Iterator;
import vj.ja;
import vj.ka;

/* loaded from: classes9.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f442509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f442510e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f442511f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jc0 f442512g;

    public p(q qVar, hc0 hc0Var, int i16, int i17, jc0 jc0Var) {
        this.f442509d = qVar;
        this.f442510e = i16;
        this.f442511f = i17;
        this.f442512g = jc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e2 e2VarJ0;
        b0 b0Var;
        e2 e2VarJ02;
        jc0 jc0Var = this.f442512g;
        s sVar = this.f442509d.f442515e;
        b0 b0Var2 = sVar.f442539c;
        a84.c cVarO0 = b0Var2 != null ? b0Var2.o0() : null;
        int i16 = this.f442511f;
        if (cVarO0 != null) {
            int i17 = sVar.f442537a;
            int i18 = this.f442510e;
            if (i18 != i17) {
                ja jaVar = ka.f383150e;
                if ((i18 == 2 || (i17 == 3 && i18 == 1)) && (b0Var = sVar.f442539c) != null && (e2VarJ02 = b0Var.j0()) != null) {
                    o74.r.f317237d.getClass();
                    o74.i.f317223a.b(e2VarJ02);
                }
                sVar.f442537a = i18;
            }
            if (i16 != sVar.f442538b) {
                Iterator it = sVar.f442541e.iterator();
                while (it.hasNext()) {
                    ((t) it.next()).x(cVarO0, i16);
                }
                a aVar = b.f442414b;
                int i19 = v4.i(i16);
                if (i19 >= 0) {
                    aVar.c(cVarO0.i(), cVarO0.g(), i19, jc0Var);
                }
                sVar.f442538b = i16;
            }
        }
        b0 b0Var3 = sVar.f442539c;
        if (b0Var3 == null || (e2VarJ0 = b0Var3.j0()) == null) {
            return;
        }
        if (i16 == 3) {
            o74.r.f317237d.getClass();
            o74.i.f317223a.e(e2VarJ0, true);
        } else if (i16 == 4 || i16 == 5 || i16 == 6 || i16 == 11 || i16 == 12) {
            o74.r.f317237d.getClass();
            o74.i.f317223a.e(e2VarJ0, true);
        }
    }
}
