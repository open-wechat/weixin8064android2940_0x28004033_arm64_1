package z6;

/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f442023a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f442024b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f442025c;

    public j(boolean z16, boolean z17, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? true : z16;
        z17 = (i16 & 2) != 0 ? true : z17;
        z18 = (i16 & 4) != 0 ? true : z18;
        this.f442023a = z16;
        this.f442024b = z17;
        this.f442025c = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f442023a == jVar.f442023a && this.f442024b == jVar.f442024b && this.f442025c == jVar.f442025c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        boolean z16 = this.f442023a;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = i16 * 31;
        boolean z17 = this.f442024b;
        int i18 = z17;
        if (z17 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        boolean z18 = this.f442025c;
        return i19 + (z18 ? 1 : z18 ? 1 : 0);
    }

    public String toString() {
        return "ImageLoaderOptions(addLastModifiedToFileCacheKey=" + this.f442023a + ", launchInterceptorChainOnMainThread=" + this.f442024b + ", networkObserverEnabled=" + this.f442025c + ')';
    }
}
