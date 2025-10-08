package yc2;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes3.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f434510a;

    /* renamed from: b, reason: collision with root package name */
    public final long f434511b;

    /* renamed from: c, reason: collision with root package name */
    public final String f434512c;

    /* renamed from: d, reason: collision with root package name */
    public final long f434513d;

    /* renamed from: e, reason: collision with root package name */
    public final long f434514e;

    /* renamed from: f, reason: collision with root package name */
    public final u1 f434515f;

    /* renamed from: g, reason: collision with root package name */
    public final String f434516g;

    /* renamed from: h, reason: collision with root package name */
    public final long f434517h;

    /* renamed from: i, reason: collision with root package name */
    public final long f434518i;

    /* renamed from: j, reason: collision with root package name */
    public final String f434519j;

    /* renamed from: k, reason: collision with root package name */
    public final String f434520k;

    /* renamed from: l, reason: collision with root package name */
    public final int f434521l;

    /* renamed from: m, reason: collision with root package name */
    public final String f434522m;

    /* renamed from: n, reason: collision with root package name */
    public final String f434523n;

    /* renamed from: o, reason: collision with root package name */
    public String f434524o;

    /* renamed from: p, reason: collision with root package name */
    public final String f434525p;

    /* renamed from: q, reason: collision with root package name */
    public final FinderObject f434526q;

    public t0(long j16, long j17, String str, long j18, long j19, u1 actionType, String str2, long j26, long j27, String str3, String str4, int i16, String str5, String str6, String str7, String str8, FinderObject finderObject, int i17, kotlin.jvm.internal.i iVar) {
        long j28 = (i17 & 1) != 0 ? 0L : j16;
        long j29 = (i17 & 2) != 0 ? 0L : j17;
        String userName = (i17 & 4) != 0 ? "" : str;
        long j36 = (i17 & 8) != 0 ? 0L : j18;
        long j37 = (i17 & 16) != 0 ? -1L : j19;
        String commentscene = (i17 & 64) != 0 ? "" : str2;
        long j38 = (i17 & 128) != 0 ? 0L : j26;
        long j39 = (i17 & 256) != 0 ? 0L : j27;
        String shareUserName = (i17 & 512) != 0 ? "" : str3;
        long j46 = j38;
        String str9 = (i17 & 1024) != 0 ? "" : str4;
        int i18 = (i17 & 2048) != 0 ? 0 : i16;
        String clickTabContextId = (i17 & 4096) != 0 ? "" : str5;
        String str10 = str9;
        String clickSubTabContextId = (i17 & 8192) != 0 ? "" : str6;
        long j47 = j37;
        String chnlExtra = (i17 & 16384) != 0 ? "" : str7;
        String str11 = (32768 & i17) != 0 ? null : str8;
        FinderObject finderObject2 = (i17 & 65536) != 0 ? null : finderObject;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(shareUserName, "shareUserName");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        kotlin.jvm.internal.o.g(clickSubTabContextId, "clickSubTabContextId");
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        this.f434510a = j28;
        this.f434511b = j29;
        this.f434512c = userName;
        this.f434513d = j36;
        this.f434514e = j47;
        this.f434515f = actionType;
        this.f434516g = commentscene;
        this.f434517h = j46;
        this.f434518i = j39;
        this.f434519j = shareUserName;
        this.f434520k = str10;
        this.f434521l = i18;
        this.f434522m = clickTabContextId;
        this.f434523n = clickSubTabContextId;
        this.f434524o = chnlExtra;
        this.f434525p = str11;
        this.f434526q = finderObject2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f434510a == t0Var.f434510a && this.f434511b == t0Var.f434511b && kotlin.jvm.internal.o.b(this.f434512c, t0Var.f434512c) && this.f434513d == t0Var.f434513d && this.f434514e == t0Var.f434514e && this.f434515f == t0Var.f434515f && kotlin.jvm.internal.o.b(this.f434516g, t0Var.f434516g) && this.f434517h == t0Var.f434517h && this.f434518i == t0Var.f434518i && kotlin.jvm.internal.o.b(this.f434519j, t0Var.f434519j) && kotlin.jvm.internal.o.b(this.f434520k, t0Var.f434520k) && this.f434521l == t0Var.f434521l && kotlin.jvm.internal.o.b(this.f434522m, t0Var.f434522m) && kotlin.jvm.internal.o.b(this.f434523n, t0Var.f434523n) && kotlin.jvm.internal.o.b(this.f434524o, t0Var.f434524o) && kotlin.jvm.internal.o.b(this.f434525p, t0Var.f434525p) && kotlin.jvm.internal.o.b(this.f434526q, t0Var.f434526q);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Long.hashCode(this.f434510a) * 31) + Long.hashCode(this.f434511b)) * 31) + this.f434512c.hashCode()) * 31) + Long.hashCode(this.f434513d)) * 31) + Long.hashCode(this.f434514e)) * 31) + this.f434515f.hashCode()) * 31) + this.f434516g.hashCode()) * 31) + Long.hashCode(this.f434517h)) * 31) + Long.hashCode(this.f434518i)) * 31) + this.f434519j.hashCode()) * 31;
        String str = this.f434520k;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f434521l)) * 31) + this.f434522m.hashCode()) * 31) + this.f434523n.hashCode()) * 31) + this.f434524o.hashCode()) * 31;
        String str2 = this.f434525p;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FinderObject finderObject = this.f434526q;
        return iHashCode3 + (finderObject != null ? finderObject.hashCode() : 0);
    }

    public String toString() {
        return "HellVisitorClickData(feedId=" + this.f434510a + ", liveId=" + this.f434511b + ", userName=" + this.f434512c + ", index=" + this.f434513d + ", onlineNum=" + this.f434514e + ", actionType=" + this.f434515f + ", commentscene=" + this.f434516g + ", enterStatus=" + this.f434517h + ", shareType=" + this.f434518i + ", shareUserName=" + this.f434519j + ", snsFeedid=" + this.f434520k + ", enterIconType=" + this.f434521l + ", clickTabContextId=" + this.f434522m + ", clickSubTabContextId=" + this.f434523n + ", chnlExtra=" + this.f434524o + ", contextId=" + this.f434525p + ", finderObject=" + this.f434526q + ')';
    }
}
