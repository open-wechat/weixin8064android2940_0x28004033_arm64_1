package ys1;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.q0 f439164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f439165e;

    public h(i iVar, com.tencent.mm.plugin.downloader_app.model.q0 q0Var) {
        this.f439165e = iVar;
        this.f439164d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.downloader_app.model.o.b(this.f439165e.f439167d.f439170b, this.f439164d, true);
    }
}
