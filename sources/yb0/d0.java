package yb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class d0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433510d = 0;

    public d0(e0 e0Var, c0 c0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433510d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433510d;
        this.f433510d = i16 + 1;
        if (i16 == 0) {
            return xb0.g3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
