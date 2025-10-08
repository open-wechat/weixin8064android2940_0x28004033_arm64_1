package z95;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes10.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public int f442986d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f442987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletFormView f442988f;

    public v(MMActivity mMActivity, WalletFormView walletFormView) {
        this.f442987e = mMActivity;
        this.f442988f = walletFormView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/formview/FormViewUtil$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMActivity mMActivity = this.f442987e;
        mMActivity.hideVKB();
        if (mMActivity instanceof WalletBaseUI) {
            ((WalletBaseUI) mMActivity).hideTenpayKB();
        }
        com.tencent.mm.ui.widget.picker.o oVar = new com.tencent.mm.ui.widget.picker.o(mMActivity);
        oVar.g(true, true, false);
        oVar.f198901o = new u(this, oVar);
        Calendar calendar = Calendar.getInstance();
        oVar.d(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        oVar.h();
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/formview/FormViewUtil$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
