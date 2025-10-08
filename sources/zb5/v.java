package zb5;

import java.util.Iterator;
import v52.z4;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f443387d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f443387d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f443387d;
        this.f443387d = i16 + 1;
        if (i16 == 0) {
            return z4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
