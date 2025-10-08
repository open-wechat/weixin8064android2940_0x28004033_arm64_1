package zd2;

/* loaded from: classes3.dex */
public final class q1 {

    /* renamed from: a, reason: collision with root package name */
    public w1 f444008a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f444009b;

    /* renamed from: c, reason: collision with root package name */
    public final r1 f444010c;

    /* renamed from: d, reason: collision with root package name */
    public final u1 f444011d;

    public q1(w1 commentMode, boolean z16, r1 danmakuConfig, u1 speed) {
        kotlin.jvm.internal.o.g(commentMode, "commentMode");
        kotlin.jvm.internal.o.g(danmakuConfig, "danmakuConfig");
        kotlin.jvm.internal.o.g(speed, "speed");
        this.f444008a = commentMode;
        this.f444009b = z16;
        this.f444010c = danmakuConfig;
        this.f444011d = speed;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.f444008a == q1Var.f444008a && this.f444009b == q1Var.f444009b && kotlin.jvm.internal.o.b(this.f444010c, q1Var.f444010c) && kotlin.jvm.internal.o.b(this.f444011d, q1Var.f444011d);
    }

    public int hashCode() {
        return (((((this.f444008a.hashCode() * 31) + Boolean.hashCode(this.f444009b)) * 31) + this.f444010c.hashCode()) * 31) + this.f444011d.hashCode();
    }

    public String toString() {
        return "Config(commentMode=" + this.f444008a + ", enablePrivilegeFloatMsg=" + this.f444009b + ", danmakuConfig=" + this.f444010c + ", speed=" + this.f444011d + ')';
    }
}
