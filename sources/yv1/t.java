package yv1;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f439974d;

    /* renamed from: e */
    public final /* synthetic */ boolean f439975e;

    /* renamed from: f */
    public final /* synthetic */ u f439976f;

    public t(u uVar, String str, boolean z16) {
        this.f439976f = uVar;
        this.f439974d = str;
        this.f439975e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (h1.c().f93461a != null) {
            n0 n0Var = h1.c().f93461a;
            ((k1) n0Var).a(this.f439974d, this.f439975e, this.f439976f);
        }
    }
}
