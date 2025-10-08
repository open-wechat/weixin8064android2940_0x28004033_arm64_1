package zd2;

/* loaded from: classes3.dex */
public final class n5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f443959a;

    /* renamed from: b, reason: collision with root package name */
    public final int f443960b;

    /* renamed from: c, reason: collision with root package name */
    public final qb2.g f443961c;

    /* renamed from: d, reason: collision with root package name */
    public final int f443962d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f443963e;

    public n5(String curGiftId, int i16, qb2.g comboData, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(curGiftId, "curGiftId");
        kotlin.jvm.internal.o.g(comboData, "comboData");
        this.f443959a = curGiftId;
        this.f443960b = i16;
        this.f443961c = comboData;
        this.f443962d = i17;
        this.f443963e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n5)) {
            return false;
        }
        n5 n5Var = (n5) obj;
        return kotlin.jvm.internal.o.b(this.f443959a, n5Var.f443959a) && this.f443960b == n5Var.f443960b && kotlin.jvm.internal.o.b(this.f443961c, n5Var.f443961c) && this.f443962d == n5Var.f443962d && this.f443963e == n5Var.f443963e;
    }

    public int hashCode() {
        return (((((((this.f443959a.hashCode() * 31) + Integer.hashCode(this.f443960b)) * 31) + this.f443961c.hashCode()) * 31) + Integer.hashCode(this.f443962d)) * 31) + Boolean.hashCode(this.f443963e);
    }

    public String toString() {
        return "QuotaSendGiftData(curGiftId=" + this.f443959a + ", clickCnt=" + this.f443960b + ", comboData=" + this.f443961c + ", diffCnt=" + this.f443962d + ", isFromPatchSend=" + this.f443963e + ')';
    }
}
