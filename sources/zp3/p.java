package zp3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.model.SwitchAccountModel;
import com.tencent.mm.plugin.setting.ui.setting.SettingsSwitchAccountUI;
import com.tencent.mm.plugin.setting.ui.setting.ol;
import com.tencent.mm.plugin.setting.ui.setting.pl;
import com.tencent.mm.plugin.setting.ui.widget.SwitchAccountGridView;
import java.util.ArrayList;
import java.util.HashMap;
import tw4.e1;

/* loaded from: classes9.dex */
public class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f446777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SwitchAccountGridView f446778e;

    public p(SwitchAccountGridView switchAccountGridView, String str) {
        this.f446778e = switchAccountGridView;
        this.f446777d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f446778e.f152308q;
        if (tVar != null) {
            pl plVar = (pl) tVar;
            SettingsSwitchAccountUI settingsSwitchAccountUI = plVar.f151914a;
            HashMap map = (HashMap) settingsSwitchAccountUI.f151287t;
            String str = this.f446777d;
            String string = settingsSwitchAccountUI.getString(R.string.f48868iz0, ((SwitchAccountModel) map.get(str)).f150680e);
            SettingsSwitchAccountUI settingsSwitchAccountUI2 = plVar.f151914a;
            e1.z(settingsSwitchAccountUI, string, settingsSwitchAccountUI2.getString(R.string.f46545yv), settingsSwitchAccountUI2.getString(R.string.f46580zu), settingsSwitchAccountUI2.getString(R.string.f46474wx), new ol(plVar, str), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/widget/SwitchAccountGridView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
