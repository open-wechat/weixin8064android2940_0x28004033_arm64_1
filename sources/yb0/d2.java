package yb0;

import java.util.Iterator;
import xb0.i4;

/* loaded from: classes5.dex */
public class d2 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433513d = 0;

    public d2(e2 e2Var, c2 c2Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433513d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433513d;
        this.f433513d = i16 + 1;
        if (i16 == 0) {
            return i4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
