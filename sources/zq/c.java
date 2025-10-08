package zq;

/* loaded from: classes9.dex */
public class c implements i {

    /* renamed from: d */
    public final i f446806d;

    public c(i iVar) {
        this.f446806d = iVar;
    }

    @Override // zq.i
    public Iterable all() {
        return new e(this.f446806d.all(), new b(this));
    }
}
