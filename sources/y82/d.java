package y82;

import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f432856a;

    /* renamed from: b, reason: collision with root package name */
    public final int f432857b;

    /* renamed from: c, reason: collision with root package name */
    public final String f432858c;

    /* renamed from: d, reason: collision with root package name */
    public final int f432859d;

    /* renamed from: e, reason: collision with root package name */
    public final int f432860e;

    public d(e errorType, int i16, String errorMsg, int i17, int i18) {
        o.g(errorType, "errorType");
        o.g(errorMsg, "errorMsg");
        this.f432856a = errorType;
        this.f432857b = i16;
        this.f432858c = errorMsg;
        this.f432859d = i17;
        this.f432860e = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f432856a == dVar.f432856a && this.f432857b == dVar.f432857b && o.b(this.f432858c, dVar.f432858c) && this.f432859d == dVar.f432859d && this.f432860e == dVar.f432860e;
    }

    public int hashCode() {
        return (((((((this.f432856a.hashCode() * 31) + Integer.hashCode(this.f432857b)) * 31) + this.f432858c.hashCode()) * 31) + Integer.hashCode(this.f432859d)) * 31) + Integer.hashCode(this.f432860e);
    }

    public String toString() {
        return "SingErrorParams(errorType=" + this.f432856a + ", errorCode=" + this.f432857b + ", errorMsg=" + this.f432858c + ", sampleRate=" + this.f432859d + ", channel=" + this.f432860e + ')';
    }
}
