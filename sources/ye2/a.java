package ye2;

/* loaded from: classes2.dex */
public interface a {
    static void a(a aVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreData");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        ((p0) aVar).j().requestLoadMore(z16);
    }
}
