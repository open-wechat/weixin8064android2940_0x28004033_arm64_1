package z75;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f442591d = 0;

    public e(f fVar, d dVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f442591d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f442591d;
        this.f442591d = i16 + 1;
        if (i16 == 0) {
            return f0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
