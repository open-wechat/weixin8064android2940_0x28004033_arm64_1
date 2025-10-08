package zq4;

import java.util.Iterator;
import x03.n0;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447003d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447003d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447003d;
        this.f447003d = i16 + 1;
        if (i16 == 0) {
            return n0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
