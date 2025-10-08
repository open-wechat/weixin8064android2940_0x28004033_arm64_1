package yi3;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f437052a;

    /* renamed from: b, reason: collision with root package name */
    public final long f437053b;

    /* renamed from: c, reason: collision with root package name */
    public final long f437054c;

    /* renamed from: d, reason: collision with root package name */
    public final String f437055d;

    /* renamed from: e, reason: collision with root package name */
    public final long f437056e;

    public b(long j16, long j17, long j18, String fileFormat, long j19) {
        o.g(fileFormat, "fileFormat");
        this.f437052a = j16;
        this.f437053b = j17;
        this.f437054c = j18;
        this.f437055d = fileFormat;
        this.f437056e = j19;
    }

    public lf0.g a() {
        lf0.g gVar = new lf0.g();
        Long lValueOf = Long.valueOf(d());
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            gVar.p("file_size", lValueOf.longValue());
        }
        Long lValueOf2 = Long.valueOf(f());
        if (!(lValueOf2.longValue() > 0)) {
            lValueOf2 = null;
        }
        if (lValueOf2 != null) {
            gVar.p("width", lValueOf2.longValue());
        }
        Long lValueOf3 = Long.valueOf(e());
        if (!(lValueOf3.longValue() > 0)) {
            lValueOf3 = null;
        }
        if (lValueOf3 != null) {
            gVar.p("height", lValueOf3.longValue());
        }
        String strC = c();
        if (!(strC.length() > 0)) {
            strC = null;
        }
        if (strC != null) {
            gVar.h(TPReportKeys.PlayerStep.PLAYER_FORMAT, strC);
        }
        Long lValueOf4 = Long.valueOf(b());
        Long l16 = lValueOf4.longValue() > 0 ? lValueOf4 : null;
        if (l16 != null) {
            gVar.p("duration", l16.longValue());
        }
        return gVar;
    }

    public long b() {
        return this.f437056e;
    }

    public String c() {
        return this.f437055d;
    }

    public long d() {
        return this.f437052a;
    }

    public long e() {
        return this.f437054c;
    }

    public long f() {
        return this.f437053b;
    }

    public final String g() {
        String string = a().toString();
        o.f(string, "toString(...)");
        return i0.s(string, ',', ';', false, 4, null);
    }

    public /* synthetic */ b(long j16, long j17, long j18, String str, long j19, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? 0L : j16, (i16 & 2) != 0 ? 0L : j17, (i16 & 4) != 0 ? 0L : j18, (i16 & 8) != 0 ? "" : str, (i16 & 16) == 0 ? j19 : 0L);
    }
}
