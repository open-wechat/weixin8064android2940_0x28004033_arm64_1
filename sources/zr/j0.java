package zr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447079d = 0;

    public j0(k0 k0Var, i0 i0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447079d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447079d;
        this.f447079d = i16 + 1;
        if (i16 == 0) {
            return b4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
