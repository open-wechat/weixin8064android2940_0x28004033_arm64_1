package yb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433574d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433574d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433574d;
        this.f433574d = i16 + 1;
        if (i16 == 0) {
            return ww.n1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
