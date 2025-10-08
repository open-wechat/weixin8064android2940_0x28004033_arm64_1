package yj5;

import kk5.o0;
import kk5.z0;
import ti5.l0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class k extends g {

    /* renamed from: b */
    public final sj5.b f437460b;

    /* renamed from: c */
    public final sj5.g f437461c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(sj5.b enumClassId, sj5.g enumEntryName) {
        super(new oh5.l(enumClassId, enumEntryName));
        kotlin.jvm.internal.o.g(enumClassId, "enumClassId");
        kotlin.jvm.internal.o.g(enumEntryName, "enumEntryName");
        this.f437460b = enumClassId;
        this.f437461c = enumEntryName;
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        kotlin.jvm.internal.o.g(module, "module");
        sj5.b bVar = this.f437460b;
        ti5.g gVarA = l0.a(module, bVar);
        z0 z0VarK = null;
        if (gVarA != null) {
            int i16 = wj5.i.f392520a;
            if (!wj5.i.o(gVarA, ti5.h.f364886f)) {
                gVarA = null;
            }
            if (gVarA != null) {
                z0VarK = gVarA.k();
            }
        }
        if (z0VarK != null) {
            return z0VarK;
        }
        mk5.l lVar = mk5.l.G;
        String string = bVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String str = this.f437461c.f356877d;
        kotlin.jvm.internal.o.f(str, "toString(...)");
        return mk5.m.c(lVar, string, str);
    }

    @Override // yj5.g
    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f437460b.j());
        sb6.append('.');
        sb6.append(this.f437461c);
        return sb6.toString();
    }
}
