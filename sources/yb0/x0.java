package yb0;

import java.util.Iterator;
import xb0.u3;

/* loaded from: classes5.dex */
public class x0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433580d = 0;

    public x0(y0 y0Var, w0 w0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433580d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433580d;
        this.f433580d = i16 + 1;
        if (i16 == 0) {
            return u3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
