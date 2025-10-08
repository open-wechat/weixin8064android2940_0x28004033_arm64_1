package yq0;

import java.util.List;

/* loaded from: classes.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f438527a;

    /* renamed from: b, reason: collision with root package name */
    public final List f438528b;

    public h2(String name, List itemList) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(itemList, "itemList");
        this.f438527a = name;
        this.f438528b = itemList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return kotlin.jvm.internal.o.b(this.f438527a, h2Var.f438527a) && kotlin.jvm.internal.o.b(this.f438528b, h2Var.f438528b);
    }

    public int hashCode() {
        return (this.f438527a.hashCode() * 31) + this.f438528b.hashCode();
    }

    public String toString() {
        return "FilterGroup(name=" + this.f438527a + ", itemList=" + this.f438528b + ')';
    }
}
