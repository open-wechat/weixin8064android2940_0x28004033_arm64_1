package yg;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class e1 extends o2 {
    public e1(f1 f1Var, f1 f1Var2, f1 f1Var3) {
        super(f1Var2, f1Var3);
    }

    @Override // yg.o2
    public d3 a() {
        f1 f1Var = new f1();
        f1 f1Var2 = (f1) this.f436475b;
        f1Var.f436377f = f1Var2.f436377f;
        f1Var.f436378g = f1Var2.f436378g;
        f1 f1Var3 = (f1) this.f436474a;
        if (f1Var3.f436375d.size() != f1Var2.f436375d.size()) {
            f1Var.f436355c = false;
        } else {
            f1Var.f436375d = new ArrayList();
            for (int i16 = 0; i16 < f1Var2.f436375d.size(); i16++) {
                f1Var.f436375d.add(q2.a((y2) f1Var3.f436375d.get(i16), (y2) f1Var2.f436375d.get(i16)));
            }
            f1Var.f436376e = new ArrayList();
            for (int i17 = 0; i17 < f1Var2.f436376e.size(); i17++) {
                f1Var.f436376e.add(q2.a((y2) f1Var3.f436376e.get(i17), (y2) f1Var2.f436376e.get(i17)));
            }
        }
        return f1Var;
    }
}
