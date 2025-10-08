package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class m9 extends a9 {

    /* renamed from: f */
    public final /* synthetic */ NormalUserFooterPreference f435751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(NormalUserFooterPreference normalUserFooterPreference) {
        super(normalUserFooterPreference);
        this.f435751f = normalUserFooterPreference;
    }

    @Override // yf3.a9
    public void f() {
        NormalUserFooterPreference normalUserFooterPreference = this.f435751f;
        View view = normalUserFooterPreference.f144964p0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$QrcodeHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$QrcodeHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = normalUserFooterPreference.f144967r1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$QrcodeHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$QrcodeHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        normalUserFooterPreference.f144970u1.setVisibility(8);
        normalUserFooterPreference.f144971v1.setVisibility(8);
        normalUserFooterPreference.f144976y1.setVisibility(8);
        normalUserFooterPreference.f144972w1.setVisibility(8);
        normalUserFooterPreference.f144974x1.setVisibility(8);
        normalUserFooterPreference.f144977z1.setVisibility(8);
        normalUserFooterPreference.f144969t1.setOnClickListener(new l9(this));
    }

    @Override // yf3.a9
    public void g() {
        com.tencent.mm.storage.d3 d3Var = this.f435751f.K;
        if (d3Var == null || !d3Var.u2()) {
            k(false, true);
        } else {
            j();
        }
    }
}
