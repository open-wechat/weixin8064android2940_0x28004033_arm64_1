package yo;

import java.util.List;

/* loaded from: classes4.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f438089a;

    /* renamed from: b, reason: collision with root package name */
    public final List f438090b;

    public v0(String labelName, List labelId) {
        kotlin.jvm.internal.o.g(labelName, "labelName");
        kotlin.jvm.internal.o.g(labelId, "labelId");
        this.f438089a = labelName;
        this.f438090b = labelId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return kotlin.jvm.internal.o.b(this.f438089a, v0Var.f438089a) && kotlin.jvm.internal.o.b(this.f438090b, v0Var.f438090b);
    }

    public int hashCode() {
        return (this.f438089a.hashCode() * 31) + this.f438090b.hashCode();
    }

    public String toString() {
        return "SearchBarConnectListItem(labelName=" + this.f438089a + ", labelId=" + this.f438090b + ')';
    }
}
