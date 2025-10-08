package y81;

/* loaded from: classes8.dex */
public abstract class j implements g {

    /* renamed from: a, reason: collision with root package name */
    public final int f432844a;

    /* renamed from: b, reason: collision with root package name */
    public final int f432845b;

    /* renamed from: c, reason: collision with root package name */
    public final int f432846c;

    /* renamed from: d, reason: collision with root package name */
    public final String f432847d;

    public j(int i16, int i17, int i18, String str) {
        this.f432844a = i16;
        this.f432845b = i17;
        this.f432846c = i18;
        this.f432847d = str;
    }

    @Override // y81.g
    public String a() {
        return this.f432847d;
    }

    @Override // y81.g
    public int b() {
        return this.f432845b;
    }

    @Override // y81.g
    public int c() {
        return this.f432846c;
    }

    @Override // y81.g
    public int getType() {
        return this.f432844a;
    }
}
