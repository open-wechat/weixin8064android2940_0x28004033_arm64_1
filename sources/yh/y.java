package yh;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes6.dex */
public final class y implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((AtomicLong) ((oh5.l) ((oh5.l) obj2).f319908e).f319908e).get()), Long.valueOf(((AtomicLong) ((oh5.l) ((oh5.l) obj).f319908e).f319908e).get()));
    }
}
