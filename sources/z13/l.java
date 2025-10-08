package z13;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKBeforeDetailUI;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class l extends z1 {

    /* renamed from: d */
    public final /* synthetic */ m f441053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(false);
        this.f441053d = mVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        Intent intent = new Intent();
        m mVar = this.f441053d;
        intent.setClass(mVar.f441054a.getContext(), LuckyMoneyHKBeforeDetailUI.class);
        intent.putExtra("key_native_url", mVar.f441054a.f136487y);
        intent.putExtra("key_sendid", mVar.f441054a.f136486x);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_username", mVar.f441054a.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_msgid", mVar.f441054a.A);
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI = mVar.f441054a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyHKReceiveUI, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6$2", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyHKReceiveUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyHKReceiveUI, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6$2", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mVar.f441054a.finish();
    }
}
