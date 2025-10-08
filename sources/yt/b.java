package yt;

import java.util.List;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f439238a;

    /* renamed from: b, reason: collision with root package name */
    public final List f439239b;

    public b(String groupName, List groupActions) {
        kotlin.jvm.internal.o.g(groupName, "groupName");
        kotlin.jvm.internal.o.g(groupActions, "groupActions");
        this.f439238a = groupName;
        this.f439239b = groupActions;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f439238a, bVar.f439238a) && kotlin.jvm.internal.o.b(this.f439239b, bVar.f439239b);
    }

    public int hashCode() {
        return (this.f439238a.hashCode() * 31) + this.f439239b.hashCode();
    }

    public String toString() {
        return "BrandCustomSharePanelActionGroup(groupName=" + this.f439238a + ", groupActions=" + this.f439239b + ')';
    }
}
