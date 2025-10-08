package yg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f436536a;

    /* renamed from: b, reason: collision with root package name */
    public final List f436537b;

    public x0(List list) {
        this.f436536a = list;
        this.f436537b = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f436537b.add(new int[((int[]) it.next()).length]);
        }
    }

    public boolean a(dh.n1 n1Var) {
        List list = this.f436536a;
        if (list.size() != n1Var.g()) {
            return false;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (((int[]) list.get(i16)).length != n1Var.i(n1Var.f(i16))) {
                return false;
            }
        }
        return true;
    }
}
