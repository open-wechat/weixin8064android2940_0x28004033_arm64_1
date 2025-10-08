package yi3;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends b {

    /* renamed from: f, reason: collision with root package name */
    public final long f437057f;

    /* renamed from: g, reason: collision with root package name */
    public final long f437058g;

    /* renamed from: h, reason: collision with root package name */
    public final long f437059h;

    /* renamed from: i, reason: collision with root package name */
    public final String f437060i;

    /* renamed from: j, reason: collision with root package name */
    public final long f437061j;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(long j16, long j17, long j18, String str, long j19, int i16, kotlin.jvm.internal.i iVar) {
        long j26 = (i16 & 1) != 0 ? 0L : j16;
        long j27 = (i16 & 2) != 0 ? 0L : j17;
        long j28 = (i16 & 4) != 0 ? 0L : j18;
        String fileFormat = (i16 & 8) != 0 ? "" : str;
        long j29 = (i16 & 16) == 0 ? j19 : 0L;
        o.g(fileFormat, "fileFormat");
        super(j26, j27, j28, fileFormat, j29);
        this.f437057f = j26;
        this.f437058g = j27;
        this.f437059h = j28;
        this.f437060i = fileFormat;
        this.f437061j = j29;
    }

    @Override // yi3.b
    public lf0.g a() {
        lf0.g gVarA = super.a();
        if (gVarA.has("file_size")) {
            gVarA.remove("file_size");
            gVarA.p("wxam_file_size", this.f437057f);
        }
        return gVarA;
    }

    @Override // yi3.b
    public long b() {
        return this.f437061j;
    }

    @Override // yi3.b
    public String c() {
        return this.f437060i;
    }

    @Override // yi3.b
    public long d() {
        return this.f437057f;
    }

    @Override // yi3.b
    public long e() {
        return this.f437059h;
    }

    @Override // yi3.b
    public long f() {
        return this.f437058g;
    }
}
