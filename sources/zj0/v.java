package zj0;

import java.util.Iterator;
import js0.r7;

/* loaded from: classes5.dex */
public class v implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f445199d = 0;

    public v(w wVar, u uVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f445199d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f445199d;
        this.f445199d = i16 + 1;
        if (i16 == 0) {
            return r7.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
