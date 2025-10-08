package yf3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.BizBindWxaInfoPreference;
import com.tencent.mm.plugin.profile.ui.BizBindWxaInfoUI;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizBindWxaInfoPreference f436085d;

    public y(BizBindWxaInfoPreference bizBindWxaInfoPreference) {
        this.f436085d = bizBindWxaInfoPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.appbrand.service.e5 e5Var = (com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class);
        BizBindWxaInfoPreference bizBindWxaInfoPreference = this.f436085d;
        Context context = bizBindWxaInfoPreference.f186180d;
        vj.o oVar = bizBindWxaInfoPreference.N;
        String str = oVar.field_username;
        String str2 = oVar.field_appId;
        List list = bizBindWxaInfoPreference.M;
        ((com.tencent.mm.plugin.appbrand.app.n2) e5Var).getClass();
        Intent intent = new Intent(context, (Class<?>) BizBindWxaInfoUI.class);
        intent.putParcelableArrayListExtra("extra_wxa_entry_info_list", new ArrayList<>(list));
        intent.putExtra("extra_username", str);
        intent.putExtra("extra_appid", str2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/app/ExportUILauncher", "openBizWxaEntryInfoUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        a.f(context, "com/tencent/mm/plugin/appbrand/app/ExportUILauncher", "openBizWxaEntryInfoUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        a.h(this, "com/tencent/mm/plugin/profile/ui/BizBindWxaInfoPreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
