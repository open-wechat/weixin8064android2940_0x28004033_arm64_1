package zs2;

import java.util.Iterator;
import ji2.v;

/* loaded from: classes5.dex */
public class h implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f447309d = 0;

    public h(i iVar, g gVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f447309d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f447309d;
        this.f447309d = i16 + 1;
        if (i16 == 0) {
            return v.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
