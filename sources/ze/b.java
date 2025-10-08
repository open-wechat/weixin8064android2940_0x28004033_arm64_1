package ze;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f444396a;

    /* renamed from: b, reason: collision with root package name */
    public final int f444397b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f444398c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f444399d;

    public b(int i16, int i17, Integer num, di5.a aVar) {
        this.f444396a = i16;
        this.f444397b = i17;
        this.f444398c = num;
        this.f444399d = aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f444396a == bVar.f444396a && this.f444397b == bVar.f444397b && o.b(this.f444398c, bVar.f444398c) && o.b(this.f444399d, bVar.f444399d);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f444396a) * 31) + Integer.hashCode(this.f444397b)) * 31;
        Integer num = this.f444398c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        di5.a aVar = this.f444399d;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "KeyboardHeightDispatchContent(keyboardHeight=" + this.f444396a + ", keyboardPanelHeight=" + this.f444397b + ", viewId=" + this.f444398c + ", dispatchCallback=" + this.f444399d + ')';
    }
}
