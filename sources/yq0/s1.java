package yq0;

import java.util.List;

/* loaded from: classes5.dex */
public final class s1 {

    /* renamed from: b, reason: collision with root package name */
    public static final s1 f438624b = new s1(ph5.p0.f327427d);

    /* renamed from: a, reason: collision with root package name */
    public final List f438625a;

    public s1(List groupList) {
        kotlin.jvm.internal.o.g(groupList, "groupList");
        this.f438625a = groupList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s1) && kotlin.jvm.internal.o.b(this.f438625a, ((s1) obj).f438625a);
    }

    public int hashCode() {
        return this.f438625a.hashCode();
    }

    public String toString() {
        return "FaceEffectModel(groupList=" + this.f438625a + ')';
    }
}
