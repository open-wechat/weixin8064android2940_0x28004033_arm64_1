package yp3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f438362d;

    public f0(m mVar) {
        this.f438362d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/utils/SafeSwitchTipDialog$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f438362d.z();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/utils/SafeSwitchTipDialog$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
