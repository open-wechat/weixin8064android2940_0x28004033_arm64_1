package zk2;

import wq4.un3;

/* loaded from: classes3.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f445751a;

    /* renamed from: b, reason: collision with root package name */
    public final un3 f445752b;

    /* renamed from: c, reason: collision with root package name */
    public final int f445753c;

    /* renamed from: d, reason: collision with root package name */
    public final int f445754d;

    public r0(boolean z16, un3 hotSellOptions, int i16, int i17) {
        kotlin.jvm.internal.o.g(hotSellOptions, "hotSellOptions");
        this.f445751a = z16;
        this.f445752b = hotSellOptions;
        this.f445753c = i16;
        this.f445754d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f445751a == r0Var.f445751a && kotlin.jvm.internal.o.b(this.f445752b, r0Var.f445752b) && this.f445753c == r0Var.f445753c && this.f445754d == r0Var.f445754d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f445751a) * 31) + this.f445752b.hashCode()) * 31) + Integer.hashCode(this.f445753c)) * 31) + Integer.hashCode(this.f445754d);
    }

    public String toString() {
        return "AnimContentConfig(showAnim=" + this.f445751a + ", hotSellOptions=" + this.f445752b + ", fromSell=" + this.f445753c + ", toSell=" + this.f445754d + ')';
    }
}
