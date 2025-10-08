package ya3;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f433455d;

    /* renamed from: e, reason: collision with root package name */
    public final int f433456e;

    /* renamed from: f, reason: collision with root package name */
    public final long f433457f;

    /* renamed from: g, reason: collision with root package name */
    public final int f433458g;

    /* renamed from: h, reason: collision with root package name */
    public a f433459h;

    /* renamed from: i, reason: collision with root package name */
    public b f433460i;

    /* renamed from: m, reason: collision with root package name */
    public int f433461m;

    /* renamed from: n, reason: collision with root package name */
    public int f433462n;

    public c(String id6, int i16, long j16, int i17) {
        o.g(id6, "id");
        this.f433455d = id6;
        this.f433456e = i16;
        this.f433457f = j16;
        this.f433458g = i17;
        this.f433462n = -1;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        c other = (c) obj;
        o.g(other, "other");
        return this.f433462n == other.f433462n && o.b(this.f433460i, other.f433460i) && o.b(this.f433459h, other.f433459h) && this.f433461m == other.f433461m;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        c other = (c) obj;
        o.g(other, "other");
        return o.j(this.f433457f, other.f433457f);
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f433456e;
    }

    @Override // pb3.d
    public String v() {
        return this.f433455d;
    }
}
