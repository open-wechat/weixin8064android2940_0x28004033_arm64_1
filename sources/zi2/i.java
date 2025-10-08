package zi2;

import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.wcdb.FileUtils;
import oe2.p4;
import wq4.q04;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final s64.b f445016a;

    /* renamed from: b, reason: collision with root package name */
    public final int f445017b;

    /* renamed from: c, reason: collision with root package name */
    public final long f445018c;

    /* renamed from: d, reason: collision with root package name */
    public final String f445019d;

    /* renamed from: e, reason: collision with root package name */
    public final String f445020e;

    /* renamed from: f, reason: collision with root package name */
    public final p4 f445021f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f445022g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f445023h;

    /* renamed from: i, reason: collision with root package name */
    public final dj2.k f445024i;

    static {
        new i(new s64.b(), 0, 0L, "", "", new p4(new q04(), f40.R, "xV99", 0, 0, null, false, null, 248, null), false, false, null, FileUtils.S_IRWXU, null);
    }

    public i(s64.b taskContext, int i16, long j16, String fileFormat, String codingFormat, p4 media, boolean z16, boolean z17, dj2.k preloadStage, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 64) != 0 ? false : z16;
        z17 = (i17 & 128) != 0 ? false : z17;
        preloadStage = (i17 & 256) != 0 ? dj2.k.f211923d : preloadStage;
        kotlin.jvm.internal.o.g(taskContext, "taskContext");
        kotlin.jvm.internal.o.g(fileFormat, "fileFormat");
        kotlin.jvm.internal.o.g(codingFormat, "codingFormat");
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(preloadStage, "preloadStage");
        this.f445016a = taskContext;
        this.f445017b = i16;
        this.f445018c = j16;
        this.f445019d = fileFormat;
        this.f445020e = codingFormat;
        this.f445021f = media;
        this.f445022g = z16;
        this.f445023h = z17;
        this.f445024i = preloadStage;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f445016a, iVar.f445016a) && this.f445017b == iVar.f445017b && this.f445018c == iVar.f445018c && kotlin.jvm.internal.o.b(this.f445019d, iVar.f445019d) && kotlin.jvm.internal.o.b(this.f445020e, iVar.f445020e) && kotlin.jvm.internal.o.b(this.f445021f, iVar.f445021f) && this.f445022g == iVar.f445022g && this.f445023h == iVar.f445023h && this.f445024i == iVar.f445024i;
    }

    public int hashCode() {
        return (((((((((((((((this.f445016a.hashCode() * 31) + Integer.hashCode(this.f445017b)) * 31) + Long.hashCode(this.f445018c)) * 31) + this.f445019d.hashCode()) * 31) + this.f445020e.hashCode()) * 31) + this.f445021f.hashCode()) * 31) + Boolean.hashCode(this.f445022g)) * 31) + Boolean.hashCode(this.f445023h)) * 31) + this.f445024i.hashCode();
    }

    public String toString() {
        return this.f445017b + "%:" + this.f445018c + ':' + this.f445019d + ':' + this.f445023h;
    }
}
