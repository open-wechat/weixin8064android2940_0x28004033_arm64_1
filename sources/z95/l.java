package z95;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f442977d;

    public l(MMActivity mMActivity) {
        this.f442977d = mMActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y.b(this.f442977d, R.layout.d77, R.string.kio);
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/formview/CommonHintViewConfig$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
