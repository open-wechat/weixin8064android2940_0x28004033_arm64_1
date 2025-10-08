package yw0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class b implements Iterator {

    /* renamed from: d */
    public int f440057d = 0;

    public b(c cVar, a aVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f440057d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f440057d;
        this.f440057d = i16 + 1;
        if (i16 == 0) {
            return xz4.b.INSTANCE;
        }
        if (i16 == 1) {
            return kn.b.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
