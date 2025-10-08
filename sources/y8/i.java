package y8;

/* loaded from: classes15.dex */
public final class i extends e8.g implements Comparable {

    /* renamed from: i, reason: collision with root package name */
    public long f432811i;

    public i() {
        super(1);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        i iVar = (i) obj;
        if (b(4) == iVar.b(4)) {
            long j16 = this.f219618g - iVar.f219618g;
            if (j16 == 0) {
                return 0;
            }
            if (j16 > 0) {
                return 1;
            }
        } else if (b(4)) {
            return 1;
        }
        return -1;
    }
}
