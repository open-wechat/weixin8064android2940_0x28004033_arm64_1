package yb0;

import java.util.Iterator;
import xb0.s3;

/* loaded from: classes5.dex */
public class t0 implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f433571d = 0;

    public t0(u0 u0Var, s0 s0Var) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f433571d < 1;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f433571d;
        this.f433571d = i16 + 1;
        if (i16 == 0) {
            return s3.INSTANCE;
        }
        throw new IndexOutOfBoundsException("No more elements, total count: 1");
    }
}
