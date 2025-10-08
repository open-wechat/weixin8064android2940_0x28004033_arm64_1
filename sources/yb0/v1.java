package yb0;

import java.util.Iterator;
import xb0.e4;

/* loaded from: classes5.dex */
public class v1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433577d = 0;

    public v1(w1 w1Var, u1 u1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433577d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433577d;
        this.f433577d = i16 + 1;
        if (i16 == 0) {
            return e4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
