package zb5;

import java.util.Iterator;
import v52.v0;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f443370d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f443370d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f443370d;
        this.f443370d = i16 + 1;
        if (i16 == 0) {
            return v0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
