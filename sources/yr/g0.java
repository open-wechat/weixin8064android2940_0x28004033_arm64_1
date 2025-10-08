package yr;

import java.util.Iterator;

/* loaded from: classes5.dex */
public class g0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f438862d = 0;

    public g0(h0 h0Var, f0 f0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f438862d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f438862d;
        this.f438862d = i16 + 1;
        if (i16 == 0) {
            return com.tencent.mm.feature.appbrand.support.f0.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
