package yg;

/* loaded from: classes11.dex */
public abstract class a implements e3 {

    /* renamed from: a */
    public xg.f0 f436284a;

    @Override // yg.e3
    public void a(boolean z16) {
        vi.j.c(i(), "#onForeground, foreground = " + z16, new Object[0]);
    }

    @Override // yg.e3
    public void c() {
        vi.j.c(i(), "#onTurnOn", new Object[0]);
    }

    @Override // yg.e3
    public void e() {
        vi.j.c(i(), "#onTurnOff", new Object[0]);
    }

    @Override // yg.e3
    public void g(long j16) {
        vi.j.c(i(), "#onBackgroundCheck, since background started millis = " + j16, new Object[0]);
    }

    @Override // yg.e3
    public void h(xg.f0 f0Var) {
        vi.j.c(i(), "#configure", new Object[0]);
        this.f436284a = f0Var;
    }

    public String i() {
        return "Matrix.battery.MonitorFeature";
    }

    public boolean j() {
        xg.f0 f0Var = this.f436284a;
        return f0Var.f423264d.f423229s || (f0Var.d().getApplicationInfo().flags & 2) != 0;
    }

    public String toString() {
        return i();
    }
}
