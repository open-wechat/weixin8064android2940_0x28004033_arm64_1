package z90;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f442866d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f442866d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f442866d;
        this.f442866d = i16 + 1;
        if (i16 == 0) {
            return s.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
