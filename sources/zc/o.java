package zc;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f443424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f443425e;

    public o(w wVar, k kVar) {
        this.f443425e = wVar;
        this.f443424d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f443425e.j(this.f443424d);
    }
}
