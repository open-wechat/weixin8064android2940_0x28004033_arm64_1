package yr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class i1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f438870d = 0;

    public i1(j1 j1Var, h1 h1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f438870d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f438870d;
        this.f438870d = i16 + 1;
        if (i16 == 0) {
            return xr.l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
