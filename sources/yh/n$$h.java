package yh;

import dh.t0;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import nh.w0;
import yg.c1;

/* loaded from: classes11.dex */
public final /* synthetic */ class n$$h implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f436766a;

    public /* synthetic */ n$$h(c1 c1Var) {
        this.f436766a = c1Var;
    }

    @Override // dh.t0
    public final void accept(Object obj) {
        xg.b bVar = (xg.b) obj;
        final c1 c1Var = this.f436766a;
        if ((c1Var instanceof w0) && ((w0) c1Var).P() && bVar.f423250n >= Math.max(nh.d.f311221n, 10000L)) {
            final String str = c1Var.f436327s;
            List list = p.f436776a;
            if ((str.equals("module") || str.equals("biz")) && ((w0) c1Var).O()) {
                c1Var.q(new t0() { // from class: yh.p$$k
                    @Override // dh.t0
                    public final void accept(Object obj2) {
                        final xg.b bVar2 = (xg.b) obj2;
                        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        final c1 c1Var2 = c1Var;
                        w0 w0Var = (w0) c1Var2;
                        if ("ExplicitBgPoll".equals(w0Var.z())) {
                            atomicBoolean.set(true);
                        }
                        if (!"ExcessiveCpu".equals(w0Var.z()) || (bVar2.e() > 15 && c1Var2.s() > 2)) {
                            if (!atomicBoolean.get()) {
                                if (!(nl.o.a() || nl.o.e() || nl.m.f312592f.h())) {
                                    return;
                                }
                            }
                            final String str2 = str;
                            c1Var2.u(bh.g.class, new t0() { // from class: yh.p$$l
                                /* JADX WARN: Removed duplicated region for block: B:105:0x0426  */
                                /* JADX WARN: Removed duplicated region for block: B:108:0x0443  */
                                /* JADX WARN: Removed duplicated region for block: B:111:0x0462  */
                                /* JADX WARN: Removed duplicated region for block: B:112:0x0465  */
                                /* JADX WARN: Removed duplicated region for block: B:65:0x02a8  */
                                /* JADX WARN: Removed duplicated region for block: B:68:0x02bb  */
                                @Override // dh.t0
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                                */
                                public final void accept(java.lang.Object r38) {
                                    /*
                                        Method dump skipped, instructions count: 1209
                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: yh.p$$l.accept(java.lang.Object):void");
                                }
                            });
                        }
                    }
                });
            }
        }
    }
}
