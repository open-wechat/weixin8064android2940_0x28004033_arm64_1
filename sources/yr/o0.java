package yr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class o0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f438885d = 0;

    public o0(p0 p0Var, n0 n0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f438885d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f438885d;
        this.f438885d = i16 + 1;
        if (i16 == 0) {
            return xr.d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
