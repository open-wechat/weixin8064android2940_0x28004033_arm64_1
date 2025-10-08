package yt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class a2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f439237d = 0;

    public a2(b2 b2Var, z1 z1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f439237d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f439237d;
        this.f439237d = i16 + 1;
        if (i16 == 0) {
            return ht.l0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
