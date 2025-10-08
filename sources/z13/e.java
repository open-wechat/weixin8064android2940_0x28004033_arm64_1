package z13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.wallet_core.ui.z1;

/* loaded from: classes10.dex */
public class e extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKReceiveUI f441042d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI) {
        super(false);
        this.f441042d = luckyMoneyHKReceiveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        this.f441042d.finish();
    }
}
