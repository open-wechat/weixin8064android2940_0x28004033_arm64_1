package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class d9 extends j9 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NormalUserFooterPreference f435488g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(NormalUserFooterPreference normalUserFooterPreference) {
        super(normalUserFooterPreference);
        this.f435488g = normalUserFooterPreference;
    }

    @Override // yf3.j9, yf3.a9
    public void f() {
        NormalUserFooterPreference normalUserFooterPreference = this.f435488g;
        View view = normalUserFooterPreference.f144964p0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!normalUserFooterPreference.K.u2() || (normalUserFooterPreference.K.u2() && com.tencent.mm.storage.d3.E3(normalUserFooterPreference.K.h1()))) {
            View view2 = normalUserFooterPreference.f144967r1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            normalUserFooterPreference.f144971v1.setVisibility(8);
            normalUserFooterPreference.f144976y1.setVisibility(8);
            normalUserFooterPreference.f144972w1.setVisibility(8);
        } else {
            View view3 = normalUserFooterPreference.f144967r1;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            normalUserFooterPreference.f144971v1.setVisibility(0);
            if (normalUserFooterPreference.X() || normalUserFooterPreference.K.h1().equals(nt0.w1.s())) {
                normalUserFooterPreference.f144972w1.setVisibility(8);
            } else {
                normalUserFooterPreference.f144972w1.setVisibility(0);
            }
        }
        normalUserFooterPreference.f144970u1.setVisibility(8);
        normalUserFooterPreference.f144974x1.setVisibility(8);
        normalUserFooterPreference.f144977z1.setVisibility(8);
        if (normalUserFooterPreference.X) {
            View view4 = normalUserFooterPreference.f144967r1;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler", "doInitJob", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            normalUserFooterPreference.f144970u1.setVisibility(0);
            normalUserFooterPreference.f144970u1.setOnClickListener(new b9(this));
        }
        normalUserFooterPreference.f144969t1.setOnClickListener(new c9(this));
    }

    @Override // yf3.a9
    public void g() {
        NormalUserFooterPreference normalUserFooterPreference = this.f435488g;
        com.tencent.mm.storage.d3 d3Var = normalUserFooterPreference.K;
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NormalUserFooterPreference", "contact is null in NearByFriendHandler", null);
            return;
        }
        if (d3Var.u2() && (!normalUserFooterPreference.K.u2() || !com.tencent.mm.storage.d3.E3(normalUserFooterPreference.K.h1()))) {
            j();
        } else {
            if (com.tencent.mm.storage.d3.E3(normalUserFooterPreference.K.h1())) {
                return;
            }
            k(false, true);
        }
    }
}
