package zs2;

import java.util.Iterator;
import ji2.v;

/* loaded from: classes5.dex */
public class d implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447306d = 0;

    public d(e eVar, c cVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447306d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447306d;
        this.f447306d = i16 + 1;
        if (i16 == 0) {
            return v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
