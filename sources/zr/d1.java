package zr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447032d = 0;

    public d1(e1 e1Var, c1 c1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447032d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447032d;
        this.f447032d = i16 + 1;
        if (i16 == 0) {
            return q4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
