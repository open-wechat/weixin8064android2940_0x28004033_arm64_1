package zz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;

/* loaded from: classes5.dex */
public final class d extends n1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f448338d;

    /* renamed from: e, reason: collision with root package name */
    public final l0 f448339e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f448340f;

    public d(com.tencent.mm.modelbase.o rr5, l0 back) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(back, "back");
        this.f448338d = rr5;
        this.f448339e = back;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f448340f = u0Var;
        return dispatch(sVar, this.f448338d, new c(this));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 400;
    }
}
