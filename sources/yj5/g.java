package yj5;

import kk5.o0;
import ti5.v0;

/* loaded from: classes14.dex */
public abstract class g {

    /* renamed from: a */
    public final Object f437457a;

    public g(Object obj) {
        this.f437457a = obj;
    }

    public abstract o0 a(v0 v0Var);

    public Object b() {
        return this.f437457a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            Object objB = b();
            g gVar = obj instanceof g ? (g) obj : null;
            if (!kotlin.jvm.internal.o.b(objB, gVar != null ? gVar.b() : null)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Object objB = b();
        if (objB != null) {
            return objB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
