package zd2;

/* loaded from: classes3.dex */
public final class w6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f444301a;

    /* renamed from: b, reason: collision with root package name */
    public final int f444302b;

    /* renamed from: c, reason: collision with root package name */
    public final int f444303c;

    /* renamed from: d, reason: collision with root package name */
    public final int f444304d;

    public w6(int i16, int i17, int i18, int i19) {
        this.f444301a = i16;
        this.f444302b = i17;
        this.f444303c = i18;
        this.f444304d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w6)) {
            return false;
        }
        w6 w6Var = (w6) obj;
        return this.f444301a == w6Var.f444301a && this.f444302b == w6Var.f444302b && this.f444303c == w6Var.f444303c && this.f444304d == w6Var.f444304d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f444301a) * 31) + Integer.hashCode(this.f444302b)) * 31) + Integer.hashCode(this.f444303c)) * 31) + Integer.hashCode(this.f444304d);
    }

    public String toString() {
        return "IndicatorData(pos=" + this.f444301a + ", viewX=" + this.f444302b + ", viewY=" + this.f444303c + ", viewHeight=" + this.f444304d + ')';
    }
}
