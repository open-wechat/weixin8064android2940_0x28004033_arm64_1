package zk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.wallet_core.model.y0;

/* loaded from: classes8.dex */
public abstract class a extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public o f445904r;

    /* renamed from: s, reason: collision with root package name */
    public u0 f445905s;

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f445905s = u0Var;
        return dispatch(sVar, this.f445904r, this);
    }
}
