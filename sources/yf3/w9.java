package yf3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class w9 extends s9 {

    /* renamed from: h */
    public final /* synthetic */ NormalUserFooterPreference f436051h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(NormalUserFooterPreference normalUserFooterPreference) {
        super(normalUserFooterPreference);
        this.f436051h = normalUserFooterPreference;
    }

    @Override // yf3.s9, yf3.j9, yf3.a9
    public void f() {
        super.f();
        NormalUserFooterPreference normalUserFooterPreference = this.f436051h;
        View view = normalUserFooterPreference.f144964p0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        normalUserFooterPreference.f144970u1.setVisibility(8);
        normalUserFooterPreference.f144971v1.setVisibility(8);
        normalUserFooterPreference.f144976y1.setVisibility(8);
        normalUserFooterPreference.f144972w1.setVisibility(8);
        normalUserFooterPreference.f144974x1.setVisibility(8);
        View view2 = normalUserFooterPreference.f144967r1;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        normalUserFooterPreference.f144977z1.setVisibility(8);
        normalUserFooterPreference.f144966q1.setVisibility(0);
        View view3 = normalUserFooterPreference.f144965p1;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(view3, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (normalUserFooterPreference.K.r2()) {
            normalUserFooterPreference.f144963l1.setText(normalUserFooterPreference.C1.getString(R.string.bfh));
            normalUserFooterPreference.f144977z1.setVisibility(0);
        } else {
            normalUserFooterPreference.f144963l1.setText(normalUserFooterPreference.C1.getString(R.string.bfc));
        }
        normalUserFooterPreference.f144973x0.setOnClickListener(new t9(this));
        normalUserFooterPreference.f144963l1.setOnClickListener(new v9(this));
    }

    @Override // yf3.a9
    public void g() {
        com.tencent.mm.storage.d3 d3Var = this.f436051h.K;
        if (d3Var == null || !d3Var.u2()) {
            k(false, true);
        } else {
            j();
        }
    }

    @Override // yf3.s9, yf3.j9, yf3.a9
    public void i() {
        super.i();
    }

    @Override // yf3.s9, yf3.a9, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
    }
}
