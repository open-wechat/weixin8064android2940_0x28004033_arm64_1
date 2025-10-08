package yf3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.NormalProfileHeaderPreference;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class f1 implements PullDownListView.IPullDownCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435530d;

    public f1(ContactInfoUI contactInfoUI) {
        this.f435530d = contactInfoUI;
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void a(int i16) {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "story_cat onMuteIn", null);
        int i16 = ContactInfoUI.U;
        this.f435530d.getClass();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void e(int i16) {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void g() {
        int i16 = ContactInfoUI.U;
        this.f435530d.getClass();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void h(int i16) {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostClose() {
        View view;
        NormalProfileHeaderPreference normalProfileHeaderPreference;
        s44.i0 i0VarX;
        ContactInfoUI contactInfoUI = this.f435530d;
        AppCompatActivity activity = contactInfoUI.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((j64.e) d05.z.f207384a.a(activity).a(j64.e.class)).D3();
        com.tencent.mm.ui.base.preference.r rVar = contactInfoUI.f144909e;
        if (rVar != null && (normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_profile_header_normal")) != null && (i0VarX = normalProfileHeaderPreference.X()) != null) {
            i0VarX.C(false);
            i0VarX.onPostClose();
        }
        contactInfoUI.showTitleView();
        NormalProfileHeaderPreference normalProfileHeaderPreference2 = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) contactInfoUI.f144909e).h("contact_profile_header_normal");
        View view2 = (normalProfileHeaderPreference2 == null || (view = normalProfileHeaderPreference2.R) == null) ? null : ((z7) view.getTag()).G;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view3 = view2;
            a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "showDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "showDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostOpen(boolean z16) {
        View view;
        ContactInfoUI contactInfoUI = this.f435530d;
        AppCompatActivity activity = contactInfoUI.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((j64.e) d05.z.f207384a.a(activity).a(j64.e.class)).E3();
        int i16 = ContactInfoUI.U;
        s44.i0 i0VarP6 = contactInfoUI.P6();
        if (i0VarP6 != null) {
            i0VarP6.onPostOpen(z16);
        }
        contactInfoUI.hideTitleView();
        NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) contactInfoUI.f144909e).h("contact_profile_header_normal");
        View view2 = (normalProfileHeaderPreference == null || (view = normalProfileHeaderPreference.R) == null) ? null : ((z7) view.getTag()).G;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "hideDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/profile/ui/ContactInfoUI", "hideDivider", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreClose() {
        s44.i0 i0VarX;
        ContactInfoUI contactInfoUI = this.f435530d;
        com.tencent.mm.ui.base.preference.r rVar = contactInfoUI.f144909e;
        if (rVar != null) {
            NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_profile_header_normal");
            if (normalProfileHeaderPreference != null && (i0VarX = normalProfileHeaderPreference.X()) != null) {
                i0VarX.onPreClose();
            }
            AppCompatActivity activity = contactInfoUI.getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((j64.e) d05.z.f207384a.a(activity).a(j64.e.class)).F3();
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreOpen() {
        s44.i0 i0VarX;
        ContactInfoUI contactInfoUI = this.f435530d;
        com.tencent.mm.ui.base.preference.r rVar = contactInfoUI.f144909e;
        if (rVar != null) {
            NormalProfileHeaderPreference normalProfileHeaderPreference = (NormalProfileHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) rVar).h("contact_profile_header_normal");
            if (normalProfileHeaderPreference != null && (i0VarX = normalProfileHeaderPreference.X()) != null) {
                i0VarX.C(true);
                i0VarX.onPreOpen();
            }
            AppCompatActivity activity = contactInfoUI.getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.plugin.textstatus.ui.c2 c2VarI3 = ((j64.e) d05.z.f207384a.a(activity).a(j64.e.class)).I3();
            if (c2VarI3 != null) {
                c2VarI3.onPreOpen();
            }
        }
    }
}
