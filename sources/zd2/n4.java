package zd2;

import wq4.ws1;

/* loaded from: classes3.dex */
public final class n4 {

    /* renamed from: a, reason: collision with root package name */
    public int f443955a;

    /* renamed from: b, reason: collision with root package name */
    public int f443956b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f443957c;

    /* renamed from: d, reason: collision with root package name */
    public ws1 f443958d;

    public n4(int i16, int i17, boolean z16, ws1 lotteryInfo, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? -1 : i17;
        z16 = (i18 & 4) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        this.f443955a = i16;
        this.f443956b = i17;
        this.f443957c = z16;
        this.f443958d = lotteryInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) obj;
        return this.f443955a == n4Var.f443955a && this.f443956b == n4Var.f443956b && this.f443957c == n4Var.f443957c && kotlin.jvm.internal.o.b(this.f443958d, n4Var.f443958d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f443955a) * 31) + Integer.hashCode(this.f443956b)) * 31) + Boolean.hashCode(this.f443957c)) * 31) + this.f443958d.hashCode();
    }

    public String toString() {
        return "localStatus:" + this.f443955a + ",localRemainTime:" + this.f443956b + ",haveLottering:" + this.f443957c + ", lotteryInfo:" + ah0.b0.g(this.f443958d);
    }
}
