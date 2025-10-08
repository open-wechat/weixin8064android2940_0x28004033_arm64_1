package yc2;

/* loaded from: classes11.dex */
public final class h {

    /* renamed from: a */
    public String f433901a;

    /* renamed from: b */
    public long f433902b;

    /* renamed from: c */
    public String f433903c;

    /* renamed from: f */
    public long f433906f;

    /* renamed from: h */
    public long f433908h;

    /* renamed from: i */
    public boolean f433909i;

    /* renamed from: j */
    public yg.c1 f433910j;

    /* renamed from: l */
    public boolean f433912l;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.e4 f433904d = new com.tencent.mm.sdk.platformtools.e4("Finder.DeviceStatusReporter", (com.tencent.mm.sdk.platformtools.d4) new g(this), true);

    /* renamed from: e */
    public final int f433905e = 30000;

    /* renamed from: g */
    public final int f433907g = 30000;

    /* renamed from: k */
    public final f f433911k = new f();

    public final void a() {
        this.f433904d.d();
        synchronized (this) {
            yg.c1 c1Var = this.f433910j;
            if (c1Var != null) {
                this.f433909i = false;
                if (c1Var.E()) {
                    c1Var.a();
                }
                c1Var.b();
                this.f433910j = null;
            }
        }
        this.f433912l = false;
        f fVar = this.f433911k;
        fVar.f433847a = 0;
        fVar.f433848b = 0L;
        this.f433906f = 0L;
        this.f433908h = 0L;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DeviceStatusReporter", "stopReportDeviceStatus", null);
    }
}
