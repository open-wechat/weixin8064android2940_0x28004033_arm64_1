package z92;

import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f442894a;

    /* renamed from: b, reason: collision with root package name */
    public final String f442895b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f442896c;

    /* renamed from: d, reason: collision with root package name */
    public final int f442897d;

    public a(int i16, String content, boolean z16, int i17) {
        o.g(content, "content");
        this.f442894a = i16;
        this.f442895b = content;
        this.f442896c = z16;
        this.f442897d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f442894a == aVar.f442894a && o.b(this.f442895b, aVar.f442895b) && this.f442896c == aVar.f442896c && this.f442897d == aVar.f442897d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f442894a) * 31) + this.f442895b.hashCode()) * 31) + Boolean.hashCode(this.f442896c)) * 31) + Integer.hashCode(this.f442897d);
    }

    public String toString() {
        return "PayMicDataModel(requestType=" + this.f442894a + ", content=" + this.f442895b + ", isAnonymous=" + this.f442896c + ", wecoinCount=" + this.f442897d + ')';
    }
}
