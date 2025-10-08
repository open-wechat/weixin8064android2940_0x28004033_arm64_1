package zt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447351d = 0;

    public j1(k1 k1Var, i1 i1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447351d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447351d;
        this.f447351d = i16 + 1;
        if (i16 == 0) {
            return g0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
