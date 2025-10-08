package zd2;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f443833a;

    /* renamed from: b, reason: collision with root package name */
    public final String f443834b;

    /* renamed from: c, reason: collision with root package name */
    public final int f443835c;

    public i0(LinkedList linkedList, String str, int i16) {
        this.f443833a = linkedList;
        this.f443834b = str;
        this.f443835c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return kotlin.jvm.internal.o.b(this.f443833a, i0Var.f443833a) && kotlin.jvm.internal.o.b(this.f443834b, i0Var.f443834b) && this.f443835c == i0Var.f443835c;
    }

    public int hashCode() {
        LinkedList linkedList = this.f443833a;
        int iHashCode = (linkedList == null ? 0 : linkedList.hashCode()) * 31;
        String str = this.f443834b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.f443835c);
    }

    public String toString() {
        return "LiveCheerInfo(cheerIconInfo=" + this.f443833a + ", cheerBtnUrl=" + this.f443834b + ", enable=" + this.f443835c + ')';
    }
}
