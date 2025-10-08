package z4;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class c4 {

    /* renamed from: a, reason: collision with root package name */
    public final List f441443a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f441444b;

    /* renamed from: c, reason: collision with root package name */
    public final h3 f441445c;

    /* renamed from: d, reason: collision with root package name */
    public final int f441446d;

    public c4(List pages, Integer num, h3 config, int i16) {
        kotlin.jvm.internal.o.g(pages, "pages");
        kotlin.jvm.internal.o.g(config, "config");
        this.f441443a = pages;
        this.f441444b = num;
        this.f441445c = config;
        this.f441446d = i16;
    }

    public final z3 a(int i16) {
        List list = this.f441443a;
        int i17 = 0;
        boolean z16 = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((z3) it.next()).f441855a.isEmpty()) {
                    z16 = false;
                    break;
                }
            }
        }
        if (z16) {
            return null;
        }
        int size = i16 - this.f441446d;
        while (i17 < ph5.c0.h(list) && size > ph5.c0.h(((z3) list.get(i17)).f441855a)) {
            size -= ((z3) list.get(i17)).f441855a.size();
            i17++;
        }
        return size < 0 ? (z3) ph5.n0.V(list) : (z3) list.get(i17);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c4) {
            c4 c4Var = (c4) obj;
            if (kotlin.jvm.internal.o.b(this.f441443a, c4Var.f441443a) && kotlin.jvm.internal.o.b(this.f441444b, c4Var.f441444b) && kotlin.jvm.internal.o.b(this.f441445c, c4Var.f441445c) && this.f441446d == c4Var.f441446d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f441443a.hashCode();
        Integer num = this.f441444b;
        return iHashCode + (num != null ? num.hashCode() : 0) + this.f441445c.hashCode() + Integer.hashCode(this.f441446d);
    }

    public String toString() {
        return "PagingState(pages=" + this.f441443a + ", anchorPosition=" + this.f441444b + ", config=" + this.f441445c + ", leadingPlaceholderCount=" + this.f441446d + ')';
    }
}
