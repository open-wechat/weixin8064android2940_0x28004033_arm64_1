package z52;

import ah0.b0;
import kotlin.jvm.internal.o;
import wq4.a70;
import wq4.d70;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final c f441974a;

    /* renamed from: b, reason: collision with root package name */
    public final a70 f441975b;

    /* renamed from: c, reason: collision with root package name */
    public final d70 f441976c;

    public d(c type, a70 a70Var, d70 d70Var) {
        o.g(type, "type");
        this.f441974a = type;
        this.f441975b = a70Var;
        this.f441976c = d70Var;
    }

    public final String a() {
        String string;
        if (this.f441974a == c.f441971d) {
            a70 a70Var = this.f441975b;
            if (a70Var == null || (string = a70Var.getString(0)) == null) {
                return "";
            }
        } else {
            d70 d70Var = this.f441976c;
            if (d70Var == null || (string = d70Var.getString(6)) == null) {
                return "";
            }
        }
        return string;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f441974a == dVar.f441974a && o.b(this.f441975b, dVar.f441975b) && o.b(this.f441976c, dVar.f441976c);
    }

    public int hashCode() {
        int iHashCode = this.f441974a.hashCode() * 31;
        a70 a70Var = this.f441975b;
        int iHashCode2 = (iHashCode + (a70Var == null ? 0 : a70Var.hashCode())) * 31;
        d70 d70Var = this.f441976c;
        return iHashCode2 + (d70Var != null ? d70Var.hashCode() : 0);
    }

    public String toString() {
        c cVar = c.f441971d;
        c cVar2 = this.f441974a;
        if (cVar2 == cVar) {
            StringBuilder sb6 = new StringBuilder("type:");
            sb6.append(cVar2);
            sb6.append(";\t");
            Object obj = this.f441975b;
            sb6.append(b0.g(obj != null ? obj : ""));
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder("type:");
        sb7.append(cVar2);
        sb7.append(";\t");
        Object obj2 = this.f441976c;
        sb7.append(b0.g(obj2 != null ? obj2 : ""));
        return sb7.toString();
    }
}
