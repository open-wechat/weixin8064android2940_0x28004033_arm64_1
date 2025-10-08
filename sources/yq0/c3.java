package yq0;

import java.util.List;

/* loaded from: classes5.dex */
public final class c3 {

    /* renamed from: b, reason: collision with root package name */
    public static final c3 f438488b = new c3(ph5.p0.f327427d);

    /* renamed from: a, reason: collision with root package name */
    public final List f438489a;

    public c3(List groupList) {
        kotlin.jvm.internal.o.g(groupList, "groupList");
        this.f438489a = groupList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c3) && kotlin.jvm.internal.o.b(this.f438489a, ((c3) obj).f438489a);
    }

    public int hashCode() {
        return this.f438489a.hashCode();
    }

    public String toString() {
        return "MakeupModel(groupList=" + this.f438489a + ')';
    }
}
