package yx;

import java.util.Comparator;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final b f440174d = new b();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        d dVar = (d) obj;
        d dVar2 = (d) obj2;
        int i16 = o.i(dVar.f440181a.f360363a, dVar2.f440181a.f360363a);
        return i16 != 0 ? i16 : dVar.f440181a.f360364b.compareTo(dVar2.f440181a.f360364b);
    }
}
