package z13;

import android.app.Dialog;
import android.content.DialogInterface;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKBeforeDetailUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKBeforeDetailUI f441039d;

    public c(LuckyMoneyHKBeforeDetailUI luckyMoneyHKBeforeDetailUI) {
        this.f441039d = luckyMoneyHKBeforeDetailUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyHKBeforeDetailUI luckyMoneyHKBeforeDetailUI = this.f441039d;
        Dialog dialog = luckyMoneyHKBeforeDetailUI.f136470h;
        if (dialog != null && dialog.isShowing()) {
            luckyMoneyHKBeforeDetailUI.f136470h.dismiss();
        }
        y13.a aVar = luckyMoneyHKBeforeDetailUI.f136472m;
        if (aVar != null) {
            aVar.e();
        }
        if (luckyMoneyHKBeforeDetailUI.getContentView().getVisibility() == 8 || luckyMoneyHKBeforeDetailUI.getContentView().getVisibility() == 4) {
            m2.j("MicroMsg.LuckyMoneyHKBeforeDetailUI", "user cancel & finish", null);
            luckyMoneyHKBeforeDetailUI.finish();
        }
    }
}
