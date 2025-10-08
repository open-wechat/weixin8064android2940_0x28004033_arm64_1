package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import java.util.ArrayList;
import java.util.Collections;
import nh5.a;

/* loaded from: classes7.dex */
public class k9 extends a9 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NormalUserFooterPreference f435699f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(NormalUserFooterPreference normalUserFooterPreference) {
        super(normalUserFooterPreference);
        this.f435699f = normalUserFooterPreference;
    }

    @Override // yf3.a9
    public void f() {
        NormalUserFooterPreference normalUserFooterPreference = this.f435699f;
        a.g(null, com.tencent.mm.storage.d3.q4(normalUserFooterPreference.K.h1()));
        View view = normalUserFooterPreference.f144964p0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$OfficialHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$OfficialHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = normalUserFooterPreference.f144967r1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$OfficialHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$OfficialHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        normalUserFooterPreference.f144970u1.setVisibility(8);
        normalUserFooterPreference.f144971v1.setVisibility(0);
        normalUserFooterPreference.f144976y1.setVisibility(8);
        normalUserFooterPreference.f144972w1.setVisibility(8);
        normalUserFooterPreference.f144974x1.setVisibility(8);
        normalUserFooterPreference.f144977z1.setVisibility(8);
    }

    @Override // yf3.a9
    public void g() {
    }
}
