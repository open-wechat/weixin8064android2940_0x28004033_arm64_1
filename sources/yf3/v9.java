package yf3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f436023d;

    public v9(w9 w9Var) {
        this.f436023d = w9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w9 w9Var = this.f436023d;
        if (w9Var.f436051h.K.r2()) {
            nt0.b2.C0(w9Var.f436051h.K);
            w9Var.f436051h.K.r3();
            w9Var.f();
        } else {
            NormalUserFooterPreference normalUserFooterPreference = w9Var.f436051h;
            Context context = normalUserFooterPreference.f186180d;
            tw4.e1.t(context, context.getString(com.tencent.mm.storage.d3.d4(normalUserFooterPreference.K.h1()) ? R.string.bfe : R.string.bfd), w9Var.f436051h.f186180d.getString(R.string.bfc), new u9(this), null);
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
