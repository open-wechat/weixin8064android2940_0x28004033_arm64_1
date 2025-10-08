package yo;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class y0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final y0 f438110d = new y0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        kotlin.jvm.internal.o.d(num);
        return kotlin.jvm.internal.o.i(iIntValue, num.intValue());
    }
}
