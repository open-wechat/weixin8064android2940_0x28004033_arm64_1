package yt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f439295d = 0;

    public s1(t1 t1Var, r1 r1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f439295d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f439295d;
        this.f439295d = i16 + 1;
        if (i16 == 0) {
            return xt.z.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
