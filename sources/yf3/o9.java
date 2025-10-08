package yf3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class o9 extends a9 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NormalUserFooterPreference f435804f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(NormalUserFooterPreference normalUserFooterPreference) {
        super(normalUserFooterPreference);
        this.f435804f = normalUserFooterPreference;
    }

    @Override // yf3.a9
    public void f() {
        NormalUserFooterPreference normalUserFooterPreference = this.f435804f;
        View view = normalUserFooterPreference.f144964p0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$TContactHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$TContactHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        normalUserFooterPreference.f144971v1.setVisibility(0);
        if (normalUserFooterPreference.X() || normalUserFooterPreference.K.h1().equals(nt0.w1.s()) || nt0.b2.B(normalUserFooterPreference.K.h1()) || com.tencent.mm.storage.d3.K3(normalUserFooterPreference.K.h1())) {
            normalUserFooterPreference.f144972w1.setVisibility(8);
        } else {
            normalUserFooterPreference.f144972w1.setVisibility(0);
        }
        normalUserFooterPreference.f144971v1.setText(R.string.f46947bh0);
        normalUserFooterPreference.f144970u1.setVisibility(8);
        View view2 = normalUserFooterPreference.f144967r1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$TContactHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$TContactHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        normalUserFooterPreference.f144977z1.setVisibility(8);
    }

    @Override // yf3.a9
    public void g() {
    }
}
