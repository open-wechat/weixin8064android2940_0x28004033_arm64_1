package yc2;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class r implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f434410d = 0;

    public r(s sVar, q qVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f434410d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f434410d;
        this.f434410d = i16 + 1;
        if (i16 == 0) {
            return r0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
