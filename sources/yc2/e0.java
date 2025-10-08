package yc2;

/* loaded from: classes3.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final sf2.t1 f433836a;

    /* renamed from: b, reason: collision with root package name */
    public final int f433837b;

    /* renamed from: c, reason: collision with root package name */
    public final String f433838c;

    /* renamed from: d, reason: collision with root package name */
    public final u1 f433839d;

    /* renamed from: e, reason: collision with root package name */
    public final String f433840e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f433841f;

    /* renamed from: g, reason: collision with root package name */
    public final String f433842g;

    public e0(sf2.t1 feed, int i16, String feedId, u1 actionType, String commentscene, boolean z16, String nickName) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        this.f433836a = feed;
        this.f433837b = i16;
        this.f433838c = feedId;
        this.f433839d = actionType;
        this.f433840e = commentscene;
        this.f433841f = z16;
        this.f433842g = nickName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return kotlin.jvm.internal.o.b(this.f433836a, e0Var.f433836a) && this.f433837b == e0Var.f433837b && kotlin.jvm.internal.o.b(this.f433838c, e0Var.f433838c) && this.f433839d == e0Var.f433839d && kotlin.jvm.internal.o.b(this.f433840e, e0Var.f433840e) && this.f433841f == e0Var.f433841f && kotlin.jvm.internal.o.b(this.f433842g, e0Var.f433842g);
    }

    public int hashCode() {
        return (((((((((((this.f433836a.hashCode() * 31) + Integer.hashCode(this.f433837b)) * 31) + this.f433838c.hashCode()) * 31) + this.f433839d.hashCode()) * 31) + this.f433840e.hashCode()) * 31) + Boolean.hashCode(this.f433841f)) * 31) + this.f433842g.hashCode();
    }

    public String toString() {
        return "HellLiveItem(feed=" + this.f433836a + ", pos=" + this.f433837b + ", feedId=" + this.f433838c + ", actionType=" + this.f433839d + ", commentscene=" + this.f433840e + ", liveStatus=" + this.f433841f + ", nickName=" + this.f433842g + ')';
    }
}
