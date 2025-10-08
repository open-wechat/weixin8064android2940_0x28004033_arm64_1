package yb0;

import java.util.Iterator;
import xb0.c4;

/* loaded from: classes5.dex */
public class r1 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433568d = 0;

    public r1(s1 s1Var, q1 q1Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433568d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433568d;
        this.f433568d = i16 + 1;
        if (i16 == 0) {
            return c4.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
