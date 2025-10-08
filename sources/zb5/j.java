package zb5;

import java.util.Iterator;
import v52.n2;

/* loaded from: classes5.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f443378d = 0;

    public j(k kVar, i iVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f443378d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f443378d;
        this.f443378d = i16 + 1;
        if (i16 == 0) {
            return n2.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
