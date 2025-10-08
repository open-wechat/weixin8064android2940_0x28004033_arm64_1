package zq0;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class t implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Float.valueOf(Math.abs(((Number) obj).floatValue())), Float.valueOf(Math.abs(((Number) obj2).floatValue())));
    }
}
