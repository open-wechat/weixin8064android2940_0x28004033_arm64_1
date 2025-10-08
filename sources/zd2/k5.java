package zd2;

/* loaded from: classes.dex */
public final class k5 {

    /* renamed from: a, reason: collision with root package name */
    public final md2.s4 f443885a;

    /* renamed from: b, reason: collision with root package name */
    public final long f443886b;

    /* renamed from: c, reason: collision with root package name */
    public String f443887c;

    /* renamed from: d, reason: collision with root package name */
    public String f443888d;

    public k5(md2.s4 noticeType, long j16) {
        kotlin.jvm.internal.o.g(noticeType, "noticeType");
        this.f443885a = noticeType;
        this.f443886b = j16;
        this.f443887c = "";
        this.f443888d = "";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5)) {
            return false;
        }
        k5 k5Var = (k5) obj;
        return this.f443885a == k5Var.f443885a && this.f443886b == k5Var.f443886b;
    }

    public int hashCode() {
        return (this.f443885a.hashCode() * 31) + Long.hashCode(this.f443886b);
    }

    public String toString() {
        return "ConsumeDialogShowData(noticeType=" + this.f443885a + ", reachAmountQuota=" + this.f443886b + ')';
    }
}
