package zq;

import java.util.Iterator;

/* loaded from: classes9.dex */
public class e implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public final Iterable f446819d;

    /* renamed from: e, reason: collision with root package name */
    public final d f446820e;

    public e(Iterable iterable, d dVar) {
        this.f446819d = iterable;
        this.f446820e = dVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new f(this.f446819d.iterator(), this.f446820e);
    }
}
