package yf3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.BizInfoHeaderPreference;
import com.tencent.mm.pluginsdk.ui.ProfileHdHeadImg;
import com.tencent.mm.ui.MMActivity;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizInfoHeaderPreference f435884d;

    public r0(BizInfoHeaderPreference bizInfoHeaderPreference) {
        this.f435884d = bizInfoHeaderPreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/BizInfoHeaderPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizInfoHeaderPreference bizInfoHeaderPreference = this.f435884d;
        String strH1 = bizInfoHeaderPreference.Q.h1();
        Intent intent = new Intent(bizInfoHeaderPreference.U, (Class<?>) ProfileHdHeadImg.class);
        intent.putExtra(gl.d4.COL_USERNAME, strH1);
        intent.putExtra("brand_icon_url", bizInfoHeaderPreference.R);
        MMActivity mMActivity = bizInfoHeaderPreference.U;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        a.d(mMActivity, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/BizInfoHeaderPreference$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMActivity.startActivity((Intent) arrayList2.get(0));
        a.f(mMActivity, "com/tencent/mm/plugin/profile/ui/BizInfoHeaderPreference$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        a.h(this, "com/tencent/mm/plugin/profile/ui/BizInfoHeaderPreference$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
