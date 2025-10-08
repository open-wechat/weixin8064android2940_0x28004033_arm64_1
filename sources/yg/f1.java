package yg;

import android.os.Process;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class f1 extends d3 {

    /* renamed from: d */
    public List f436375d = Collections.emptyList();

    /* renamed from: e */
    public List f436376e = Collections.emptyList();

    /* renamed from: f */
    public int f436377f = Process.myPid();

    /* renamed from: g */
    public String f436378g = dh.m.s();

    @Override // yg.d3
    public o2 a(d3 d3Var) {
        return new e1(this, (f1) d3Var, this);
    }

    public double b(dh.n1 n1Var) {
        double d16 = 0.0d;
        if (!n1Var.l()) {
            return 0.0d;
        }
        for (int i16 = 0; i16 < this.f436375d.size(); i16++) {
            List list = ((y2) this.f436375d.get(i16)).f436550a;
            for (int i17 = 0; i17 < list.size(); i17++) {
                d16 += n1Var.d(n1Var.f(i16), i17) * ((((Long) ((x2) list.get(i17)).f436542a).longValue() * 10.0d) / 3600000.0d);
            }
        }
        return d16;
    }

    public double c(dh.n1 n1Var, long j16) {
        double d16 = 0.0d;
        if (!n1Var.l()) {
            return 0.0d;
        }
        Iterator it = this.f436376e.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            Iterator it5 = ((y2) it.next()).f436550a.iterator();
            while (it5.hasNext()) {
                jLongValue += ((Long) ((x2) it5.next()).f436542a).longValue();
            }
        }
        for (int i16 = 0; i16 < this.f436376e.size(); i16++) {
            List list = ((y2) this.f436376e.get(i16)).f436550a;
            for (int i17 = 0; i17 < list.size(); i17++) {
                d16 += n1Var.d(i16, i17) * ((((((Long) ((x2) list.get(i17)).f436542a).longValue() / jLongValue) * j16) * 10.0d) / 3600000.0d);
            }
        }
        return d16;
    }
}
