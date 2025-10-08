package yz;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f440629d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f440629d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f440629d;
        this.f440629d = i16 + 1;
        if (i16 == 0) {
            return v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
