package zj0;

import java.util.Iterator;
import js0.p7;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f445193d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f445193d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f445193d;
        this.f445193d = i16 + 1;
        if (i16 == 0) {
            return p7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
