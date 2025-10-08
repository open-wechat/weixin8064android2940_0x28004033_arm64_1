package z4;

/* loaded from: classes12.dex */
public final class z4 extends b5 {

    /* renamed from: e, reason: collision with root package name */
    public final int f441860e;

    /* renamed from: f, reason: collision with root package name */
    public final int f441861f;

    public z4(int i16, int i17, int i18, int i19, int i26, int i27) {
        super(i18, i19, i26, i27, null);
        this.f441860e = i16;
        this.f441861f = i17;
    }

    @Override // z4.b5
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z4)) {
            return false;
        }
        z4 z4Var = (z4) obj;
        if (this.f441860e == z4Var.f441860e && this.f441861f == z4Var.f441861f) {
            if (this.f441417a == z4Var.f441417a) {
                if (this.f441418b == z4Var.f441418b) {
                    if (this.f441419c == z4Var.f441419c) {
                        if (this.f441420d == z4Var.f441420d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // z4.b5
    public int hashCode() {
        return super.hashCode() + Integer.hashCode(this.f441860e) + Integer.hashCode(this.f441861f);
    }

    public String toString() {
        return wk5.b0.c("ViewportHint.Access(\n            |    pageOffset=" + this.f441860e + ",\n            |    indexInPage=" + this.f441861f + ",\n            |    presentedItemsBefore=" + this.f441417a + ",\n            |    presentedItemsAfter=" + this.f441418b + ",\n            |    originalPageOffsetFirst=" + this.f441419c + ",\n            |    originalPageOffsetLast=" + this.f441420d + ",\n            |)", null, 1, null);
    }
}
