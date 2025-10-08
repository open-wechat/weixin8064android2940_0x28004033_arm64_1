package yt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f439286d = 0;

    public o1(p1 p1Var, n1 n1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f439286d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f439286d;
        this.f439286d = i16 + 1;
        if (i16 == 0) {
            return av.q.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
