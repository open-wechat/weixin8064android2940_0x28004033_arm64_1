package yc2;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import sf2.j5;

/* loaded from: classes3.dex */
public final class d0 {
    public static final b0 A = new b0(null);

    /* renamed from: a, reason: collision with root package name */
    public final j5 f433802a;

    /* renamed from: b, reason: collision with root package name */
    public final String f433803b;

    /* renamed from: c, reason: collision with root package name */
    public final int f433804c;

    /* renamed from: d, reason: collision with root package name */
    public final String f433805d;

    /* renamed from: e, reason: collision with root package name */
    public final long f433806e;

    /* renamed from: f, reason: collision with root package name */
    public final long f433807f;

    /* renamed from: g, reason: collision with root package name */
    public u1 f433808g;

    /* renamed from: h, reason: collision with root package name */
    public final String f433809h;

    /* renamed from: i, reason: collision with root package name */
    public final int f433810i;

    /* renamed from: j, reason: collision with root package name */
    public final String f433811j;

    /* renamed from: k, reason: collision with root package name */
    public final c0 f433812k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f433813l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f433814m;

    /* renamed from: n, reason: collision with root package name */
    public final int f433815n;

    /* renamed from: o, reason: collision with root package name */
    public final String f433816o;

    /* renamed from: p, reason: collision with root package name */
    public final String f433817p;

    /* renamed from: q, reason: collision with root package name */
    public String f433818q;

    /* renamed from: r, reason: collision with root package name */
    public final String f433819r;

    /* renamed from: s, reason: collision with root package name */
    public final long f433820s;

    /* renamed from: t, reason: collision with root package name */
    public final String f433821t;

    /* renamed from: u, reason: collision with root package name */
    public final int f433822u;

    /* renamed from: v, reason: collision with root package name */
    public final long f433823v;

    /* renamed from: w, reason: collision with root package name */
    public final int f433824w;

    /* renamed from: x, reason: collision with root package name */
    public final String f433825x;

    /* renamed from: y, reason: collision with root package name */
    public final String f433826y;

    /* renamed from: z, reason: collision with root package name */
    public final Integer f433827z;

    public d0(j5 j5Var, String str, int i16, String feedId, long j16, long j17, u1 actionType, String commentscene, int i17, String str2, c0 c0Var, boolean z16, boolean z17, int i18, String str3, String str4, String str5, String str6, long j18, String str7, int i19, long j19, int i26, String str8, String str9, Integer num, int i27, kotlin.jvm.internal.i iVar) {
        String str10 = (i27 & 2) != 0 ? "" : str;
        int i28 = (i27 & 256) != 0 ? -1 : i17;
        String nickName = (i27 & 512) != 0 ? "" : str2;
        c0 liveStatus = (i27 & 1024) != 0 ? c0.f433764d : c0Var;
        boolean z18 = (i27 & 2048) != 0 ? false : z16;
        boolean z19 = (i27 & 4096) != 0 ? false : z17;
        int i29 = (i27 & 8192) != 0 ? 0 : i18;
        String clickTabContextId = (i27 & 16384) != 0 ? "" : str3;
        String clickSubTabContextId = (32768 & i27) != 0 ? "" : str4;
        String str11 = (i27 & 65536) != 0 ? "" : str5;
        String str12 = (i27 & 131072) != 0 ? "" : str6;
        long j26 = (i27 & 262144) != 0 ? 0L : j18;
        String str13 = (i27 & 524288) != 0 ? "" : str7;
        int i36 = (i27 & 1048576) != 0 ? 0 : i19;
        long j27 = (i27 & 2097152) != 0 ? 0L : j19;
        int i37 = (i27 & 4194304) != 0 ? 0 : i26;
        String gmsgId = (i27 & 8388608) == 0 ? str8 : "";
        String str14 = (i27 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? null : str9;
        Integer num2 = (i27 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? 0 : num;
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(liveStatus, "liveStatus");
        kotlin.jvm.internal.o.g(clickTabContextId, "clickTabContextId");
        kotlin.jvm.internal.o.g(clickSubTabContextId, "clickSubTabContextId");
        Integer num3 = num2;
        String chnlExtra = str11;
        kotlin.jvm.internal.o.g(chnlExtra, "chnlExtra");
        String talkerUsername = str13;
        kotlin.jvm.internal.o.g(talkerUsername, "talkerUsername");
        kotlin.jvm.internal.o.g(gmsgId, "gmsgId");
        this.f433802a = j5Var;
        this.f433803b = str10;
        this.f433804c = i16;
        this.f433805d = feedId;
        this.f433806e = j16;
        this.f433807f = j17;
        this.f433808g = actionType;
        this.f433809h = commentscene;
        this.f433810i = i28;
        this.f433811j = nickName;
        this.f433812k = liveStatus;
        this.f433813l = z18;
        this.f433814m = z19;
        this.f433815n = i29;
        this.f433816o = clickTabContextId;
        this.f433817p = clickSubTabContextId;
        this.f433818q = str11;
        this.f433819r = str12;
        this.f433820s = j26;
        this.f433821t = talkerUsername;
        this.f433822u = i36;
        this.f433823v = j27;
        this.f433824w = i37;
        this.f433825x = gmsgId;
        this.f433826y = str14;
        this.f433827z = num3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.o.b(this.f433802a, d0Var.f433802a) && kotlin.jvm.internal.o.b(this.f433803b, d0Var.f433803b) && this.f433804c == d0Var.f433804c && kotlin.jvm.internal.o.b(this.f433805d, d0Var.f433805d) && this.f433806e == d0Var.f433806e && this.f433807f == d0Var.f433807f && this.f433808g == d0Var.f433808g && kotlin.jvm.internal.o.b(this.f433809h, d0Var.f433809h) && this.f433810i == d0Var.f433810i && kotlin.jvm.internal.o.b(this.f433811j, d0Var.f433811j) && this.f433812k == d0Var.f433812k && this.f433813l == d0Var.f433813l && this.f433814m == d0Var.f433814m && this.f433815n == d0Var.f433815n && kotlin.jvm.internal.o.b(this.f433816o, d0Var.f433816o) && kotlin.jvm.internal.o.b(this.f433817p, d0Var.f433817p) && kotlin.jvm.internal.o.b(this.f433818q, d0Var.f433818q) && kotlin.jvm.internal.o.b(this.f433819r, d0Var.f433819r) && this.f433820s == d0Var.f433820s && kotlin.jvm.internal.o.b(this.f433821t, d0Var.f433821t) && this.f433822u == d0Var.f433822u && this.f433823v == d0Var.f433823v && this.f433824w == d0Var.f433824w && kotlin.jvm.internal.o.b(this.f433825x, d0Var.f433825x) && kotlin.jvm.internal.o.b(this.f433826y, d0Var.f433826y) && kotlin.jvm.internal.o.b(this.f433827z, d0Var.f433827z);
    }

    public int hashCode() {
        j5 j5Var = this.f433802a;
        int iHashCode = (j5Var == null ? 0 : j5Var.hashCode()) * 31;
        String str = this.f433803b;
        int iHashCode2 = (((((((((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f433804c)) * 31) + this.f433805d.hashCode()) * 31) + Long.hashCode(this.f433806e)) * 31) + Long.hashCode(this.f433807f)) * 31) + this.f433808g.hashCode()) * 31) + this.f433809h.hashCode()) * 31) + Integer.hashCode(this.f433810i)) * 31) + this.f433811j.hashCode()) * 31) + this.f433812k.hashCode()) * 31) + Boolean.hashCode(this.f433813l)) * 31) + Boolean.hashCode(this.f433814m)) * 31) + Integer.hashCode(this.f433815n)) * 31) + this.f433816o.hashCode()) * 31) + this.f433817p.hashCode()) * 31) + this.f433818q.hashCode()) * 31;
        String str2 = this.f433819r;
        int iHashCode3 = (((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.f433820s)) * 31) + this.f433821t.hashCode()) * 31) + Integer.hashCode(this.f433822u)) * 31) + Long.hashCode(this.f433823v)) * 31) + Integer.hashCode(this.f433824w)) * 31) + this.f433825x.hashCode()) * 31;
        String str3 = this.f433826y;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f433827z;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "HellLiveFeed(feed=" + this.f433802a + ", userName=" + this.f433803b + ", pos=" + this.f433804c + ", feedId=" + this.f433805d + ", feedIdL=" + this.f433806e + ", liveId=" + this.f433807f + ", actionType=" + this.f433808g + ", commentscene=" + this.f433809h + ", onlineNum=" + this.f433810i + ", nickName=" + this.f433811j + ", liveStatus=" + this.f433812k + ", isLiveCard=" + this.f433813l + ", isSingleLiveAvatar=" + this.f433814m + ", shareType=" + this.f433815n + ", clickTabContextId=" + this.f433816o + ", clickSubTabContextId=" + this.f433817p + ", chnlExtra=" + this.f433818q + ", fromUsername=" + this.f433819r + ", enterIconType=" + this.f433820s + ", talkerUsername=" + this.f433821t + ", fromFeedType=" + this.f433822u + ", fromFeedId=" + this.f433823v + ", fromCommentScene=" + this.f433824w + ", gmsgId=" + this.f433825x + ", contextId=" + this.f433826y + ", liveShareScene=" + this.f433827z + ')';
    }
}
