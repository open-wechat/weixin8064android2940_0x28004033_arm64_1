package yg;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class z0 implements dh.t0 {

    /* renamed from: a */
    public final /* synthetic */ c1 f436560a;

    /* renamed from: b */
    public final /* synthetic */ a1 f436561b;

    /* renamed from: c */
    public final /* synthetic */ dh.n1 f436562c;

    /* renamed from: d */
    public final /* synthetic */ Map f436563d;

    public z0(b1 b1Var, c1 c1Var, a1 a1Var, dh.n1 n1Var, Map map) {
        this.f436560a = c1Var;
        this.f436561b = a1Var;
        this.f436562c = n1Var;
        this.f436563d = map;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        a1 a1Var;
        dh.n1 n1Var;
        o2 o2Var = (o2) obj;
        c1 c1Var = this.f436560a;
        xg.f0 f0Var = c1Var.f436319k;
        if (f0Var == null) {
            return;
        }
        Iterator it = ((j1) o2Var.f436476c).f436415e.iterator();
        double dF = 0.0d;
        double dF2 = 0.0d;
        while (true) {
            boolean zHasNext = it.hasNext();
            a1Var = this.f436561b;
            n1Var = this.f436562c;
            if (!zHasNext) {
                break;
            }
            f1 f1Var = (f1) ((o2) it.next()).f436476c;
            long jA = a1Var.a(f1Var.f436378g);
            dF2 += bh.i.f(n1Var, jA) + bh.i.i(n1Var, f1Var, jA, false) + bh.i.l(n1Var, f1Var, jA, false);
        }
        Double dValueOf = Double.valueOf(dF2);
        Map map = this.f436563d;
        map.put("power-cpu-uidDiff", dValueOf);
        if (f0Var.f423264d.D) {
            Iterator it5 = ((j1) o2Var.f436476c).f436415e.iterator();
            while (it5.hasNext()) {
                f1 f1Var2 = (f1) ((o2) it5.next()).f436476c;
                long jA2 = a1Var.a(f1Var2.f436378g);
                dF += bh.i.f(n1Var, jA2) + bh.i.i(n1Var, f1Var2, jA2, true) + bh.i.l(n1Var, f1Var2, jA2, true);
            }
            map.put("power-cpu-uidDiffScale", Double.valueOf(dF));
            c1Var.u(f1.class, new y0(this));
        }
    }
}
