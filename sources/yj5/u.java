package yj5;

import kk5.o0;

/* loaded from: classes5.dex */
public final class u extends w {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f437471a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o0 type) {
        super(null);
        kotlin.jvm.internal.o.g(type, "type");
        this.f437471a = type;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && kotlin.jvm.internal.o.b(this.f437471a, ((u) obj).f437471a);
    }

    public int hashCode() {
        return this.f437471a.hashCode();
    }

    public String toString() {
        return "LocalClass(type=" + this.f437471a + ')';
    }
}
