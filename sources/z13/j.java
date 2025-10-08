package z13;

import android.content.DialogInterface;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes10.dex */
public class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKReceiveUI f441049d;

    public j(LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI) {
        this.f441049d = luckyMoneyHKReceiveUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI = this.f441049d;
        r3 r3Var = luckyMoneyHKReceiveUI.f136484v;
        if (r3Var != null && r3Var.isShowing()) {
            luckyMoneyHKReceiveUI.f136484v.dismiss();
        }
        luckyMoneyHKReceiveUI.B.e();
        luckyMoneyHKReceiveUI.finish();
    }
}
