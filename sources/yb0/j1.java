package yb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433537d = 0;

    public j1(k1 k1Var, i1 i1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433537d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433537d;
        this.f433537d = i16 + 1;
        if (i16 == 0) {
            return cj4.f.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
