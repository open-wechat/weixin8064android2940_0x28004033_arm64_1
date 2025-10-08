package zf1;

/* loaded from: classes13.dex */
public class i implements Comparable, Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public String f444555d;

    /* renamed from: e, reason: collision with root package name */
    public long f444556e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f444557f = new long[2];

    /* renamed from: g, reason: collision with root package name */
    public long f444558g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f444559h = -1;

    public Object clone() {
        i iVar = new i();
        iVar.f444555d = this.f444555d;
        iVar.f444556e = this.f444556e;
        iVar.f444558g = this.f444558g;
        iVar.f444559h = this.f444559h;
        return iVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long j16 = this.f444558g;
        long j17 = ((i) obj).f444558g;
        if (j16 < j17) {
            return 1;
        }
        return j16 > j17 ? -1 : 0;
    }
}
