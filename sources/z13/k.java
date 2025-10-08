package z13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import wq4.sv2;

/* loaded from: classes10.dex */
public class k extends z1 {

    /* renamed from: d */
    public final /* synthetic */ xc3.m f441050d;

    /* renamed from: e */
    public final /* synthetic */ sv2 f441051e;

    /* renamed from: f */
    public final /* synthetic */ m f441052f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, xc3.m mVar2, sv2 sv2Var) {
        super(false);
        this.f441052f = mVar;
        this.f441050d = mVar2;
        this.f441051e = sv2Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "open btn click!", null);
        xc3.m mVar = this.f441050d;
        mVar.onClick(view);
        if (mVar.f422354i) {
            yo3.l.INSTANCE.Oa(540999719, mVar.f422352g, true);
        }
        m mVar2 = this.f441052f;
        mVar2.f441054a.f136478p.setClickable(false);
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI = mVar2.f441054a;
        luckyMoneyHKReceiveUI.getClass();
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "do open hb", null);
        new y13.b(luckyMoneyHKReceiveUI.f136487y, luckyMoneyHKReceiveUI.f136486x, luckyMoneyHKReceiveUI.getIntent().getStringExtra("key_username"), 1, luckyMoneyHKReceiveUI.f136488z, this.f441051e.f410220q).j().s(new h(luckyMoneyHKReceiveUI)).m(luckyMoneyHKReceiveUI);
        luckyMoneyHKReceiveUI.f136478p.setVisibility(8);
        z4.G(luckyMoneyHKReceiveUI.f136479q, 0);
    }
}
