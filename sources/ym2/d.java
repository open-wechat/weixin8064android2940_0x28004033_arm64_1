package ym2;

import c75.s0;
import java.util.LinkedList;
import ph5.c0;
import sf2.j5;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final j5 f437790a;

    /* renamed from: b, reason: collision with root package name */
    public final s0 f437791b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f437792c;

    public d(j5 j5Var, s0 s0Var) {
        this.f437790a = j5Var;
        this.f437791b = s0Var;
        this.f437792c = new LinkedList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f437790a, dVar.f437790a) && kotlin.jvm.internal.o.b(this.f437791b, dVar.f437791b);
    }

    public int hashCode() {
        j5 j5Var = this.f437790a;
        int iHashCode = (j5Var == null ? 0 : j5Var.hashCode()) * 31;
        s0 s0Var = this.f437791b;
        return iHashCode + (s0Var != null ? s0Var.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("VisibilityFeed:");
        int i16 = 0;
        for (Object obj : this.f437792c) {
            int i17 = i16 + 1;
            Integer numValueOf = null;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            sb6.append("[index:" + i16);
            StringBuilder sb7 = new StringBuilder("type:");
            j5 j5Var = ((d) obj).f437790a;
            if (j5Var != null) {
                numValueOf = Integer.valueOf(j5Var.h());
            }
            sb7.append(numValueOf);
            sb7.append(']');
            sb6.append(sb7.toString());
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public /* synthetic */ d(j5 j5Var, s0 s0Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : j5Var, (i16 & 2) != 0 ? null : s0Var);
    }
}
