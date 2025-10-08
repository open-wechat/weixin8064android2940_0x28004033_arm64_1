package yg;

/* loaded from: classes11.dex */
public class f extends d3 {

    /* renamed from: d */
    public int f436364d;

    /* renamed from: e */
    public String f436365e;

    /* renamed from: g */
    public x2 f436367g;

    /* renamed from: h */
    public int f436368h;

    /* renamed from: i */
    public int f436369i;

    /* renamed from: j */
    public String f436370j;

    /* renamed from: f */
    public long f436366f = System.currentTimeMillis();

    /* renamed from: k */
    public boolean f436371k = false;

    /* renamed from: l */
    public long f436372l = 100;

    /* renamed from: m */
    public long f436373m = 100;

    /* renamed from: n */
    public long f436374n = 100;

    @Override // yg.d3
    public o2 a(d3 d3Var) {
        return new e(this, (f) d3Var, this);
    }

    public String toString() {
        return "TaskJiffiesSnapshot{appStat=" + this.f436368h + ", devStat=" + this.f436369i + ", tid=" + this.f436364d + ", name='" + this.f436365e + "', jiffies=" + this.f436367g + '}';
    }
}
