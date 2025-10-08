package yc2;

import wq4.wl2;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final wl2 f433849a;

    /* renamed from: b, reason: collision with root package name */
    public final int f433850b;

    /* renamed from: c, reason: collision with root package name */
    public final String f433851c;

    /* renamed from: d, reason: collision with root package name */
    public final u1 f433852d;

    /* renamed from: e, reason: collision with root package name */
    public final String f433853e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f433854f;

    /* renamed from: g, reason: collision with root package name */
    public final String f433855g;

    public f0(wl2 contact, int i16, String feedId, u1 actionType, String commentscene, boolean z16, String nickName) {
        kotlin.jvm.internal.o.g(contact, "contact");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(actionType, "actionType");
        kotlin.jvm.internal.o.g(commentscene, "commentscene");
        kotlin.jvm.internal.o.g(nickName, "nickName");
        this.f433849a = contact;
        this.f433850b = i16;
        this.f433851c = feedId;
        this.f433852d = actionType;
        this.f433853e = commentscene;
        this.f433854f = z16;
        this.f433855g = nickName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return kotlin.jvm.internal.o.b(this.f433849a, f0Var.f433849a) && this.f433850b == f0Var.f433850b && kotlin.jvm.internal.o.b(this.f433851c, f0Var.f433851c) && this.f433852d == f0Var.f433852d && kotlin.jvm.internal.o.b(this.f433853e, f0Var.f433853e) && this.f433854f == f0Var.f433854f && kotlin.jvm.internal.o.b(this.f433855g, f0Var.f433855g);
    }

    public int hashCode() {
        return (((((((((((this.f433849a.hashCode() * 31) + Integer.hashCode(this.f433850b)) * 31) + this.f433851c.hashCode()) * 31) + this.f433852d.hashCode()) * 31) + this.f433853e.hashCode()) * 31) + Boolean.hashCode(this.f433854f)) * 31) + this.f433855g.hashCode();
    }

    public String toString() {
        return "HellLiveMixSearchItem(contact=" + this.f433849a + ", pos=" + this.f433850b + ", feedId=" + this.f433851c + ", actionType=" + this.f433852d + ", commentscene=" + this.f433853e + ", liveStatus=" + this.f433854f + ", nickName=" + this.f433855g + ')';
    }
}
