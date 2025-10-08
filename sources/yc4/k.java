package yc4;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class k implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f434761d = 0;

    public k(l lVar, j jVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f434761d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f434761d;
        this.f434761d = i16 + 1;
        if (i16 == 0) {
            return c0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
