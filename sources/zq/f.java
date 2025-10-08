package zq;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes9.dex */
public class f implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final Iterator f446827d;

    /* renamed from: e, reason: collision with root package name */
    public final d f446828e;

    /* renamed from: f, reason: collision with root package name */
    public Object f446829f = null;

    public f(Iterator it, d dVar) {
        this.f446827d = it;
        this.f446828e = dVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Object next;
        if (this.f446829f != null) {
            return true;
        }
        do {
            Iterator it = this.f446827d;
            if (!it.hasNext()) {
                return false;
            }
            next = it.next();
        } while (!this.f446828e.a(next));
        this.f446829f = next;
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.f446829f;
        this.f446829f = null;
        return obj;
    }
}
