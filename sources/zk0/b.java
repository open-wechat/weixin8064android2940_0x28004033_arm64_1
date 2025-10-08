package zk0;

import java.util.Iterator;
import yk0.g;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f445364d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f445364d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f445364d;
        this.f445364d = i16 + 1;
        if (i16 == 0) {
            return g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
