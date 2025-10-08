package yb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433514d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433514d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433514d;
        this.f433514d = i16 + 1;
        if (i16 == 0) {
            return xb0.n2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
