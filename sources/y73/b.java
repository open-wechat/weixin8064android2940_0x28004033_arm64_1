package y73;

import java.io.Closeable;
import kotlin.jvm.internal.o;
import th5.l;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Closeable f432769a;

    /* renamed from: b, reason: collision with root package name */
    public final l f432770b;

    /* renamed from: c, reason: collision with root package name */
    public final int f432771c;

    public b(Closeable closable, l lVar, int i16) {
        o.g(closable, "closable");
        this.f432769a = closable;
        this.f432770b = lVar;
        this.f432771c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f432769a, bVar.f432769a) && o.b(this.f432770b, bVar.f432770b) && this.f432771c == bVar.f432771c;
    }

    public int hashCode() {
        int iHashCode = this.f432769a.hashCode() * 31;
        l lVar = this.f432770b;
        return ((iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31) + Integer.hashCode(this.f432771c);
    }

    public String toString() {
        return "ClosableInfo(closable=" + this.f432769a + ", coroutineContext=" + this.f432770b + ", stage=" + this.f432771c + ')';
    }
}
