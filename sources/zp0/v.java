package zp0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class v implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f446636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f446637e;

    public v(g gVar, v0 v0Var) {
        this.f446636d = gVar;
        this.f446637e = v0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJTime mJTime = (MJTime) obj;
        g gVar = this.f446636d;
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.p f65123e = gVar.getF65123e();
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.p pVar = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.p.f65164h;
        v0 v0Var = this.f446637e;
        if (f65123e == pVar) {
            int iOrdinal = gVar.getCurrentPage().ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    kotlin.jvm.internal.o.d(mJTime);
                    v0.f4(v0Var, mJTime);
                }
            } else if (!v0Var.G3().d4()) {
                v0.h4(v0Var);
            }
        }
        if (v0Var.G3().d4()) {
            kotlin.jvm.internal.o.d(mJTime);
            l1.e(v0Var, mJTime);
        }
    }
}
