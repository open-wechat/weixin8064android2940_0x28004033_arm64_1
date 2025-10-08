package yc2;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public String f434248a;

    /* renamed from: b, reason: collision with root package name */
    public String f434249b;

    /* renamed from: c, reason: collision with root package name */
    public String f434250c;

    /* renamed from: d, reason: collision with root package name */
    public long f434251d;

    /* renamed from: e, reason: collision with root package name */
    public long f434252e;

    /* renamed from: f, reason: collision with root package name */
    public long f434253f;

    /* renamed from: g, reason: collision with root package name */
    public long f434254g;

    /* renamed from: h, reason: collision with root package name */
    public long f434255h;

    /* renamed from: i, reason: collision with root package name */
    public long f434256i;

    /* renamed from: j, reason: collision with root package name */
    public long f434257j;

    /* renamed from: k, reason: collision with root package name */
    public int f434258k;

    /* renamed from: l, reason: collision with root package name */
    public long f434259l;

    /* renamed from: m, reason: collision with root package name */
    public long f434260m;

    /* renamed from: n, reason: collision with root package name */
    public long f434261n;

    /* renamed from: o, reason: collision with root package name */
    public long f434262o;

    /* renamed from: p, reason: collision with root package name */
    public long f434263p;

    /* renamed from: q, reason: collision with root package name */
    public long f434264q;

    /* renamed from: r, reason: collision with root package name */
    public long f434265r;

    /* renamed from: s, reason: collision with root package name */
    public long f434266s;

    /* renamed from: t, reason: collision with root package name */
    public long f434267t;

    /* renamed from: u, reason: collision with root package name */
    public long f434268u;

    /* renamed from: v, reason: collision with root package name */
    public final HashMap f434269v;

    /* renamed from: w, reason: collision with root package name */
    public long f434270w;

    /* renamed from: x, reason: collision with root package name */
    public long f434271x;

    /* renamed from: y, reason: collision with root package name */
    public String f434272y;

    public p4(String str, String str2, String str3, long j16, long j17, long j18, long j19, long j26, long j27, long j28, int i16, long j29, long j36, long j37, long j38, long j39, long j46, long j47, long j48, long j49, long j56, HashMap map, long j57, long j58, String str4, int i17, kotlin.jvm.internal.i iVar) {
        String liveId = (i17 & 1) != 0 ? "" : str;
        String feedId = (i17 & 2) != 0 ? "" : str2;
        String description = (i17 & 4) != 0 ? "" : str3;
        long j59 = (i17 & 8) != 0 ? 0L : j16;
        long j66 = (i17 & 16) != 0 ? 0L : j17;
        long j67 = (i17 & 32) != 0 ? 0L : j18;
        long j68 = (i17 & 64) != 0 ? 0L : j19;
        long j69 = (i17 & 128) != 0 ? 0L : j26;
        long j76 = (i17 & 256) != 0 ? 0L : j27;
        long j77 = (i17 & 512) != 0 ? 0L : j28;
        int i18 = (i17 & 1024) != 0 ? 0 : i16;
        long j78 = (i17 & 2048) != 0 ? 0L : j29;
        long j79 = (i17 & 4096) != 0 ? 0L : j36;
        long j86 = (i17 & 8192) != 0 ? 0L : j37;
        long j87 = (i17 & 16384) != 0 ? 0L : j38;
        long j88 = (32768 & i17) != 0 ? 0L : j39;
        long j89 = (65536 & i17) != 0 ? 0L : j46;
        long j96 = (131072 & i17) != 0 ? 0L : j47;
        long j97 = (262144 & i17) != 0 ? 0L : j48;
        long j98 = (524288 & i17) != 0 ? 0L : j49;
        long j99 = (1048576 & i17) != 0 ? 0L : j56;
        HashMap promoteGoods = (2097152 & i17) != 0 ? new HashMap() : map;
        long j100 = (i17 & 4194304) != 0 ? 0L : j57;
        long j101 = (i17 & 8388608) != 0 ? 0L : j58;
        String shopWindowId = (i17 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? "" : str4;
        kotlin.jvm.internal.o.g(liveId, "liveId");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(promoteGoods, "promoteGoods");
        kotlin.jvm.internal.o.g(shopWindowId, "shopWindowId");
        this.f434248a = liveId;
        this.f434249b = feedId;
        this.f434250c = description;
        this.f434251d = j59;
        this.f434252e = j66;
        this.f434253f = j67;
        this.f434254g = j68;
        this.f434255h = j69;
        this.f434256i = j76;
        this.f434257j = j77;
        this.f434258k = i18;
        this.f434259l = j78;
        this.f434260m = j79;
        this.f434261n = j86;
        this.f434262o = j87;
        this.f434263p = j88;
        this.f434264q = j89;
        this.f434265r = j96;
        this.f434266s = j97;
        this.f434267t = j98;
        this.f434268u = j99;
        this.f434269v = promoteGoods;
        this.f434270w = j100;
        this.f434271x = j101;
        this.f434272y = shopWindowId;
    }

    public final long a() {
        return this.f434259l;
    }

    public final long b() {
        return this.f434270w;
    }

    public final void c(long j16) {
        this.f434259l = j16;
    }

    public final void d(long j16) {
        this.f434270w = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p4)) {
            return false;
        }
        p4 p4Var = (p4) obj;
        return kotlin.jvm.internal.o.b(this.f434248a, p4Var.f434248a) && kotlin.jvm.internal.o.b(this.f434249b, p4Var.f434249b) && kotlin.jvm.internal.o.b(this.f434250c, p4Var.f434250c) && this.f434251d == p4Var.f434251d && this.f434252e == p4Var.f434252e && this.f434253f == p4Var.f434253f && this.f434254g == p4Var.f434254g && this.f434255h == p4Var.f434255h && this.f434256i == p4Var.f434256i && this.f434257j == p4Var.f434257j && this.f434258k == p4Var.f434258k && this.f434259l == p4Var.f434259l && this.f434260m == p4Var.f434260m && this.f434261n == p4Var.f434261n && this.f434262o == p4Var.f434262o && this.f434263p == p4Var.f434263p && this.f434264q == p4Var.f434264q && this.f434265r == p4Var.f434265r && this.f434266s == p4Var.f434266s && this.f434267t == p4Var.f434267t && this.f434268u == p4Var.f434268u && kotlin.jvm.internal.o.b(this.f434269v, p4Var.f434269v) && this.f434270w == p4Var.f434270w && this.f434271x == p4Var.f434271x && kotlin.jvm.internal.o.b(this.f434272y, p4Var.f434272y);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((this.f434248a.hashCode() * 31) + this.f434249b.hashCode()) * 31) + this.f434250c.hashCode()) * 31) + Long.hashCode(this.f434251d)) * 31) + Long.hashCode(this.f434252e)) * 31) + Long.hashCode(this.f434253f)) * 31) + Long.hashCode(this.f434254g)) * 31) + Long.hashCode(this.f434255h)) * 31) + Long.hashCode(this.f434256i)) * 31) + Long.hashCode(this.f434257j)) * 31) + Integer.hashCode(this.f434258k)) * 31) + Long.hashCode(this.f434259l)) * 31) + Long.hashCode(this.f434260m)) * 31) + Long.hashCode(this.f434261n)) * 31) + Long.hashCode(this.f434262o)) * 31) + Long.hashCode(this.f434263p)) * 31) + Long.hashCode(this.f434264q)) * 31) + Long.hashCode(this.f434265r)) * 31) + Long.hashCode(this.f434266s)) * 31) + Long.hashCode(this.f434267t)) * 31) + Long.hashCode(this.f434268u)) * 31) + this.f434269v.hashCode()) * 31) + Long.hashCode(this.f434270w)) * 31) + Long.hashCode(this.f434271x)) * 31) + this.f434272y.hashCode();
    }

    public String toString() {
        return "LiveStaticsData_21056(liveId=" + this.f434248a + ", feedId=" + this.f434249b + ", description=" + this.f434250c + ", liveStartTimeMs=" + this.f434251d + ", liveEndTimeMs=" + this.f434252e + ", oriFansCount=" + this.f434253f + ", liveDurationSeconds=" + this.f434254g + ", audienceCount=" + this.f434255h + ", likeCount=" + this.f434256i + ", newFansNum=" + this.f434257j + ", errorCode=" + this.f434258k + ", floatingCount=" + this.f434259l + ", shareSnsCount=" + this.f434260m + ", shareSessionCount=" + this.f434261n + ", exchangeCameraCount=" + this.f434262o + ", complainCount=" + this.f434263p + ", allCommentCloseCount=" + this.f434264q + ", allCommentOpenCount=" + this.f434265r + ", personalCommentCloseCount=" + this.f434266s + ", personalCommentOpenCount=" + this.f434267t + ", kickOutCount=" + this.f434268u + ", promoteGoods=" + this.f434269v + ", topComment=" + this.f434270w + ", tickleTimes=" + this.f434271x + ", shopWindowId=" + this.f434272y + ')';
    }
}
