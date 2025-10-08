package zr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447010d = 0;

    public b0(c0 c0Var, a0 a0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447010d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447010d;
        this.f447010d = i16 + 1;
        if (i16 == 0) {
            return v3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
