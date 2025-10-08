package yc2;

/* loaded from: classes3.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f434566a;

    /* renamed from: b, reason: collision with root package name */
    public final long f434567b;

    /* renamed from: c, reason: collision with root package name */
    public final String f434568c;

    /* renamed from: d, reason: collision with root package name */
    public final long f434569d;

    /* renamed from: e, reason: collision with root package name */
    public final long f434570e;

    /* renamed from: f, reason: collision with root package name */
    public final u1 f434571f;

    /* renamed from: g, reason: collision with root package name */
    public final String f434572g;

    /* renamed from: h, reason: collision with root package name */
    public final long f434573h;

    /* renamed from: i, reason: collision with root package name */
    public final long f434574i;

    /* renamed from: j, reason: collision with root package name */
    public final String f434575j;

    /* renamed from: k, reason: collision with root package name */
    public final String f434576k;

    /* renamed from: l, reason: collision with root package name */
    public final long f434577l;

    /* renamed from: m, reason: collision with root package name */
    public final x3 f434578m;

    /* renamed from: n, reason: collision with root package name */
    public final String f434579n;

    /* renamed from: o, reason: collision with root package name */
    public final String f434580o;

    /* renamed from: p, reason: collision with root package name */
    public final String f434581p;

    /* renamed from: q, reason: collision with root package name */
    public final String f434582q;

    /* renamed from: r, reason: collision with root package name */
    public final String f434583r;

    /* renamed from: s, reason: collision with root package name */
    public final String f434584s;

    public u0(long j16, long j17, String str, long j18, long j19, u1 actionType, String str2, long j26, long j27, String str3, String str4, long j28, x3 enterType, String str5, String str6, String str7, String str8, String str9, String str10, int i16, kotlin.jvm.internal.i iVar) {
        long j29 = (i16 & 1) != 0 ? 0L : j16;
        long j36 = (i16 & 2) != 0 ? 0L : j17;
        String userName = (i16 & 4) != 0 ? "" : str;
        long j37 = (i16 & 8) != 0 ? 0L : j18;
        long j38 = (i16 & 16) != 0 ? -1L : j19;
        String commentscene = (i16 & 64) != 0 ? "" : str2;
        long j39 = (i16 & 128) != 0 ? 0L : j26;
        long j46 = (i16 & 256) != 0 ? 0L : j27;
        String shareUserName = (i16 & 512) != 0 ? "" : str3;
        String snsFeedid = (i16 & 1024) != 0 ? "" : str4;
        long j47 = j38;
        String sessionBuf = (i16 & 8192) != 0 ? "" : str5;
        String clickTabContextId = (i16 & 16384) != 0 ? "" : str6;
        long j48 = j37;
        String clickSubTabContextId = (i16 & 32768) != 0 ? "" : str7;
        String chnlExtra = (65536 & i16) != 0 ? "" : str8;
        long j49 = j36;
        String talkerUsername = (i16 & 131072) != 0 ? "" : str9;
        String gmsgId = (i16 & 262144) != 0 ? "" : str10;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(shareUserName, "shareUserName");
        kotlin.jvm.internal.o.g(snsFeedid, "snsFeedid");
        kotlin.jvm.internal.o.g(enterType, "enterType");
        kotlin.jvm.internal.o.g(sessionBuf, "sessionBuf");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        kotlin.jvm.internal.o.g(clickSubTabContextId, "clickSubTabContextId");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        kotlin.jvm.internal.o.g(talkerUsername, "talkerUsername");
        kotlin.jvm.internal.o.g(gmsgId, "gmsgId");
        this.f434566a = j29;
        this.f434567b = j49;
        this.f434568c = userName;
        this.f434569d = j48;
        this.f434570e = j47;
        this.f434571f = actionType;
        this.f434572g = commentscene;
        this.f434573h = j39;
        this.f434574i = j46;
        this.f434575j = shareUserName;
        this.f434576k = snsFeedid;
        this.f434577l = j28;
        this.f434578m = enterType;
        this.f434579n = sessionBuf;
        this.f434580o = clickTabContextId;
        this.f434581p = clickSubTabContextId;
        this.f434582q = chnlExtra;
        this.f434583r = talkerUsername;
        this.f434584s = gmsgId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f434566a == u0Var.f434566a && this.f434567b == u0Var.f434567b && kotlin.jvm.internal.o.b(this.f434568c, u0Var.f434568c) && this.f434569d == u0Var.f434569d && this.f434570e == u0Var.f434570e && this.f434571f == u0Var.f434571f && kotlin.jvm.internal.o.b(this.f434572g, u0Var.f434572g) && this.f434573h == u0Var.f434573h && this.f434574i == u0Var.f434574i && kotlin.jvm.internal.o.b(this.f434575j, u0Var.f434575j) && kotlin.jvm.internal.o.b(this.f434576k, u0Var.f434576k) && this.f434577l == u0Var.f434577l && this.f434578m == u0Var.f434578m && kotlin.jvm.internal.o.b(this.f434579n, u0Var.f434579n) && kotlin.jvm.internal.o.b(this.f434580o, u0Var.f434580o) && kotlin.jvm.internal.o.b(this.f434581p, u0Var.f434581p) && kotlin.jvm.internal.o.b(this.f434582q, u0Var.f434582q) && kotlin.jvm.internal.o.b(this.f434583r, u0Var.f434583r) && kotlin.jvm.internal.o.b(this.f434584s, u0Var.f434584s);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((Long.hashCode(this.f434566a) * 31) + Long.hashCode(this.f434567b)) * 31) + this.f434568c.hashCode()) * 31) + Long.hashCode(this.f434569d)) * 31) + Long.hashCode(this.f434570e)) * 31) + this.f434571f.hashCode()) * 31) + this.f434572g.hashCode()) * 31) + Long.hashCode(this.f434573h)) * 31) + Long.hashCode(this.f434574i)) * 31) + this.f434575j.hashCode()) * 31) + this.f434576k.hashCode()) * 31) + Long.hashCode(this.f434577l)) * 31) + this.f434578m.hashCode()) * 31) + this.f434579n.hashCode()) * 31) + this.f434580o.hashCode()) * 31) + this.f434581p.hashCode()) * 31) + this.f434582q.hashCode()) * 31) + this.f434583r.hashCode()) * 31) + this.f434584s.hashCode();
    }

    public String toString() {
        return "HellVisitorEnterData(feedId=" + this.f434566a + ", liveId=" + this.f434567b + ", userName=" + this.f434568c + ", index=" + this.f434569d + ", onlineNum=" + this.f434570e + ", actionType=" + this.f434571f + ", commentscene=" + this.f434572g + ", enterStatus=" + this.f434573h + ", shareType=" + this.f434574i + ", shareUserName=" + this.f434575j + ", snsFeedid=" + this.f434576k + ", enterTime=" + this.f434577l + ", enterType=" + this.f434578m + ", sessionBuf=" + this.f434579n + ", clickTabContextId=" + this.f434580o + ", clickSubTabContextId=" + this.f434581p + ", chnlExtra=" + this.f434582q + ", talkerUsername=" + this.f434583r + ", gmsgId=" + this.f434584s + ')';
    }
}
