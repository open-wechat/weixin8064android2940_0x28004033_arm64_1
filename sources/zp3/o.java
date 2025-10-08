package zp3;

import android.view.View;
import com.tencent.mm.plugin.setting.ui.setting.sl;
import com.tencent.mm.plugin.setting.ui.widget.SwitchAccountGridView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f446775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SwitchAccountGridView f446776e;

    public o(SwitchAccountGridView switchAccountGridView, String str) {
        this.f446776e = switchAccountGridView;
        this.f446775d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        s sVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SwitchAccountGridView switchAccountGridView = this.f446776e;
        Boolean boolValueOf = Boolean.valueOf(switchAccountGridView.f152298d);
        Boolean boolValueOf2 = Boolean.valueOf(switchAccountGridView.f152299e);
        Boolean boolValueOf3 = Boolean.valueOf(switchAccountGridView.f152300f);
        String str = this.f446775d;
        m2.j("MicroMsg.SwitchAccountGridView", "click %s, deleteState %s, logoutState %s, loginState %s", str, boolValueOf, boolValueOf2, boolValueOf3);
        if (!switchAccountGridView.f152298d && !switchAccountGridView.f152299e && !switchAccountGridView.f152300f && (sVar = switchAccountGridView.f152307p) != null) {
            ((sl) sVar).a(str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
