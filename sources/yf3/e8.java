package yf3;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import rz0.a;

/* loaded from: classes7.dex */
public class e8 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ o8 f435517d;

    public e8(o8 o8Var) {
        this.f435517d = o8Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        String string;
        int itemId = menuItem.getItemId();
        a aVarH = null;
        o8 o8Var = this.f435517d;
        switch (itemId) {
            case 1:
                o8Var.f435803d.f435374e.E1.d("hide_btn");
                a9 a9Var = o8Var.f435803d;
                a9Var.f435374e.E1.c();
                a9Var.getClass();
                com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
                NormalUserFooterPreference normalUserFooterPreference = a9Var.f435374e;
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) h7VarR).n(normalUserFooterPreference.K.h1(), true);
                normalUserFooterPreference.K = d3VarN;
                if (!d3VarN.u2()) {
                    a9Var.a(normalUserFooterPreference.K.h1());
                    break;
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("Contact_Scene", normalUserFooterPreference.M);
                    intent.putExtra("Contact_User", normalUserFooterPreference.K.h1());
                    MMActivity mMActivity = normalUserFooterPreference.C1;
                    intent.putExtra("Contact_RoomNickname", mMActivity.getIntent().getStringExtra("Contact_RoomNickname"));
                    intent.putExtra("contact_phone_number_list", normalUserFooterPreference.K.f248423x1);
                    String strReplace = "";
                    if (!normalUserFooterPreference.K.s2()) {
                        String stringExtra = mMActivity.getIntent().getStringExtra("Contact_Mobile_MD5");
                        String stringExtra2 = mMActivity.getIntent().getStringExtra("Contact_full_Mobile_MD5");
                        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) && com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(normalUserFooterPreference.K.h1())) {
                                aVarH = nz0.k.aa().g(normalUserFooterPreference.K.h1());
                            }
                        } else if ((!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) || !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) && ((aVarH = nz0.k.aa().h(stringExtra)) == null || com.tencent.mm.sdk.platformtools.x8.K0(aVarH.e()))) {
                            aVarH = nz0.k.aa().h(stringExtra2);
                        }
                        if (aVarH != null && !com.tencent.mm.sdk.platformtools.x8.K0(aVarH.e())) {
                            String strF = aVarH.f();
                            if (strF == null) {
                                strF = "";
                            }
                            strReplace = strF.replace(" ", "");
                        }
                    }
                    intent.putExtra("contact_phone_number_by_md5", strReplace);
                    ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.j(intent, normalUserFooterPreference.f186180d);
                    break;
                }
                break;
            case 2:
                boolean zW2 = o8Var.f435803d.f435374e.K.w2();
                a9 a9Var2 = o8Var.f435803d;
                if (zW2) {
                    nt0.b2.u0(a9Var2.f435374e.K);
                    MMActivity mMActivity2 = a9Var2.f435374e.C1;
                    tw4.e1.S(mMActivity2, mMActivity2.getString(R.string.bj5));
                } else {
                    nt0.b2.l0(a9Var2.f435374e.K);
                    MMActivity mMActivity3 = a9Var2.f435374e.C1;
                    tw4.e1.S(mMActivity3, mMActivity3.getString(R.string.bdk));
                }
                a9Var2.f435374e.K = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(a9Var2.f435374e.K.h1(), true);
                break;
            case 3:
                Intent intent2 = new Intent();
                intent2.putExtra("sns_permission_userName", o8Var.f435803d.f435374e.K.h1());
                intent2.putExtra("sns_permission_anim", true);
                intent2.putExtra("sns_permission_block_scene", 1);
                oq4.l.j(o8Var.f435803d.f435374e.C1, "sns", ".ui.SnsPermissionUI", intent2, null);
                break;
            case 4:
                NormalUserFooterPreference normalUserFooterPreference2 = o8Var.f435803d.f435374e;
                String strH1 = normalUserFooterPreference2.K.h1();
                Intent intent3 = new Intent();
                intent3.putExtra("Select_Talker_Name", normalUserFooterPreference2.K.h1());
                intent3.putExtra("Select_block_List", strH1);
                intent3.putExtra("Select_Conv_Type", 3);
                intent3.putExtra("Select_Send_Card", true);
                intent3.putExtra("mutil_select_is_ret", true);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
                MMActivity mMActivity4 = normalUserFooterPreference2.C1;
                intent3.setClass(mMActivity4, SelectConversationUI.class);
                mMActivity4.startActivityForResult(intent3, 1);
                break;
            case 5:
                boolean zR2 = o8Var.f435803d.f435374e.K.r2();
                a9 a9Var3 = o8Var.f435803d;
                if (!zR2) {
                    View viewInflate = View.inflate(a9Var3.f435374e.f186180d, R.layout.bxs, null);
                    viewInflate.setPadding(0, 0, 0, 0);
                    TextView textView = (TextView) viewInflate.findViewById(R.id.jlf);
                    textView.setPadding(0, 0, 0, 0);
                    textView.setText(com.tencent.mm.storage.d3.d4(a9Var3.f435374e.K.h1()) ? R.string.bfe : R.string.bfd);
                    CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.jld);
                    checkBox.setChecked(false);
                    TextView textView2 = (TextView) viewInflate.findViewById(R.id.jle);
                    textView2.setText(R.string.bff);
                    if (a9Var3.f435374e.K.getSource() == 18) {
                        checkBox.setVisibility(0);
                        textView2.setVisibility(0);
                    } else {
                        checkBox.setVisibility(8);
                        textView2.setVisibility(8);
                    }
                    Context context = a9Var3.f435374e.f186180d;
                    tw4.e1.H(context, true, context.getString(R.string.bfc), viewInflate, a9Var3.f435374e.f186180d.getString(R.string.x1), a9Var3.f435374e.f186180d.getString(R.string.sg), new c8(this, checkBox), null);
                    break;
                } else {
                    NormalUserFooterPreference normalUserFooterPreference3 = a9Var3.f435374e;
                    nt0.b2.C0(normalUserFooterPreference3.K);
                    normalUserFooterPreference3.K.r3();
                    if (normalUserFooterPreference3.W) {
                        normalUserFooterPreference3.f144977z1.setVisibility(8);
                        a9Var3.f();
                        break;
                    }
                }
                break;
            case 6:
                View viewInflate2 = View.inflate(o8Var.f435803d.f435374e.f186180d, R.layout.bxs, null);
                viewInflate2.setPadding(0, 0, 0, 0);
                TextView textView3 = (TextView) viewInflate2.findViewById(R.id.jlf);
                textView3.setPadding(0, 0, 0, 0);
                a9 a9Var4 = o8Var.f435803d;
                if (nt0.b2.K(a9Var4.f435374e.K.h1())) {
                    NormalUserFooterPreference normalUserFooterPreference4 = a9Var4.f435374e;
                    string = normalUserFooterPreference4.f186180d.getString(R.string.bo4, normalUserFooterPreference4.K.l2());
                } else {
                    NormalUserFooterPreference normalUserFooterPreference5 = a9Var4.f435374e;
                    string = normalUserFooterPreference5.f186180d.getString(R.string.bo1, normalUserFooterPreference5.K.l2());
                }
                textView3.setText(string);
                CheckBox checkBox2 = (CheckBox) viewInflate2.findViewById(R.id.jld);
                checkBox2.setChecked(false);
                TextView textView4 = (TextView) viewInflate2.findViewById(R.id.jle);
                textView4.setText(R.string.bff);
                if (a9Var4.f435374e.K.getSource() == 18) {
                    checkBox2.setVisibility(0);
                    textView4.setVisibility(0);
                } else {
                    checkBox2.setVisibility(8);
                    textView4.setVisibility(8);
                }
                Context context2 = a9Var4.f435374e.f186180d;
                tw4.e1.I(context2, true, context2.getString(R.string.bd5), viewInflate2, a9Var4.f435374e.f186180d.getString(R.string.t0), a9Var4.f435374e.f186180d.getString(R.string.sg), new d8(this, checkBox2), null, R.color.ch);
                break;
            case 7:
                a9 a9Var5 = o8Var.f435803d;
                NormalUserFooterPreference normalUserFooterPreference6 = a9Var5.f435374e;
                normalUserFooterPreference6.K.getClass();
                qi1.c.j(normalUserFooterPreference6.C1, normalUserFooterPreference6.K.h1());
                com.tencent.mm.sdk.platformtools.x3.i(new p8(a9Var5), 1000L);
                break;
            case 9:
                a9.b(o8Var.f435803d);
                break;
        }
    }
}
