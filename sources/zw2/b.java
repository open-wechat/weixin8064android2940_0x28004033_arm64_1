package zw2;

import java.util.Iterator;
import xw2.l;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447783d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447783d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447783d;
        this.f447783d = i16 + 1;
        if (i16 == 0) {
            return l.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
