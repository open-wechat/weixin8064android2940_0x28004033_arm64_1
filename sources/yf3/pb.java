package yf3;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.pluginsdk.ui.ProfileEditPhoneNumberView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.FlowLayout;

/* loaded from: classes.dex */
public final class pb implements com.tencent.mm.pluginsdk.ui.n2 {

    /* renamed from: a */
    public final /* synthetic */ qb f435829a;

    public pb(qb qbVar) {
        this.f435829a = qbVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void a(View view) {
        AppCompatActivity activity = this.f435829a.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.hideVKB();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void b() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void c() {
        qb qbVar = this.f435829a;
        ProfileEditPhoneNumberView profileEditPhoneNumberView = qbVar.f435866d;
        if (profileEditPhoneNumberView == null) {
            kotlin.jvm.internal.o.o("editPhoneNumberView");
            throw null;
        }
        if (profileEditPhoneNumberView.f()) {
            qbVar.getClass();
            TextView textView = qbVar.f435868f;
            if (textView == null) {
                kotlin.jvm.internal.o.o("maxPhoneTv");
                throw null;
            }
            textView.setVisibility(8);
            FlowLayout flowLayout = qbVar.f435867e;
            if (flowLayout != null) {
                flowLayout.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("recommendPhoneFlowLayout");
                throw null;
            }
        }
        qbVar.getClass();
        TextView textView2 = qbVar.f435868f;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("maxPhoneTv");
            throw null;
        }
        textView2.setVisibility(0);
        FlowLayout flowLayout2 = qbVar.f435867e;
        if (flowLayout2 != null) {
            flowLayout2.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("recommendPhoneFlowLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.n2
    public void onChange() {
    }
}
