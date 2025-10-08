package yo;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class w0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final w0 f438094d = new w0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Integer num = (Integer) obj2;
        int iIntValue = ((Integer) obj).intValue();
        kotlin.jvm.internal.o.d(num);
        return kotlin.jvm.internal.o.i(iIntValue, num.intValue());
    }
}
