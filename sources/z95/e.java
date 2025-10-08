package z95;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import nt0.w1;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletFormView f442972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f442973e;

    public e(WalletFormView walletFormView, MMActivity mMActivity) {
        this.f442972d = walletFormView;
        this.f442973e = mMActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f442972d.getContext();
        y.b(this.f442973e, w1.J() ? R.layout.a3i : R.layout.a3h, R.string.f46995bn0);
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
