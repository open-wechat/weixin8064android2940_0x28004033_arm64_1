package z4;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class j0 {

    /* renamed from: a */
    public int f441584a;

    /* renamed from: b */
    public int f441585b;

    /* renamed from: c */
    public final ArrayDeque f441586c = new ArrayDeque();

    /* renamed from: d */
    public final e1 f441587d = new e1();

    public final void a(l1 event) {
        kotlin.jvm.internal.o.g(event, "event");
        boolean z16 = event instanceof i1;
        ArrayDeque arrayDeque = this.f441586c;
        int i16 = 0;
        e1 e1Var = this.f441587d;
        if (!z16) {
            if (!(event instanceof f1)) {
                if (event instanceof k1) {
                    k1 k1Var = (k1) event;
                    e1Var.b(k1Var.f441604a, k1Var.f441605b, k1Var.f441606c);
                    return;
                }
                return;
            }
            f1 f1Var = (f1) event;
            x0 x0Var = x0.f441807c;
            a1 a1Var = f1Var.f441481a;
            e1Var.b(a1Var, false, x0Var);
            int iOrdinal = a1Var.ordinal();
            int i17 = f1Var.f441484d;
            if (iOrdinal == 1) {
                this.f441584a = i17;
                int iB = f1Var.b();
                while (i16 < iB) {
                    arrayDeque.removeFirst();
                    i16++;
                }
                return;
            }
            if (iOrdinal != 2) {
                throw new IllegalArgumentException("Page drop type must be prepend or append");
            }
            this.f441585b = i17;
            int iB2 = f1Var.b();
            while (i16 < iB2) {
                arrayDeque.removeLast();
                i16++;
            }
            return;
        }
        i1 i1Var = (i1) event;
        e1Var.getClass();
        a0 combinedLoadStates = i1Var.f441575e;
        kotlin.jvm.internal.o.g(combinedLoadStates, "combinedLoadStates");
        e1Var.f441463a = combinedLoadStates.f441395a;
        e1Var.f441464b = combinedLoadStates.f441396b;
        e1Var.f441465c = combinedLoadStates.f441397c;
        e1Var.f441466d = combinedLoadStates.f441398d;
        e1Var.f441467e = combinedLoadStates.f441399e;
        int iOrdinal2 = i1Var.f441571a.ordinal();
        int i18 = i1Var.f441573c;
        int i19 = i1Var.f441574d;
        List list = i1Var.f441572b;
        if (iOrdinal2 == 0) {
            arrayDeque.clear();
            this.f441585b = i19;
            this.f441584a = i18;
            arrayDeque.addAll(list);
            return;
        }
        if (iOrdinal2 != 1) {
            if (iOrdinal2 != 2) {
                return;
            }
            this.f441585b = i19;
            arrayDeque.addAll(list);
            return;
        }
        this.f441584a = i18;
        int size = list.size() - 1;
        ji5.j jVar = new ji5.j(size, xh5.b.a(size, 0, -1), -1);
        while (jVar.f280347f) {
            arrayDeque.addFirst(list.get(jVar.b()));
        }
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = this.f441586c;
        boolean z16 = !arrayDeque.isEmpty();
        e1 e1Var = this.f441587d;
        if (z16) {
            arrayList.add(i1.f441570g.a(ph5.n0.Q0(arrayDeque), this.f441584a, this.f441585b, e1Var.c()));
        } else {
            z0 z0Var = e1Var.f441466d;
            a1 a1Var = a1.REFRESH;
            y0 y0Var = z0Var.f441847a;
            j1 j1Var = k1.f441603d;
            if (j1Var.a(y0Var, false)) {
                arrayList.add(new k1(a1Var, false, y0Var));
            }
            a1 a1Var2 = a1.PREPEND;
            y0 y0Var2 = z0Var.f441848b;
            if (j1Var.a(y0Var2, false)) {
                arrayList.add(new k1(a1Var2, false, y0Var2));
            }
            a1 a1Var3 = a1.APPEND;
            y0 y0Var3 = z0Var.f441849c;
            if (j1Var.a(y0Var3, false)) {
                arrayList.add(new k1(a1Var3, false, y0Var3));
            }
            z0 z0Var2 = e1Var.f441467e;
            if (z0Var2 != null) {
                y0 y0Var4 = z0Var2.f441847a;
                if (j1Var.a(y0Var4, true)) {
                    arrayList.add(new k1(a1Var, true, y0Var4));
                }
                y0 y0Var5 = z0Var2.f441848b;
                if (j1Var.a(y0Var5, true)) {
                    arrayList.add(new k1(a1Var2, true, y0Var5));
                }
                y0 y0Var6 = z0Var2.f441849c;
                if (j1Var.a(y0Var6, true)) {
                    arrayList.add(new k1(a1Var3, true, y0Var6));
                }
            }
        }
        return arrayList;
    }
}
