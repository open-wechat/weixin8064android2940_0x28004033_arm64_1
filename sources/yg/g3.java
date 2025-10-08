package yg;

/* loaded from: classes11.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f436390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f436391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f436392f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f436393g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j3 f436394h;

    public g3(j3 j3Var, String str, String str2, String str3, long j16) {
        this.f436394h = j3Var;
        this.f436390d = str;
        this.f436391e = str2;
        this.f436392f = str3;
        this.f436393g = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        h3 h3Var = new h3();
        h3Var.f436400a = this.f436390d;
        h3Var.f436401b = this.f436391e;
        h3Var.f436402c = this.f436392f;
        h3Var.f436403d = this.f436393g;
        this.f436394h.f436284a.a(h3Var);
    }
}
