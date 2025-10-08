package yf3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.ui.widget.listview.PullDownListView;

/* loaded from: classes7.dex */
public class b1 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435390d;

    public b1(ContactInfoUI contactInfoUI) {
        this.f435390d = contactInfoUI;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        PullDownListView pullDownListView;
        PullDownListView pullDownListView2;
        int i36 = ContactInfoUI.U;
        ContactInfoUI contactInfoUI = this.f435390d;
        contactInfoUI.M6(i19 - i17);
        int iB = s44.e.b(contactInfoUI.getContext(), view);
        AppCompatActivity activity = contactInfoUI.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        boolean zL3 = ((j64.e) zVar.a(activity).a(j64.e.class)).L3();
        if (contactInfoUI.F != iB && zL3 && contactInfoUI.R != null && (pullDownListView2 = contactInfoUI.f144921t) != null) {
            contactInfoUI.F = iB;
            int i37 = s44.e.a(contactInfoUI)[1];
            pullDownListView2.f198742f = true;
            pullDownListView2.A = iB;
            pullDownListView2.f198743g = false;
            pullDownListView2.B = i37;
            contactInfoUI.f144921t.setTranslationListener(new c1(contactInfoUI, iB));
            AppCompatActivity activity2 = contactInfoUI.getContext();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((j64.e) zVar.a(activity2).a(j64.e.class)).K3(contactInfoUI.F);
        }
        s44.i0 i0VarP6 = contactInfoUI.P6();
        if (i0VarP6 == null || (pullDownListView = contactInfoUI.f144921t) == null || pullDownListView.f198739J) {
            return;
        }
        i0VarP6.C(true);
    }
}
