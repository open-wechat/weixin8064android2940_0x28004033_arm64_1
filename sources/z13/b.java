package z13;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKBeforeDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;
import pb0.p3;
import qb0.f0;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKBeforeDetailUI f441038d;

    public b(LuckyMoneyHKBeforeDetailUI luckyMoneyHKBeforeDetailUI) {
        this.f441038d = luckyMoneyHKBeforeDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zMa = ((p3) ((f0) n0.c(f0.class))).ma();
        LuckyMoneyHKBeforeDetailUI luckyMoneyHKBeforeDetailUI = this.f441038d;
        Intent intent = zMa ? new Intent(luckyMoneyHKBeforeDetailUI.getContext(), (Class<?>) LuckyMoneyNewDetailUI.class) : new Intent(luckyMoneyHKBeforeDetailUI.getContext(), (Class<?>) LuckyMoneyDetailUI.class);
        intent.putExtras(luckyMoneyHKBeforeDetailUI.getIntent());
        intent.putExtra("key_hk_flag", 1);
        LuckyMoneyHKBeforeDetailUI luckyMoneyHKBeforeDetailUI2 = this.f441038d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyHKBeforeDetailUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKBeforeDetailUI$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyHKBeforeDetailUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyHKBeforeDetailUI2, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKBeforeDetailUI$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        x3.i(new a(this), 500L);
    }
}
