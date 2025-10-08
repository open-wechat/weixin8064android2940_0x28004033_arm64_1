package z95;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes10.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f442976d;

    public k(MMActivity mMActivity) {
        this.f442976d = mMActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMActivity mMActivity = this.f442976d;
        String string = mMActivity.getString(R.string.kir);
        MMActivity mMActivity2 = this.f442976d;
        e1.z(mMActivity, string, mMActivity2.getString(R.string.kio), mMActivity2.getString(R.string.kiq), mMActivity2.getString(R.string.kis), new i(this), new j(this));
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
