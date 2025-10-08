package yf3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.MMActivity;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f435967d;

    public t9(w9 w9Var) {
        this.f435967d = w9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zX = nt0.b2.X();
        w9 w9Var = this.f435967d;
        if (zX && ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && (i16 = w9Var.f436051h.M) != 14 && i16 != 30) {
            l44.a0 a0Var = (l44.a0) bv4.n0.c(l44.a0.class);
            MMActivity mMActivity = w9Var.f436051h.C1;
            a0Var.n9(mMActivity, mMActivity.getString(R.string.jtx));
            a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        w9Var.f436051h.C1.getIntent().removeExtra("Accept_NewFriend_FromOutside");
        Intent intent = new Intent(w9Var.f436051h.C1, (Class<?>) ((com.tencent.mm.storage.d3.d4(w9Var.f436051h.K.h1()) || nt0.b2.i() < ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? SayHiWithSnsPermissionUI.class : SayHiWithSnsPermissionUI3.class));
        intent.putExtra("Contact_User", w9Var.f436051h.K.h1());
        intent.putExtra("room_name", w9Var.f436051h.C1.getIntent().getStringExtra("room_name"));
        intent.putExtra("Contact_Nick", w9Var.f436051h.K.S0());
        intent.putExtra("Contact_RemarkName", w9Var.f436051h.K.F0());
        NormalUserFooterPreference normalUserFooterPreference = w9Var.f436051h;
        int i17 = normalUserFooterPreference.M;
        if (i17 == 14 || i17 == 8) {
            intent.putExtra("Contact_RoomNickname", normalUserFooterPreference.C1.getIntent().getStringExtra("Contact_RoomNickname"));
        }
        intent.putExtra("Contact_Scene", w9Var.f436051h.M);
        intent.putExtra("Verify_ticket", w9Var.f436051h.T);
        intent.putExtra("sayhi_with_sns_perm_send_verify", false);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", true);
        w9Var.f436051h.C1.startActivityForResult(intent, 0);
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyCardHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
