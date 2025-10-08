package yf3;

import java.util.Comparator;

/* loaded from: classes7.dex */
public class t0 implements Comparator {
    public t0(s0 s0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((fs2.w) obj2).f233146f;
        long j17 = ((fs2.w) obj).f233146f;
        if (j16 > j17) {
            return 1;
        }
        return j16 < j17 ? -1 : 0;
    }
}
