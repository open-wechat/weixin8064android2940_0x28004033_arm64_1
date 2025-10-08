package ye2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import nt0.kc;
import urgen.ur_54A4.UR_720C;
import wq4.im2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class b0 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ p0 f435114g;

    public b0(p0 p0Var) {
        this.f435114g = p0Var;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof g42.f) || (event instanceof h42.s) || (event instanceof com.tencent.mm.plugin.finder.megavideo.topstory.flow.d1);
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean z16 = ev5 instanceof h42.s;
        p0 p0Var = this.f435114g;
        if (z16) {
            h42.s sVar = (h42.s) ev5;
            if (sVar.f258965d != 6 || p0Var.f435188i == sVar.f258972k) {
                return;
            }
            m2.j(p0Var.f435182c, "lastCenterFeedId=" + ah0.v.t(p0Var.f435188i) + ", new centerFeedId=" + ah0.v.t(sVar.f258972k), null);
            p0Var.f435188i = sVar.f258972k;
            bf2.a aVarK = p0Var.k();
            aVarK.getClass();
            n53.w wVar = aVarK.f15055l;
            if (wVar != null) {
                UR_720C.UR_A58C(((n53.x) wVar).getCppPointer(), 7, "ViewIdMainFeed");
                return;
            }
            return;
        }
        if (!(ev5 instanceof com.tencent.mm.plugin.finder.megavideo.topstory.flow.d1)) {
            if (ev5 instanceof g42.f) {
                if (we2.u0.f391426a.g()) {
                    g42.f fVar = (g42.f) ev5;
                    int i16 = fVar.f236016d;
                    if (i16 == 4) {
                        bf2.a aVarK2 = p0Var.k();
                        long j16 = fVar.f236022j;
                        if (!aVarK2.f15048e && aVarK2.f15047d && !aVarK2.f15049f) {
                            aVarK2.f15049f = true;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            aVarK2.f15051h = jCurrentTimeMillis;
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.E(31240, 4, Integer.valueOf(aVarK2.f15045b), Long.valueOf(jCurrentTimeMillis - aVarK2.f15053j), 1, Long.valueOf(aVarK2.f15044a), Integer.valueOf(aVarK2.f15052i), ah0.v.t(j16));
                        }
                    } else if (i16 == 18) {
                        bf2.a aVarK3 = p0Var.k();
                        long j17 = fVar.f236022j;
                        if (!aVarK3.f15048e && aVarK3.f15047d) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.E(31240, 6, Integer.valueOf(aVarK3.f15045b), Long.valueOf(System.currentTimeMillis() - aVarK3.f15051h), 1, Long.valueOf(aVarK3.f15044a), Integer.valueOf(aVarK3.f15052i), ah0.v.t(j17));
                        }
                    } else if (i16 == 19) {
                        bf2.a aVarK4 = p0Var.k();
                        long j18 = fVar.f236022j;
                        if (!aVarK4.f15048e && aVarK4.f15047d && !aVarK4.f15050g) {
                            aVarK4.f15050g = true;
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.E(31240, 5, Integer.valueOf(aVarK4.f15045b), Long.valueOf(System.currentTimeMillis() - aVarK4.f15051h), 1, Long.valueOf(aVarK4.f15044a), Integer.valueOf(aVarK4.f15052i), ah0.v.t(j18));
                        }
                    }
                }
                g42.f fVar2 = (g42.f) ev5;
                if (fVar2.f236016d == 12) {
                    m2.j(p0Var.f435182c, ah0.v.t(fVar2.f236022j).concat(" auto play"), null);
                    bf2.a aVarK5 = p0Var.k();
                    aVarK5.getClass();
                    n53.w wVar2 = aVarK5.f15055l;
                    if (wVar2 != null) {
                        UR_720C.UR_A58C(((n53.x) wVar2).getCppPointer(), 8, "ViewIdMainFeed");
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        String str = p0Var.f435182c;
        StringBuilder sb6 = new StringBuilder("type=");
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.d1 d1Var = (com.tencent.mm.plugin.finder.megavideo.topstory.flow.d1) ev5;
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.c1 c1Var = d1Var.f113994e;
        sb6.append(c1Var);
        sb6.append(" SeeLaterFeedId=");
        BaseFinderFeed baseFinderFeed = d1Var.f113993d;
        sb6.append(ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(str, sb6.toString(), null);
        if (c1Var == com.tencent.mm.plugin.finder.megavideo.topstory.flow.c1.f113983d) {
            af2.a aVar = baseFinderFeed instanceof af2.a ? (af2.a) baseFinderFeed : null;
            if (aVar != null) {
                cf2.c cVar = (cf2.c) dl2.t.f214868a.o(aVar.getFeedObject(), 11003);
                we2.u0 u0Var = we2.u0.f391426a;
                zd2 object_extend = cVar.getFeedObject().getFeedObject().getObject_extend();
                im2 im2Var = object_extend != null ? (im2) object_extend.getCustom(35) : null;
                if (im2Var == null) {
                    im2Var = new im2();
                }
                if (im2Var.getInteger(1) <= 0) {
                    Number numberValueOf = Integer.valueOf(kc.e());
                    if (!(numberValueOf.intValue() > 0)) {
                        numberValueOf = null;
                    }
                    if (numberValueOf == null) {
                        numberValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                    }
                    im2Var.set(1, Integer.valueOf(numberValueOf.intValue()));
                }
                zd2 object_extend2 = cVar.getFeedObject().getFeedObject().getObject_extend();
                if (object_extend2 != null) {
                    object_extend2.set(35, im2Var);
                }
                com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0 g0VarC = p0Var.j().c();
                g0VarC.getClass();
                if (g0VarC.d().isEmpty()) {
                    g0VarC.d().add(cVar);
                } else {
                    List listD = g0VarC.d();
                    kotlin.jvm.internal.o.f(listD, "<get-seeLaterDetailList>(...)");
                    ah0.v.H(listD, new com.tencent.mm.plugin.finder.megavideo.topstory.flow.b0(cVar));
                    g0VarC.d().add(0, cVar);
                }
                g0VarC.e(3);
                com.tencent.mm.plugin.finder.megavideo.topstory.flow.g0 g0VarC2 = p0Var.j().c();
                b bVar = p0Var.f435184e;
                g0VarC2.b(aVar, bVar != null ? ((f1) bVar).a() : null);
            }
        }
    }
}
