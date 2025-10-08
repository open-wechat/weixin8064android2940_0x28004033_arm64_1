package zb5;

import java.util.Iterator;
import v52.g1;

/* loaded from: classes5.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f443375d = 0;

    public f(g gVar, e eVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f443375d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f443375d;
        this.f443375d = i16 + 1;
        if (i16 == 0) {
            return g1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
