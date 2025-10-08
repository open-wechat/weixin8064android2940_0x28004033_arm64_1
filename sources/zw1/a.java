package zw1;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class a implements Comparator {
    public a(b bVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((vw1.b) obj).f387022a;
        int i17 = ((vw1.b) obj2).f387022a;
        if (i16 > i17) {
            return 1;
        }
        return i16 < i17 ? -1 : 0;
    }
}
