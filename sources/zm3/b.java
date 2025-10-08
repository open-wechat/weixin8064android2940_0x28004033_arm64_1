package zm3;

import bo3.k;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f446322d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f446322d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f446322d;
        this.f446322d = i16 + 1;
        if (i16 == 0) {
            return k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
