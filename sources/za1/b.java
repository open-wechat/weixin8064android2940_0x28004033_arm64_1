package za1;

import java.util.Iterator;
import ya1.g;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f443044d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f443044d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f443044d;
        this.f443044d = i16 + 1;
        if (i16 == 0) {
            return g.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
