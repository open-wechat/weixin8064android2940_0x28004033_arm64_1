package yr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f438873d = 0;

    public k0(l0 l0Var, j0 j0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f438873d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f438873d;
        this.f438873d = i16 + 1;
        if (i16 == 0) {
            return xr.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
