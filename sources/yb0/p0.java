package yb0;

import java.util.Iterator;
import xb0.q3;

/* loaded from: classes5.dex */
public class p0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433562d = 0;

    public p0(q0 q0Var, o0 o0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433562d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433562d;
        this.f433562d = i16 + 1;
        if (i16 == 0) {
            return q3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
