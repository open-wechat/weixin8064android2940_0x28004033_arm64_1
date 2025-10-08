package zr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447134d = 0;

    public r0(s0 s0Var, q0 q0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447134d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447134d;
        this.f447134d = i16 + 1;
        if (i16 == 0) {
            return h4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
