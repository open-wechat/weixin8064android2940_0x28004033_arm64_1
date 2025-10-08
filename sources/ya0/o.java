package ya0;

import java.util.Iterator;

/* loaded from: classes.dex */
public class o implements Iterable {
    public o(m mVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new n(this, null);
    }
}
