package y8;

import java.util.List;

/* loaded from: classes15.dex */
public abstract class j extends e8.h implements d {

    /* renamed from: f, reason: collision with root package name */
    public d f432812f;

    /* renamed from: g, reason: collision with root package name */
    public long f432813g;

    @Override // y8.d
    public long a(int i16) {
        return this.f432812f.a(i16) + this.f432813g;
    }

    @Override // y8.d
    public int h() {
        return this.f432812f.h();
    }

    @Override // y8.d
    public int i(long j16) {
        return this.f432812f.i(j16 - this.f432813g);
    }

    @Override // y8.d
    public List j(long j16) {
        return this.f432812f.j(j16 - this.f432813g);
    }

    public abstract void l();
}
