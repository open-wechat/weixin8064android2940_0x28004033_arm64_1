package z1;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public float f441003a;

    /* renamed from: b, reason: collision with root package name */
    public float f441004b;

    /* renamed from: c, reason: collision with root package name */
    public float f441005c;

    /* renamed from: d, reason: collision with root package name */
    public float f441006d;

    public d(float f16, float f17, float f18, float f19) {
        this.f441003a = f16;
        this.f441004b = f17;
        this.f441005c = f18;
        this.f441006d = f19;
    }

    public final void a(float f16, float f17, float f18, float f19) {
        this.f441003a = Math.max(f16, this.f441003a);
        this.f441004b = Math.max(f17, this.f441004b);
        this.f441005c = Math.min(f18, this.f441005c);
        this.f441006d = Math.min(f19, this.f441006d);
    }

    public final boolean b() {
        return this.f441003a >= this.f441005c || this.f441004b >= this.f441006d;
    }

    public String toString() {
        return "MutableRect(" + c.a(this.f441003a, 1) + ", " + c.a(this.f441004b, 1) + ", " + c.a(this.f441005c, 1) + ", " + c.a(this.f441006d, 1) + ')';
    }
}
