package yp3;

import java.util.Comparator;

/* loaded from: classes9.dex */
public final class r0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((np3.p) obj2).getPriority()), Integer.valueOf(((np3.p) obj).getPriority()));
    }
}
