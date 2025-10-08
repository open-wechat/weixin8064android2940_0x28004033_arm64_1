package zc;

/* loaded from: classes6.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f443442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f443443e;

    public r(w wVar, k kVar) {
        this.f443443e = wVar;
        this.f443442d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f443443e.f443458c.removeView(((u0) this.f443442d).f443450h);
    }
}
