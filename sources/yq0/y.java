package yq0;

import java.util.List;

/* loaded from: classes5.dex */
public final class y {

    /* renamed from: b, reason: collision with root package name */
    public static final y f438666b = new y(ph5.p0.f327427d);

    /* renamed from: a, reason: collision with root package name */
    public final List f438667a;

    public y(List groupList) {
        kotlin.jvm.internal.o.g(groupList, "groupList");
        this.f438667a = groupList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.o.b(this.f438667a, ((y) obj).f438667a);
    }

    public int hashCode() {
        return this.f438667a.hashCode();
    }

    public String toString() {
        return "BeautyModel(groupList=" + this.f438667a + ')';
    }
}
