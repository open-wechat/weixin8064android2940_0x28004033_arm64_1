package yq0;

import java.util.List;

/* loaded from: classes5.dex */
public final class j2 {

    /* renamed from: b, reason: collision with root package name */
    public static final j2 f438544b = new j2(ph5.p0.f327427d);

    /* renamed from: a, reason: collision with root package name */
    public final List f438545a;

    public j2(List groupList) {
        kotlin.jvm.internal.o.g(groupList, "groupList");
        this.f438545a = groupList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j2) && kotlin.jvm.internal.o.b(this.f438545a, ((j2) obj).f438545a);
    }

    public int hashCode() {
        return this.f438545a.hashCode();
    }

    public String toString() {
        return "FilterModel(groupList=" + this.f438545a + ')';
    }
}
