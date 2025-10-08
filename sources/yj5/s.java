package yj5;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kk5.c2;
import kk5.r0;
import kk5.r1;
import kk5.z0;
import ph5.n0;
import ph5.p0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class s implements c2 {

    /* renamed from: a */
    public final long f437466a;

    /* renamed from: b */
    public final v0 f437467b;

    /* renamed from: c */
    public final Set f437468c;

    /* renamed from: d */
    public final z0 f437469d;

    /* renamed from: e */
    public final oh5.g f437470e;

    public s(long j16, v0 v0Var, Set set, kotlin.jvm.internal.i iVar) {
        r1.f291205e.getClass();
        this.f437469d = r0.b(r1.f291206f, this, false);
        this.f437470e = oh5.h.a(new q(this));
        this.f437466a = j16;
        this.f437467b = v0Var;
        this.f437468c = set;
    }

    @Override // kk5.c2
    public Collection a() {
        return (List) this.f437470e.getValue();
    }

    @Override // kk5.c2
    public List getParameters() {
        return p0.f327427d;
    }

    @Override // kk5.c2
    public qi5.o h() {
        return this.f437467b.h();
    }

    @Override // kk5.c2
    public ti5.j i() {
        return null;
    }

    @Override // kk5.c2
    public boolean j() {
        return false;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("IntegerLiteralType");
        sb6.append("[" + n0.e0(this.f437468c, ",", null, null, 0, null, r.f437465d, 30, null) + ']');
        return sb6.toString();
    }
}
