package yf3;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class c1 implements n55.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f435440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435441b;

    public c1(ContactInfoUI contactInfoUI, int i16) {
        this.f435441b = contactInfoUI;
        this.f435440a = i16;
    }

    @Override // n55.n
    public void a(float f16) {
        ContactInfoUI contactInfoUI = this.f435441b;
        contactInfoUI.R.setTranslationY(f16);
        int i16 = this.f435440a;
        float f17 = f16 / i16;
        if (f16 < 0.0f) {
            f17 = 0.0f;
        }
        if (f16 > i16) {
            f17 = 1.0f;
        }
        AppCompatActivity activity = contactInfoUI.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((j64.e) d05.z.f207384a.a(activity).a(j64.e.class)).M3(f17, f16, i16);
        if (contactInfoUI.f144911g == null) {
            contactInfoUI.f144911g = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) contactInfoUI.f144909e).h("contact_profile_header_normal");
        }
        NormalProfileHeaderPreference normalProfileHeaderPreference = contactInfoUI.f144911g;
        if (normalProfileHeaderPreference != null) {
            View view = normalProfileHeaderPreference.R;
            LinearLayout linearLayout = view != null ? ((z7) view.getTag()).f436137u : null;
            if (linearLayout != null) {
                float f18 = 1.0f * (1.0f - f17);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(f18));
                Collections.reverse(arrayList);
                a.d(linearLayout, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactInfoUI$15", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                linearLayout.setAlpha(((Float) arrayList.get(0)).floatValue());
                a.f(linearLayout, "com/tencent/mm/plugin/profile/ui/ContactInfoUI$15", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                View view2 = contactInfoUI.f144911g.R;
                View view3 = view2 != null ? ((z7) view2.getTag()).f436139w : null;
                if (view3 != null) {
                    if (f18 <= 0.0f) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/ContactInfoUI$15", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        a.f(view3, "com/tencent/mm/plugin/profile/ui/ContactInfoUI$15", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/ContactInfoUI$15", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        a.f(view3, "com/tencent/mm/plugin/profile/ui/ContactInfoUI$15", "onTranslationYChange", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
            s44.i0 i0VarX = contactInfoUI.f144911g.X();
            if (i0VarX != null) {
                i0VarX.i(f17, f16, i16);
            }
        }
    }
}
