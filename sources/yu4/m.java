package yu4;

/* loaded from: classes10.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public e f439830a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f439831b;

    public m(e eVar, int i16, boolean z16) {
        this.f439830a = eVar;
        this.f439831b = z16;
        eVar.r(true);
        this.f439830a.w0(new l(this));
        if (i16 != 0) {
            this.f439830a.H1(i16);
        }
        if (z16) {
            return;
        }
        a();
    }

    public int a() {
        return this.f439830a.getCount();
    }
}
