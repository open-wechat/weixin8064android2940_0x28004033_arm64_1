package yt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f439258d = 0;

    public e2(f2 f2Var, d2 d2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f439258d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f439258d;
        this.f439258d = i16 + 1;
        if (i16 == 0) {
            return av.b2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
