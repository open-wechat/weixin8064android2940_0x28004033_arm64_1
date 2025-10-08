package yh;

import android.os.Process;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes11.dex */
public final class j0 {
    public final String A;
    public final int B;
    public final int C;
    public final String D;
    public final String E;
    public final int F;
    public final int G;

    /* renamed from: a */
    public final int f436684a;

    /* renamed from: b */
    public final String f436685b;

    /* renamed from: c */
    public final int f436686c;

    /* renamed from: d */
    public final int f436687d;

    /* renamed from: e */
    public final long f436688e;

    /* renamed from: f */
    public final long f436689f;

    /* renamed from: g */
    public final long f436690g;

    /* renamed from: h */
    public final int f436691h;

    /* renamed from: i */
    public final String f436692i;

    /* renamed from: j */
    public final int f436693j;

    /* renamed from: k */
    public final String f436694k;

    /* renamed from: l */
    public final int f436695l;

    /* renamed from: m */
    public final String f436696m;

    /* renamed from: n */
    public final long f436697n;

    /* renamed from: o */
    public final long f436698o;

    /* renamed from: p */
    public final long f436699p;

    /* renamed from: q */
    public final String f436700q;

    /* renamed from: r */
    public final String f436701r;

    /* renamed from: s */
    public final int f436702s;

    /* renamed from: t */
    public final int f436703t;

    /* renamed from: u */
    public final int f436704u;

    /* renamed from: v */
    public final int f436705v;

    /* renamed from: w */
    public final int f436706w;

    /* renamed from: x */
    public final long f436707x;

    /* renamed from: y */
    public final String f436708y;

    /* renamed from: z */
    public final String f436709z;

    /* JADX WARN: Multi-variable type inference failed */
    public j0(int i16, String str, int i17, int i18, long j16, long j17, long j18, int i19, String str2, int i26, String str3, int i27, String str4, long j19, long j26, long j27, String str5, String str6, int i28, int i29, int i36, int i37, int i38, long j28, String str7, String str8, String str9, int i39, int i46, String str10, String str11, int i47, int i48, int i49, int i56, kotlin.jvm.internal.i iVar) {
        String process;
        int iActive;
        int i57;
        int i58;
        String systemMemInfo;
        long j29;
        String str12;
        String buildTag;
        String buildRevision;
        int i59 = (i49 & 1) != 0 ? 0 : i16;
        if ((i49 & 2) != 0) {
            process = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(process, "getProcessName(...)");
        } else {
            process = str;
        }
        if ((i49 & 4) != 0) {
            com.tencent.matrix.lifecycle.supervisor.d0.f34247k.getClass();
            iActive = com.tencent.matrix.lifecycle.supervisor.d0.f34243g.active();
        } else {
            iActive = i17;
        }
        if ((i49 & 8) != 0) {
            String str13 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
            i57 = com.tencent.matrix.lifecycle.owners.f0.f34152u;
        } else {
            i57 = i18;
        }
        long j36 = (i49 & 16) != 0 ? 0L : j16;
        long j37 = (i49 & 32) != 0 ? 0L : j17;
        long j38 = (i49 & 64) != 0 ? 0L : j18;
        int i66 = (i49 & 128) != 0 ? 0 : i19;
        String debugPssDetailK = (i49 & 256) != 0 ? "" : str2;
        int i67 = (i49 & 512) != 0 ? 0 : i26;
        String amsPssDetailK = (i49 & 1024) != 0 ? "" : str3;
        int i68 = i67;
        int i69 = (i49 & 2048) != 0 ? 0 : i27;
        String allProcessPssDetailK = (i49 & 4096) != 0 ? "" : str4;
        int i76 = i66;
        long j39 = (i49 & 8192) != 0 ? 0L : j19;
        long j46 = (i49 & 16384) != 0 ? 0L : j26;
        long j47 = (32768 & i49) != 0 ? 0L : j27;
        String recentActivity = (65536 & i49) != 0 ? "" : str5;
        long j48 = j38;
        String leakActivity = (i49 & 131072) != 0 ? "" : str6;
        int i77 = (262144 & i49) != 0 ? 0 : i28;
        int i78 = (i49 & 524288) != 0 ? 0 : i29;
        int i79 = (i49 & 1048576) != 0 ? 0 : i36;
        int i86 = (i49 & 2097152) != 0 ? 0 : i37;
        int i87 = (i49 & 4194304) != 0 ? com.tencent.mm.sdk.platformtools.z.f182626k ? 1 : 0 : i38;
        long j49 = (i49 & 8388608) != 0 ? 0L : j28;
        if ((i49 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0) {
            i58 = i77;
            systemMemInfo = "";
        } else {
            i58 = i77;
            systemMemInfo = str7;
        }
        long j56 = j37;
        String processState = (i49 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? "" : str8;
        String str14 = (67108864 & i49) != 0 ? "" : str9;
        int i88 = (i49 & 134217728) != 0 ? 0 : i39;
        int i89 = (i49 & 268435456) != 0 ? 0 : i46;
        if ((i49 & 536870912) != 0) {
            str12 = str14;
            buildTag = com.tencent.mm.sdk.platformtools.z.f182616a;
            j29 = j36;
            kotlin.jvm.internal.o.f(buildTag, "BUILD_TAG");
        } else {
            j29 = j36;
            str12 = str14;
            buildTag = str10;
        }
        if ((1073741824 & i49) != 0) {
            buildRevision = com.tencent.mm.sdk.platformtools.z.f182620e;
            kotlin.jvm.internal.o.f(buildRevision, "REV");
        } else {
            buildRevision = str11;
        }
        int i96 = (i49 & Integer.MIN_VALUE) != 0 ? 0 : i47;
        int iMyPid = (i56 & 1) != 0 ? Process.myPid() : i48;
        kotlin.jvm.internal.o.g(process, "process");
        kotlin.jvm.internal.o.g(debugPssDetailK, "debugPssDetailK");
        kotlin.jvm.internal.o.g(amsPssDetailK, "amsPssDetailK");
        kotlin.jvm.internal.o.g(allProcessPssDetailK, "allProcessPssDetailK");
        kotlin.jvm.internal.o.g(recentActivity, "recentActivity");
        kotlin.jvm.internal.o.g(leakActivity, "leakActivity");
        kotlin.jvm.internal.o.g(systemMemInfo, "systemMemInfo");
        kotlin.jvm.internal.o.g(processState, "processState");
        kotlin.jvm.internal.o.g(buildTag, "buildTag");
        kotlin.jvm.internal.o.g(buildRevision, "buildRevision");
        this.f436684a = i59;
        this.f436685b = process;
        this.f436686c = iActive;
        this.f436687d = i57;
        this.f436688e = j29;
        this.f436689f = j56;
        this.f436690g = j48;
        this.f436691h = i76;
        this.f436692i = debugPssDetailK;
        this.f436693j = i68;
        this.f436694k = amsPssDetailK;
        this.f436695l = i69;
        this.f436696m = allProcessPssDetailK;
        this.f436697n = j39;
        this.f436698o = j46;
        this.f436699p = j47;
        this.f436700q = recentActivity;
        this.f436701r = leakActivity;
        this.f436702s = i58;
        this.f436703t = i78;
        this.f436704u = i79;
        this.f436705v = i86;
        this.f436706w = i87;
        this.f436707x = j49;
        this.f436708y = systemMemInfo;
        this.f436709z = processState;
        this.A = str12;
        this.B = i88;
        this.C = i89;
        this.D = buildTag;
        this.E = buildRevision;
        this.F = i96;
        this.G = iMyPid;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f436684a == j0Var.f436684a && kotlin.jvm.internal.o.b(this.f436685b, j0Var.f436685b) && this.f436686c == j0Var.f436686c && this.f436687d == j0Var.f436687d && this.f436688e == j0Var.f436688e && this.f436689f == j0Var.f436689f && this.f436690g == j0Var.f436690g && this.f436691h == j0Var.f436691h && kotlin.jvm.internal.o.b(this.f436692i, j0Var.f436692i) && this.f436693j == j0Var.f436693j && kotlin.jvm.internal.o.b(this.f436694k, j0Var.f436694k) && this.f436695l == j0Var.f436695l && kotlin.jvm.internal.o.b(this.f436696m, j0Var.f436696m) && this.f436697n == j0Var.f436697n && this.f436698o == j0Var.f436698o && this.f436699p == j0Var.f436699p && kotlin.jvm.internal.o.b(this.f436700q, j0Var.f436700q) && kotlin.jvm.internal.o.b(this.f436701r, j0Var.f436701r) && this.f436702s == j0Var.f436702s && this.f436703t == j0Var.f436703t && this.f436704u == j0Var.f436704u && this.f436705v == j0Var.f436705v && this.f436706w == j0Var.f436706w && this.f436707x == j0Var.f436707x && kotlin.jvm.internal.o.b(this.f436708y, j0Var.f436708y) && kotlin.jvm.internal.o.b(this.f436709z, j0Var.f436709z) && kotlin.jvm.internal.o.b(this.A, j0Var.A) && this.B == j0Var.B && this.C == j0Var.C && kotlin.jvm.internal.o.b(this.D, j0Var.D) && kotlin.jvm.internal.o.b(this.E, j0Var.E) && this.F == j0Var.F && this.G == j0Var.G;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.f436684a) * 31) + this.f436685b.hashCode()) * 31) + Integer.hashCode(this.f436686c)) * 31) + Integer.hashCode(this.f436687d)) * 31) + Long.hashCode(this.f436688e)) * 31) + Long.hashCode(this.f436689f)) * 31) + Long.hashCode(this.f436690g)) * 31) + Integer.hashCode(this.f436691h)) * 31) + this.f436692i.hashCode()) * 31) + Integer.hashCode(this.f436693j)) * 31) + this.f436694k.hashCode()) * 31) + Integer.hashCode(this.f436695l)) * 31) + this.f436696m.hashCode()) * 31) + Long.hashCode(this.f436697n)) * 31) + Long.hashCode(this.f436698o)) * 31) + Long.hashCode(this.f436699p)) * 31) + this.f436700q.hashCode()) * 31) + this.f436701r.hashCode()) * 31) + Integer.hashCode(this.f436702s)) * 31) + Integer.hashCode(this.f436703t)) * 31) + Integer.hashCode(this.f436704u)) * 31) + Integer.hashCode(this.f436705v)) * 31) + Integer.hashCode(this.f436706w)) * 31) + Long.hashCode(this.f436707x)) * 31) + this.f436708y.hashCode()) * 31) + this.f436709z.hashCode()) * 31;
        String str = this.A;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.B)) * 31) + Integer.hashCode(this.C)) * 31) + this.D.hashCode()) * 31) + this.E.hashCode()) * 31) + Integer.hashCode(this.F)) * 31) + Integer.hashCode(this.G);
    }

    public String toString() {
        return "Data(type=" + this.f436684a + ", process='" + this.f436685b + "', appForeground=" + this.f436686c + ", processForeground=" + this.f436687d + ", javaHeapByte=" + this.f436688e + ", nativeHeapByte=" + this.f436689f + ", vmSizeK=" + this.f436690g + ", debugPssK=" + this.f436691h + ", debugPssDetailK='" + this.f436692i + "', amsPssK=" + this.f436693j + ", amsPssDetailK='" + this.f436694k + "', allProcessPssSumK=" + this.f436695l + ", allProcessPssDetailK='" + this.f436696m + "', vmRss=" + this.f436697n + ", vmSwap=" + this.f436698o + ", threads=" + this.f436699p + ", recentActivity='" + this.f436700q + "', leakActivity='" + this.f436701r + "', activityLeakAnalyseEnable=" + this.f436702s + ", hasHprof=" + this.f436703t + ", memHookEnable=" + this.f436704u + ", hasSmaps=" + this.f436705v + ", is64bit=" + this.f436706w + ", bgDuration=" + this.f436707x + ", systemMemInfo='" + this.f436708y + "', processState='" + this.f436709z + "', extra=" + this.A + ", debugGraphicPssK=" + this.B + ", amsGraphicPssK=" + this.C + ", buildTag='" + this.D + "', buildRevision='" + this.E + "', hasDumpsysMemInfo=" + this.F + ", pid=" + this.G + ')';
    }
}
