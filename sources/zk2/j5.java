package zk2;

/* loaded from: classes3.dex */
public final class j5 {

    /* renamed from: a, reason: collision with root package name */
    public final float f445579a;

    /* renamed from: b, reason: collision with root package name */
    public final float f445580b;

    /* renamed from: c, reason: collision with root package name */
    public final float f445581c;

    /* renamed from: d, reason: collision with root package name */
    public final float f445582d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f445583e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f445584f;

    /* renamed from: g, reason: collision with root package name */
    public final float f445585g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f445586h;

    /* renamed from: i, reason: collision with root package name */
    public final float f445587i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f445588j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f445589k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f445590l;

    public j5(float f16, float f17, float f18, float f19, boolean z16, boolean z17, float f26, boolean z18, float f27, boolean z19, boolean z26, boolean z27, int i16, kotlin.jvm.internal.i iVar) {
        z19 = (i16 & 512) != 0 ? false : z19;
        z26 = (i16 & 1024) != 0 ? false : z26;
        z27 = (i16 & 2048) != 0 ? true : z27;
        this.f445579a = f16;
        this.f445580b = f17;
        this.f445581c = f18;
        this.f445582d = f19;
        this.f445583e = z16;
        this.f445584f = z17;
        this.f445585g = f26;
        this.f445586h = z18;
        this.f445587i = f27;
        this.f445588j = z19;
        this.f445589k = z26;
        this.f445590l = z27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        return Float.compare(this.f445579a, j5Var.f445579a) == 0 && Float.compare(this.f445580b, j5Var.f445580b) == 0 && Float.compare(this.f445581c, j5Var.f445581c) == 0 && Float.compare(this.f445582d, j5Var.f445582d) == 0 && this.f445583e == j5Var.f445583e && this.f445584f == j5Var.f445584f && Float.compare(this.f445585g, j5Var.f445585g) == 0 && this.f445586h == j5Var.f445586h && Float.compare(this.f445587i, j5Var.f445587i) == 0 && this.f445588j == j5Var.f445588j && this.f445589k == j5Var.f445589k && this.f445590l == j5Var.f445590l;
    }

    public int hashCode() {
        return (((((((((((((((((((((Float.hashCode(this.f445579a) * 31) + Float.hashCode(this.f445580b)) * 31) + Float.hashCode(this.f445581c)) * 31) + Float.hashCode(this.f445582d)) * 31) + Boolean.hashCode(this.f445583e)) * 31) + Boolean.hashCode(this.f445584f)) * 31) + Float.hashCode(this.f445585g)) * 31) + Boolean.hashCode(this.f445586h)) * 31) + Float.hashCode(this.f445587i)) * 31) + Boolean.hashCode(this.f445588j)) * 31) + Boolean.hashCode(this.f445589k)) * 31) + Boolean.hashCode(this.f445590l);
    }

    public String toString() {
        return "Config(sellPriceSizePx=" + this.f445579a + ", sellWordingSizePx=" + this.f445580b + ", priceBeginSize=" + this.f445581c + ", priceSuffixSizePx=" + this.f445582d + ", showSellWording=" + this.f445583e + ", showSellWordingBg=" + this.f445584f + ", marketPriceSizePx=" + this.f445585g + ", showMarketPrice=" + this.f445586h + ", maxWidth=" + this.f445587i + ", showBeginPrice=" + this.f445588j + ", showPriceSuffix=" + this.f445589k + ", forceLight=" + this.f445590l + ')';
    }
}
