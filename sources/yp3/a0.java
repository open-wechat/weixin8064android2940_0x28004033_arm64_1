package yp3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f438346d;

    public a0(m mVar) {
        this.f438346d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/utils/SafeSwitchTipDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f438346d;
        mVar.R = true;
        mVar.z();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/utils/SafeSwitchTipDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
