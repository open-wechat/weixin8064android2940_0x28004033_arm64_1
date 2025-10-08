package zj0;

import java.util.Iterator;
import js0.n7;

/* loaded from: classes5.dex */
public class n implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f445190d = 0;

    public n(o oVar, m mVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f445190d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f445190d;
        this.f445190d = i16 + 1;
        if (i16 == 0) {
            return n7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
