package yv0;

import java.util.Iterator;

/* loaded from: classes.dex */
public class d implements Iterable {
    public d(b bVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new c(this, null);
    }
}
