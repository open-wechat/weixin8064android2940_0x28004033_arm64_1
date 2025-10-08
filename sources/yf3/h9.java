package yf3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI;
import com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI3;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public class h9 implements gr.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f435619a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f435620b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j9 f435621c;

    public h9(j9 j9Var, String str, String str2) {
        this.f435621c = j9Var;
        this.f435619a = str;
        this.f435620b = str2;
    }

    @Override // gr.f
    public boolean a(String str, String str2, String str3, int i16, String str4) throws ClassNotFoundException {
        int i17;
        boolean zX = nt0.b2.X();
        j9 j9Var = this.f435621c;
        if (zX && ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && (i17 = j9Var.f435664f.M) != 14 && i17 != 30) {
            l44.a0 a0Var = (l44.a0) bv4.n0.c(l44.a0.class);
            MMActivity mMActivity = j9Var.f435664f.C1;
            a0Var.n9(mMActivity, mMActivity.getString(R.string.jtx));
            return true;
        }
        String stringExtra = j9Var.f435664f.C1.getIntent().getStringExtra("room_name");
        Intent intent = new Intent(j9Var.f435664f.C1, (Class<?>) ((com.tencent.mm.storage.d3.d4(j9Var.f435664f.K.h1()) || nt0.b2.i() < ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_add_friends_without_choose_permission_threshold, 5000)) ? SayHiWithSnsPermissionUI.class : SayHiWithSnsPermissionUI3.class));
        intent.putExtra("Contact_User", j9Var.f435664f.K.h1());
        intent.putExtra("Contact_Nick", j9Var.f435664f.K.S0());
        intent.putExtra("Contact_RemarkName", j9Var.f435664f.K.F0());
        NormalUserFooterPreference normalUserFooterPreference = j9Var.f435664f;
        int i18 = normalUserFooterPreference.M;
        if (i18 == 14 || i18 == 8) {
            intent.putExtra("Contact_RoomNickname", normalUserFooterPreference.C1.getIntent().getStringExtra("Contact_RoomNickname"));
        }
        intent.putExtra("Contact_Scene", j9Var.f435664f.M);
        intent.putExtra("room_name", stringExtra);
        intent.putExtra("source_from_user_name", this.f435619a);
        intent.putExtra("source_from_nick_name", this.f435620b);
        intent.putExtra("sayhi_with_sns_perm_send_verify", true);
        intent.putExtra("sayhi_with_sns_perm_add_remark", true);
        intent.putExtra("sayhi_with_sns_perm_set_label", false);
        intent.putExtra("AntispamTicket", str3);
        intent.putExtra("sayhi_verify_add_errcode", i16);
        j9Var.f435664f.C1.startActivityForResult(intent, 0);
        return true;
    }
}
