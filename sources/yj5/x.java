package yj5;

import kk5.d3;
import kk5.n2;
import kk5.o0;
import kk5.r0;
import kk5.r1;
import kk5.z0;
import ti5.l0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class x extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(w value) {
        super(value);
        kotlin.jvm.internal.o.g(value, "value");
    }

    @Override // yj5.g
    public o0 a(v0 module) {
        o0 o0VarC;
        kotlin.jvm.internal.o.g(module, "module");
        r1.f291205e.getClass();
        r1 r1Var = r1.f291206f;
        qi5.o oVarH = module.h();
        oVarH.getClass();
        ti5.g gVarJ = oVarH.j(qi5.w.Q.h());
        if (gVarJ == null) {
            qi5.o.a(21);
            throw null;
        }
        Object obj = this.f437457a;
        w wVar = (w) obj;
        if (wVar instanceof u) {
            o0VarC = ((u) obj).f437471a;
        } else {
            if (!(wVar instanceof v)) {
                throw new oh5.j();
            }
            f fVar = ((v) obj).f437472a;
            sj5.b bVar = fVar.f437455a;
            ti5.g gVarA = l0.a(module, bVar);
            int i16 = fVar.f437456b;
            if (gVarA == null) {
                mk5.l lVar = mk5.l.f305725g;
                String string = bVar.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                o0VarC = mk5.m.c(lVar, string, String.valueOf(i16));
            } else {
                z0 z0VarK = gVarA.k();
                kotlin.jvm.internal.o.f(z0VarK, "getDefaultType(...)");
                o0 o0VarL = ok5.c.l(z0VarK);
                for (int i17 = 0; i17 < i16; i17++) {
                    o0VarL = module.h().h(d3.f291134f, o0VarL);
                }
                o0VarC = o0VarL;
            }
        }
        return r0.c(r1Var, gVarJ, ph5.b0.c(new n2(o0VarC)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f value) {
        super(new v(value));
        kotlin.jvm.internal.o.g(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(sj5.b classId, int i16) {
        this(new f(classId, i16));
        kotlin.jvm.internal.o.g(classId, "classId");
    }
}
