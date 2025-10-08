package z95;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import nt0.w1;

/* loaded from: classes10.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletFormView f442967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f442968e;

    public d(WalletFormView walletFormView, MMActivity mMActivity) {
        this.f442967d = walletFormView;
        this.f442968e = mMActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletFormView walletFormView = this.f442967d;
        walletFormView.getContext();
        int i16 = w1.J() ? R.layout.d7v : R.layout.d68;
        walletFormView.getContext();
        y.b(this.f442968e, i16, w1.J() ? R.string.khy : R.string.khv);
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
