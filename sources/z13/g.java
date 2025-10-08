package z13;

import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.wallet_core.model.p;
import wq4.pv2;

/* loaded from: classes10.dex */
public class g implements p {

    /* renamed from: a */
    public final /* synthetic */ pv2 f441044a;

    /* renamed from: b */
    public final /* synthetic */ h f441045b;

    public g(h hVar, pv2 pv2Var) {
        this.f441045b = hVar;
        this.f441044a = pv2Var;
    }

    @Override // com.tencent.mm.wallet_core.model.p
    public void a() {
        LuckyMoneyHKReceiveUI.M6(this.f441045b.f441046a, this.f441044a);
    }
}
