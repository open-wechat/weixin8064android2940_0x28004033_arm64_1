package yr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class u1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f438904d = 0;

    public u1(v1 v1Var, t1 t1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f438904d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f438904d;
        this.f438904d = i16 + 1;
        if (i16 == 0) {
            return xr.p.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
