package yp3;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f438358a;

    /* renamed from: b, reason: collision with root package name */
    public long f438359b;

    /* renamed from: c, reason: collision with root package name */
    public int f438360c;

    /* renamed from: d, reason: collision with root package name */
    public int f438361d;

    public f(String path, long j16, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        j16 = (i18 & 2) != 0 ? 0L : j16;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(path, "path");
        this.f438358a = path;
        this.f438359b = j16;
        this.f438360c = i16;
        this.f438361d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f438358a, fVar.f438358a) && this.f438359b == fVar.f438359b && this.f438360c == fVar.f438360c && this.f438361d == fVar.f438361d;
    }

    public int hashCode() {
        return (((((this.f438358a.hashCode() * 31) + Long.hashCode(this.f438359b)) * 31) + Integer.hashCode(this.f438360c)) * 31) + Integer.hashCode(this.f438361d);
    }

    public String toString() {
        return "DirEnt(path=" + this.f438358a + ", diskSpace=" + this.f438359b + ", fileCount=" + this.f438360c + ", dirCount=" + this.f438361d + ')';
    }
}
