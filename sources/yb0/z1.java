package yb0;

import java.util.Iterator;
import xb0.g4;

/* loaded from: classes5.dex */
public class z1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433586d = 0;

    public z1(a2 a2Var, y1 y1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433586d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433586d;
        this.f433586d = i16 + 1;
        if (i16 == 0) {
            return g4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
