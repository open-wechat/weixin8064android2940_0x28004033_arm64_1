package zt0;

import com.tencent.mm.modelbase.o;
import de5.h;
import rg0.j1;
import zk5.k0;

/* loaded from: classes4.dex */
public final class b implements h {

    /* renamed from: d */
    public final /* synthetic */ o f447374d;

    /* renamed from: e */
    public final /* synthetic */ k0 f447375e;

    public b(o oVar, k0 k0Var) {
        this.f447374d = oVar;
        this.f447375e = k0Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "FlowNetScene:" + this.f447374d.f66623d;
    }

    @Override // java.lang.Runnable
    public void run() {
        new e(this.f447374d, this.f447375e).doScene(j1.d().f66669d, null);
    }
}
