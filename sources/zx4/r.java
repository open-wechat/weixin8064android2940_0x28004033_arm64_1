package zx4;

/* loaded from: classes3.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f448117d;

    /* renamed from: e */
    public final /* synthetic */ int f448118e;

    /* renamed from: f */
    public final /* synthetic */ Runnable f448119f;

    public r(t tVar, int i16, Runnable runnable) {
        this.f448117d = tVar;
        this.f448118e = i16;
        this.f448119f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f448117d;
        tVar.getClass();
        int i16 = this.f448118e;
        tVar.c(i16, new s(tVar, i16));
        this.f448119f.run();
    }
}
