package zj0;

import java.util.Iterator;
import js0.h8;

/* loaded from: classes5.dex */
public class z implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f445202d = 0;

    public z(a0 a0Var, y yVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f445202d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f445202d;
        this.f445202d = i16 + 1;
        if (i16 == 0) {
            return h8.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
