package yo;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f438068a;

    /* renamed from: b, reason: collision with root package name */
    public final String f438069b;

    /* renamed from: c, reason: collision with root package name */
    public final String f438070c;

    /* renamed from: d, reason: collision with root package name */
    public final long f438071d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f438072e;

    public t0(String videoPath, String coverPath, String exportPath, long j16, Bundle extras, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 8) != 0 ? 0L : j16;
        extras = (i16 & 16) != 0 ? new Bundle() : extras;
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(coverPath, "coverPath");
        kotlin.jvm.internal.o.g(exportPath, "exportPath");
        kotlin.jvm.internal.o.g(extras, "extras");
        this.f438068a = videoPath;
        this.f438069b = coverPath;
        this.f438070c = exportPath;
        this.f438071d = j16;
        this.f438072e = extras;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return kotlin.jvm.internal.o.b(this.f438068a, t0Var.f438068a) && kotlin.jvm.internal.o.b(this.f438069b, t0Var.f438069b) && kotlin.jvm.internal.o.b(this.f438070c, t0Var.f438070c) && this.f438071d == t0Var.f438071d && kotlin.jvm.internal.o.b(this.f438072e, t0Var.f438072e);
    }

    public int hashCode() {
        return (((((((this.f438068a.hashCode() * 31) + this.f438069b.hashCode()) * 31) + this.f438070c.hashCode()) * 31) + Long.hashCode(this.f438071d)) * 31) + this.f438072e.hashCode();
    }

    public String toString() {
        return "MMLivePhotoExportData(videoPath=" + this.f438068a + ", coverPath=" + this.f438069b + ", exportPath=" + this.f438070c + ", coverTimeStampMs=" + this.f438071d + ", extras=" + this.f438072e + ')';
    }
}
