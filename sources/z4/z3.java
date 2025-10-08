package z4;

import java.util.List;

/* loaded from: classes6.dex */
public final class z3 extends a4 {

    /* renamed from: a */
    public final List f441855a;

    /* renamed from: b */
    public final Object f441856b;

    /* renamed from: c */
    public final Object f441857c;

    /* renamed from: d */
    public final int f441858d;

    /* renamed from: e */
    public final int f441859e;

    static {
        new z3(ph5.p0.f327427d, null, null, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(List data, Object obj, Object obj2, int i16, int i17) {
        super(null);
        kotlin.jvm.internal.o.g(data, "data");
        this.f441855a = data;
        this.f441856b = obj;
        this.f441857c = obj2;
        this.f441858d = i16;
        this.f441859e = i17;
        if (!(i16 == Integer.MIN_VALUE || i16 >= 0)) {
            throw new IllegalArgumentException("itemsBefore cannot be negative".toString());
        }
        if (!(i17 == Integer.MIN_VALUE || i17 >= 0)) {
            throw new IllegalArgumentException("itemsAfter cannot be negative".toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return kotlin.jvm.internal.o.b(this.f441855a, z3Var.f441855a) && kotlin.jvm.internal.o.b(this.f441856b, z3Var.f441856b) && kotlin.jvm.internal.o.b(this.f441857c, z3Var.f441857c) && this.f441858d == z3Var.f441858d && this.f441859e == z3Var.f441859e;
    }

    public int hashCode() {
        List list = this.f441855a;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        Object obj = this.f441856b;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.f441857c;
        return ((((iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + Integer.hashCode(this.f441858d)) * 31) + Integer.hashCode(this.f441859e);
    }

    public String toString() {
        return "Page(data=" + this.f441855a + ", prevKey=" + this.f441856b + ", nextKey=" + this.f441857c + ", itemsBefore=" + this.f441858d + ", itemsAfter=" + this.f441859e + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z3(List data, Object obj, Object obj2) {
        this(data, obj, obj2, Integer.MIN_VALUE, Integer.MIN_VALUE);
        kotlin.jvm.internal.o.g(data, "data");
    }
}
