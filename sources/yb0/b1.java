package yb0;

import java.util.Iterator;
import xb0.w3;

/* loaded from: classes5.dex */
public class b1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433505d = 0;

    public b1(c1 c1Var, a1 a1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433505d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433505d;
        this.f433505d = i16 + 1;
        if (i16 == 0) {
            return w3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
