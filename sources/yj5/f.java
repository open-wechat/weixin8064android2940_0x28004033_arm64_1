package yj5;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.b f437455a;

    /* renamed from: b, reason: collision with root package name */
    public final int f437456b;

    public f(sj5.b classId, int i16) {
        kotlin.jvm.internal.o.g(classId, "classId");
        this.f437455a = classId;
        this.f437456b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f437455a, fVar.f437455a) && this.f437456b == fVar.f437456b;
    }

    public int hashCode() {
        return (this.f437455a.hashCode() * 31) + Integer.hashCode(this.f437456b);
    }

    public String toString() {
        int i16;
        StringBuilder sb6 = new StringBuilder();
        int i17 = 0;
        while (true) {
            i16 = this.f437456b;
            if (i17 >= i16) {
                break;
            }
            sb6.append("kotlin/Array<");
            i17++;
        }
        sb6.append(this.f437455a);
        for (int i18 = 0; i18 < i16; i18++) {
            sb6.append(">");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
