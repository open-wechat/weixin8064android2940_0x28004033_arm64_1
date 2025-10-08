package zb0;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f443293d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f443293d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f443293d;
        this.f443293d = i16 + 1;
        if (i16 == 0) {
            return e1.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
