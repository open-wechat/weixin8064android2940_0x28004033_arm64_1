package y75;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: i, reason: collision with root package name */
    public static final AtomicLong f432793i = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    public final int f432794a;

    /* renamed from: b, reason: collision with root package name */
    public final i85.a f432795b;

    /* renamed from: c, reason: collision with root package name */
    public final int f432796c;

    /* renamed from: d, reason: collision with root package name */
    public final int f432797d;

    /* renamed from: e, reason: collision with root package name */
    public final int f432798e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f432799f;

    /* renamed from: g, reason: collision with root package name */
    public final int f432800g;

    /* renamed from: h, reason: collision with root package name */
    public final long f432801h;

    public a(int i16, i85.a dataBuffer, int i17, int i18, int i19, boolean z16, int i26) {
        o.g(dataBuffer, "dataBuffer");
        this.f432794a = i16;
        this.f432795b = dataBuffer;
        this.f432796c = i17;
        this.f432797d = i18;
        this.f432798e = i19;
        this.f432799f = z16;
        this.f432800g = i26;
        this.f432801h = f432793i.incrementAndGet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f432794a == aVar.f432794a && o.b(this.f432795b, aVar.f432795b) && this.f432796c == aVar.f432796c && this.f432797d == aVar.f432797d && this.f432798e == aVar.f432798e && this.f432799f == aVar.f432799f && this.f432800g == aVar.f432800g;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f432794a) * 31) + this.f432795b.hashCode()) * 31) + Integer.hashCode(this.f432796c)) * 31) + Integer.hashCode(this.f432797d)) * 31) + Integer.hashCode(this.f432798e)) * 31) + Boolean.hashCode(this.f432799f)) * 31) + Integer.hashCode(this.f432800g);
    }

    public String toString() {
        return "DecodeResult(memberId=" + this.f432794a + ", dataBuffer=" + this.f432795b + ", w=" + this.f432796c + ", h=" + this.f432797d + ", format=" + this.f432798e + ", screenFrame=" + this.f432799f + ", ori=" + this.f432800g + ')';
    }
}
