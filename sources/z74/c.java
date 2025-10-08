package z74;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f442425a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f442426b;

    /* renamed from: c, reason: collision with root package name */
    public final String f442427c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f442428d;

    public c(float[] fArr, boolean z16, String mimeType, boolean z17) {
        kotlin.jvm.internal.o.g(mimeType, "mimeType");
        this.f442425a = fArr;
        this.f442426b = z16;
        this.f442427c = mimeType;
        this.f442428d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f442425a, cVar.f442425a) && this.f442426b == cVar.f442426b && kotlin.jvm.internal.o.b(this.f442427c, cVar.f442427c) && this.f442428d == cVar.f442428d;
    }

    public int hashCode() {
        float[] fArr = this.f442425a;
        return ((((((fArr == null ? 0 : Arrays.hashCode(fArr)) * 31) + Boolean.hashCode(this.f442426b)) * 31) + this.f442427c.hashCode()) * 31) + Boolean.hashCode(this.f442428d);
    }

    public String toString() {
        return "DecoderResult(data=" + Arrays.toString(this.f442425a) + ", isHardwareAccelerated=" + this.f442426b + ", mimeType=" + this.f442427c + ", isFfmepgDecode=" + this.f442428d + ')';
    }
}
