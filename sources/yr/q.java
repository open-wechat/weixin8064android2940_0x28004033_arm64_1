package yr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class q implements Iterator {

    /* renamed from: d */
    public int f438889d = 0;

    public q(r rVar, p pVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f438889d < 2;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f438889d;
        this.f438889d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.appbrand.support.w.INSTANCE;
        }
        if (i16 == 1) {
            return com.tencent.mm.feature.appbrand.support.k.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 2");
    }
}
