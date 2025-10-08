package z13;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKBeforeDetailUI;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;
import java.util.Collections;
import wq4.pv2;

/* loaded from: classes10.dex */
public class i extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pv2 f441047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKReceiveUI f441048e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI, pv2 pv2Var) {
        super(false);
        this.f441048e = luckyMoneyHKReceiveUI;
        this.f441047d = pv2Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Intent intent = new Intent();
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI = this.f441048e;
        intent.setClass(luckyMoneyHKReceiveUI.getContext(), LuckyMoneyHKBeforeDetailUI.class);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_native_url", luckyMoneyHKReceiveUI.f136487y);
        intent.putExtra("key_sendid", luckyMoneyHKReceiveUI.f136486x);
        intent.putExtra("key_username", luckyMoneyHKReceiveUI.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_msgid", luckyMoneyHKReceiveUI.A);
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = new LuckyMoneyEmojiSwitch();
        pv2 pv2Var = this.f441047d;
        luckyMoneyEmojiSwitch.f136491f = pv2Var.f407667J;
        luckyMoneyEmojiSwitch.f136492g = pv2Var.K;
        intent.putExtra("key_emoji_switch", luckyMoneyEmojiSwitch);
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI2 = this.f441048e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyHKReceiveUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$4", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyHKReceiveUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyHKReceiveUI2, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$4", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyHKReceiveUI.finish();
    }
}
