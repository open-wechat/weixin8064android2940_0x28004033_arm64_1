package yt;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class s implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f439292d = 0;

    public s(t tVar, r rVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f439292d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f439292d;
        this.f439292d = i16 + 1;
        if (i16 == 0) {
            return xt.d.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
