package zk2;

/* loaded from: classes3.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f445728a;

    /* renamed from: b, reason: collision with root package name */
    public final int f445729b;

    /* renamed from: c, reason: collision with root package name */
    public final int f445730c;

    /* renamed from: d, reason: collision with root package name */
    public final int f445731d;

    /* renamed from: e, reason: collision with root package name */
    public final int f445732e;

    /* renamed from: f, reason: collision with root package name */
    public final int f445733f;

    public q0(int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        i16 = (i28 & 1) != 0 ? 800 : i16;
        i17 = (i28 & 2) != 0 ? 600 : i17;
        i18 = (i28 & 4) != 0 ? 1500 : i18;
        i19 = (i28 & 8) != 0 ? 300 : i19;
        i26 = (i28 & 16) != 0 ? 300 : i26;
        i27 = (i28 & 32) != 0 ? 800 : i27;
        this.f445728a = i16;
        this.f445729b = i17;
        this.f445730c = i18;
        this.f445731d = i19;
        this.f445732e = i26;
        this.f445733f = i27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f445728a == q0Var.f445728a && this.f445729b == q0Var.f445729b && this.f445730c == q0Var.f445730c && this.f445731d == q0Var.f445731d && this.f445732e == q0Var.f445732e && this.f445733f == q0Var.f445733f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f445728a) * 31) + Integer.hashCode(this.f445729b)) * 31) + Integer.hashCode(this.f445730c)) * 31) + Integer.hashCode(this.f445731d)) * 31) + Integer.hashCode(this.f445732e)) * 31) + Integer.hashCode(this.f445733f);
    }

    public String toString() {
        return "AnimConfig(bgEnterAnimDurMs=" + this.f445728a + ", descEnterDelayMs=" + this.f445729b + ", keepDurationMs=" + this.f445730c + ", transformDurMs=" + this.f445731d + ", tvDismissDurMs=" + this.f445732e + ", bgDismissDurMs=" + this.f445733f + ')';
    }
}
