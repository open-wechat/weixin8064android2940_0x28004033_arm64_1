package yz1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gl0;
import wq4.jl0;
import wq4.lm0;

/* loaded from: classes7.dex */
public abstract class k0 {
    public static final oh5.l a(j0 urlItem) {
        kotlin.jvm.internal.o.g(urlItem, "urlItem");
        lm0 lm0Var = new lm0();
        lm0Var.i(urlItem.m());
        lm0Var.j(urlItem.x());
        lm0Var.p(urlItem.y());
        lm0Var.r(urlItem.z());
        if (x8.K0(lm0Var.f404218d) && !x8.K0(urlItem.A())) {
            lm0Var.r(urlItem.A());
        }
        if (x8.K0(lm0Var.f404220f) && !x8.K0(urlItem.r())) {
            lm0Var.j(urlItem.r());
        }
        lm0Var.o(urlItem.w());
        lm0Var.f404228q = urlItem.o();
        lm0Var.f404229r = true;
        lm0Var.f404230s = urlItem.k();
        lm0Var.f404231t = true;
        lm0Var.k(urlItem.s());
        lm0Var.s(urlItem.B());
        lm0Var.m(urlItem.t());
        LinkedList linkedListP = urlItem.p();
        lm0Var.f404236y.clear();
        Iterator it = linkedListP.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            gl0 gl0Var = new gl0();
            gl0Var.f400017e = jVar.getContent();
            gl0Var.f400016d = jVar.k();
            gl0Var.f400018f = jVar.m();
            lm0Var.f404236y.add(gl0Var);
        }
        jl0 jl0Var = new jl0();
        l0 l0VarU = urlItem.u();
        if (l0VarU != null) {
            jl0Var = new jl0();
            jl0Var.f402509m = l0VarU.u();
            jl0Var.f402510n = l0VarU.t();
            jl0Var.f402511o = l0VarU.s();
            jl0Var.f402514r = l0VarU.k();
            jl0Var.f402503d = l0VarU.o();
            jl0Var.f402517u = l0VarU.y();
            jl0Var.f402504e = l0VarU.p();
            jl0Var.f402505f = l0VarU.x();
            jl0Var.f402506g = l0VarU.w();
            jl0Var.f402507h = l0VarU.r();
            jl0Var.f402508i = l0VarU.m();
            jl0Var.f402512p = l0VarU.getFuncFlag();
        }
        return new oh5.l(lm0Var, jl0Var);
    }

    public static final j0 b(lm0 originUrl, jl0 jl0Var) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(originUrl, "originUrl");
        j0 j0Var = new j0();
        if (originUrl.f404223i) {
            j0Var.D(originUrl.f404222h);
        }
        if (originUrl.f404221g) {
            j0Var.M(originUrl.f404220f);
        }
        if (originUrl.f404225n) {
            j0Var.O(originUrl.f404224m);
        }
        if (originUrl.f404219e) {
            j0Var.P(originUrl.f404218d);
        }
        if (originUrl.f404219e) {
            j0Var.Q(originUrl.f404218d);
        }
        if (originUrl.f404221g) {
            j0Var.G(originUrl.f404220f);
        }
        if (originUrl.f404227p) {
            j0Var.L(originUrl.f404226o);
        }
        if (originUrl.f404229r) {
            j0Var.E(originUrl.f404228q);
        }
        if (originUrl.f404231t) {
            j0Var.C(originUrl.f404230s);
        }
        if (originUrl.B) {
            j0Var.H(originUrl.A);
        }
        if (originUrl.f404233v) {
            j0Var.R(originUrl.f404232u);
        }
        if (originUrl.f404235x) {
            j0Var.J(originUrl.f404234w);
        }
        if (originUrl.f404237z && (linkedList = originUrl.f404236y) != null && linkedList.size() != 0) {
            Iterator it = originUrl.f404236y.iterator();
            while (it.hasNext()) {
                gl0 gl0Var = (gl0) it.next();
                j jVar = new j();
                jVar.r(gl0Var.f400018f);
                jVar.p(gl0Var.f400016d);
                jVar.o(gl0Var.f400017e);
                j0Var.p().add(jVar);
            }
        }
        if (jl0Var != null) {
            l0 l0Var = new l0();
            l0Var.K(jl0Var.f402509m);
            l0Var.J(jl0Var.f402510n);
            l0Var.H(jl0Var.f402511o);
            l0Var.z(jl0Var.f402514r);
            l0Var.C(jl0Var.f402503d);
            l0Var.E(jl0Var.f402517u);
            l0Var.D(jl0Var.f402504e);
            l0Var.M(jl0Var.f402505f);
            l0Var.L(jl0Var.f402506g);
            l0Var.G(jl0Var.f402507h);
            l0Var.A(jl0Var.f402508i);
            l0Var.B(jl0Var.f402512p);
            j0Var.K(l0Var);
        }
        return j0Var;
    }
}
