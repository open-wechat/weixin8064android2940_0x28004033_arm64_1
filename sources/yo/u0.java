package yo;

/* loaded from: classes4.dex */
public final class u0 {

    /* renamed from: a */
    public final s0 f438078a;

    /* renamed from: b */
    public final String f438079b;

    /* renamed from: c */
    public final int f438080c;

    /* renamed from: d */
    public final int f438081d;

    /* renamed from: e */
    public final int f438082e;

    /* renamed from: f */
    public final int f438083f;

    /* renamed from: g */
    public final long f438084g;

    /* renamed from: h */
    public final int f438085h;

    public u0(s0 result, String videoPath, int i16, int i17, int i18, int i19, long j16, int i26) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        this.f438078a = result;
        this.f438079b = videoPath;
        this.f438080c = i16;
        this.f438081d = i17;
        this.f438082e = i18;
        this.f438083f = i19;
        this.f438084g = j16;
        this.f438085h = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return kotlin.jvm.internal.o.b(this.f438078a, u0Var.f438078a) && kotlin.jvm.internal.o.b(this.f438079b, u0Var.f438079b) && this.f438080c == u0Var.f438080c && this.f438081d == u0Var.f438081d && this.f438082e == u0Var.f438082e && this.f438083f == u0Var.f438083f && this.f438084g == u0Var.f438084g && this.f438085h == u0Var.f438085h;
    }

    public int hashCode() {
        return (((((((((((((this.f438078a.hashCode() * 31) + this.f438079b.hashCode()) * 31) + Integer.hashCode(this.f438080c)) * 31) + Integer.hashCode(this.f438081d)) * 31) + Integer.hashCode(this.f438082e)) * 31) + Integer.hashCode(this.f438083f)) * 31) + Long.hashCode(this.f438084g)) * 31) + Integer.hashCode(this.f438085h);
    }

    public String toString() {
        return "MMLivePhotoVideoData(result=" + this.f438078a + ", videoPath=" + this.f438079b + ", videoSize=" + this.f438080c + ", videoHeight=" + this.f438081d + ", videoWidth=" + this.f438082e + ", videoDuration=" + this.f438083f + ", coverTimeStampMs=" + this.f438084g + ", coverDegree=" + this.f438085h + ')';
    }

    public /* synthetic */ u0(s0 s0Var, String str, int i16, int i17, int i18, int i19, long j16, int i26, int i27, kotlin.jvm.internal.i iVar) {
        this(s0Var, (i27 & 2) != 0 ? "" : str, (i27 & 4) != 0 ? 0 : i16, (i27 & 8) != 0 ? 0 : i17, (i27 & 16) != 0 ? 0 : i18, (i27 & 32) != 0 ? 0 : i19, (i27 & 64) != 0 ? 0L : j16, (i27 & 128) == 0 ? i26 : 0);
    }
}
