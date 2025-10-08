package yt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f439234d = 0;

    public a0(b0 b0Var, z zVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f439234d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f439234d;
        this.f439234d = i16 + 1;
        if (i16 == 0) {
            return rj1.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
