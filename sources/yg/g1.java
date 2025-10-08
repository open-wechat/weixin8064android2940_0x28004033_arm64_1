package yg;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class g1 extends o2 {
    public g1(j1 j1Var, j1 j1Var2, j1 j1Var3) {
        super(j1Var2, j1Var3);
    }

    @Override // yg.o2
    public d3 a() {
        f1 f1Var;
        j1 j1Var = new j1();
        j1 j1Var2 = (j1) this.f436475b;
        if (j1Var2.f436414d.size() > 0) {
            j1Var.f436415e = new ArrayList();
            for (f1 f1Var2 : j1Var2.f436414d) {
                Iterator it = ((j1) this.f436474a).f436414d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        f1Var = null;
                        break;
                    }
                    f1Var = (f1) it.next();
                    if (f1Var.f436377f == f1Var2.f436377f) {
                        break;
                    }
                }
                if (f1Var == null) {
                    f1Var = new f1();
                    f1Var.f436377f = f1Var2.f436377f;
                    f1Var.f436378g = f1Var2.f436378g;
                    f1Var.f436376e = new ArrayList(f1Var2.f436376e.size());
                    Iterator it5 = f1Var2.f436376e.iterator();
                    while (it5.hasNext()) {
                        f1Var.f436376e.add(y2.a(new long[((y2) it5.next()).f436550a.size()]));
                    }
                }
                f1Var2.getClass();
                j1Var.f436415e.add(new e1(f1Var2, f1Var, f1Var2));
            }
        }
        return j1Var;
    }
}
