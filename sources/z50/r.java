package z50;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f441962d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f441962d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f441962d;
        this.f441962d = i16 + 1;
        if (i16 == 0) {
            return j0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
