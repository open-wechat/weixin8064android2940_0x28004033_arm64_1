package zp3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.setting.sl;
import com.tencent.mm.plugin.setting.ui.widget.SwitchAccountGridView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwitchAccountGridView f446779d;

    public q(SwitchAccountGridView switchAccountGridView) {
        this.f446779d = switchAccountGridView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.SwitchAccountGridView", "click addBtn", null);
        SwitchAccountGridView switchAccountGridView = this.f446779d;
        s sVar = switchAccountGridView.f152307p;
        if (sVar != null && !switchAccountGridView.f152299e && !switchAccountGridView.f152298d) {
            ((sl) sVar).a(null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
