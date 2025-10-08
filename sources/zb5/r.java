package zb5;

import java.util.Iterator;
import v52.y2;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f443384d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f443384d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f443384d;
        this.f443384d = i16 + 1;
        if (i16 == 0) {
            return y2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
