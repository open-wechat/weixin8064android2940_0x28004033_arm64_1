package z13;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.hk.ui.LuckyMoneyHKReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import nt0.w1;
import pb0.a3;
import rf4.k1;
import tw4.e1;
import wq4.sv2;

/* loaded from: classes10.dex */
public class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHKReceiveUI f441054a;

    public m(LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI) {
        this.f441054a = luckyMoneyHKReceiveUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean z16;
        int i16;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI = this.f441054a;
        luckyMoneyHKReceiveUI.f136484v.dismiss();
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "do receive hb, errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            sv2 sv2Var = (sv2) fVar.f66523d;
            m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "do receive hb, retcode: %s, %s", Integer.valueOf(sv2Var.f410210d), sv2Var.f410211e);
            if (sv2Var.f410210d == 0) {
                m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "jump to h5: %s", Boolean.valueOf(sv2Var.f410221r));
                if (sv2Var.f410221r) {
                    r1.Y(luckyMoneyHKReceiveUI.getContext(), luckyMoneyHKReceiveUI.getIntent().getStringExtra("key_hk_url"), true);
                } else {
                    k1 k1Var = new k1();
                    k1Var.field_mNativeUrl = luckyMoneyHKReceiveUI.f136487y;
                    k1Var.field_hbType = sv2Var.f410218o;
                    k1Var.field_hbStatus = sv2Var.f410216m;
                    k1Var.field_receiveStatus = sv2Var.f410215i;
                    ((a3) n0.c(a3.class)).Ba().replace(k1Var);
                    if (sv2Var.f410215i == 2) {
                        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "do query detail", null);
                        new y13.a(luckyMoneyHKReceiveUI.f136487y, luckyMoneyHKReceiveUI.f136486x, 11, 0, 1, luckyMoneyHKReceiveUI.getIntent().getIntExtra("key_hk_scene", 0)).j().s(new f(luckyMoneyHKReceiveUI)).m(luckyMoneyHKReceiveUI);
                    } else {
                        z4.b(luckyMoneyHKReceiveUI.f136474i, "", sv2Var.f410219p);
                        z4.E(luckyMoneyHKReceiveUI.getContext(), luckyMoneyHKReceiveUI.f136475m, luckyMoneyHKReceiveUI.getString(R.string.god, r1.K(r1.z(sv2Var.f410219p), 10)));
                        if (sv2Var.f410215i == 1 || (i16 = sv2Var.f410216m) == 4 || i16 == 5 || i16 == 1) {
                            luckyMoneyHKReceiveUI.f136478p.setVisibility(8);
                            luckyMoneyHKReceiveUI.f136479q.setVisibility(8);
                            if (x8.K0(sv2Var.f410217n)) {
                                luckyMoneyHKReceiveUI.f136477o.setVisibility(8);
                            } else {
                                luckyMoneyHKReceiveUI.f136477o.setText(sv2Var.f410217n);
                                luckyMoneyHKReceiveUI.f136477o.setVisibility(0);
                                luckyMoneyHKReceiveUI.f136477o.setSingleLine(false);
                            }
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) luckyMoneyHKReceiveUI.f136480r.getLayoutParams();
                            layoutParams.bottomMargin = com.tencent.mm.sdk.platformtools.j.d(luckyMoneyHKReceiveUI.getContext(), 30.0f);
                            luckyMoneyHKReceiveUI.f136480r.setLayoutParams(layoutParams);
                            z16 = true;
                        } else {
                            if (!x8.K0(sv2Var.f410217n)) {
                                luckyMoneyHKReceiveUI.f136476n.setText(sv2Var.f410217n);
                                luckyMoneyHKReceiveUI.f136476n.setVisibility(0);
                            }
                            if (!x8.K0(sv2Var.f410213g)) {
                                z4.E(luckyMoneyHKReceiveUI.getContext(), luckyMoneyHKReceiveUI.f136477o, sv2Var.f410213g);
                                luckyMoneyHKReceiveUI.f136477o.setVisibility(0);
                                luckyMoneyHKReceiveUI.f136476n.setVisibility(8);
                            }
                            luckyMoneyHKReceiveUI.f136478p.setOnClickListener(new k(this, new xc3.m(luckyMoneyHKReceiveUI.f136478p, "ce_open_lm", "<LuckyMoney>"), sv2Var));
                            z16 = false;
                        }
                        if (w1.s().equals(null) || (sv2Var.f410218o == 1 && z16)) {
                            if (sv2Var.f410218o == 1) {
                                luckyMoneyHKReceiveUI.f136482t.setText(R.string.f48250gk1);
                            }
                            View view = luckyMoneyHKReceiveUI.f136480r;
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(0);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            luckyMoneyHKReceiveUI.f136480r.setOnClickListener(new l(this));
                            luckyMoneyHKReceiveUI.f136481s.setVisibility(8);
                        } else {
                            View view2 = luckyMoneyHKReceiveUI.f136480r;
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(8);
                            Collections.reverse(arrayList2);
                            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            luckyMoneyHKReceiveUI.f136481s.setVisibility(0);
                        }
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) luckyMoneyHKReceiveUI.f136473h.getLayoutParams();
                        layoutParams2.topMargin = com.tencent.mm.sdk.platformtools.j.d(luckyMoneyHKReceiveUI.getContext(), 118.0f);
                        luckyMoneyHKReceiveUI.f136473h.setLayoutParams(layoutParams2);
                        if (oj.C()) {
                            luckyMoneyHKReceiveUI.f136485w.setBackgroundResource(R.color.BW_0_Alpha_0_8);
                            oj.m0(luckyMoneyHKReceiveUI, luckyMoneyHKReceiveUI.getResources().getColor(R.color.BW_0_Alpha_0_8));
                        } else {
                            luckyMoneyHKReceiveUI.f136485w.setBackgroundResource(R.color.f36183x8);
                            oj.m0(luckyMoneyHKReceiveUI, luckyMoneyHKReceiveUI.getResources().getColor(R.color.f36183x8));
                        }
                        View contentView = luckyMoneyHKReceiveUI.getContentView();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(0);
                        Collections.reverse(arrayList3);
                        ie0.a.d(contentView, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        contentView.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View view3 = luckyMoneyHKReceiveUI.f136483u;
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(0);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI$6", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        z4.A(luckyMoneyHKReceiveUI.f136483u);
                    }
                }
            } else {
                String str = LuckyMoneyHKReceiveUI.C;
                if (!x8.K0(sv2Var.f410211e)) {
                    str = sv2Var.f410211e;
                }
                e1.S(luckyMoneyHKReceiveUI.getContext(), str);
                luckyMoneyHKReceiveUI.finish();
            }
        } else {
            String str2 = LuckyMoneyHKReceiveUI.C;
            if (!x8.K0(fVar.f66522c)) {
                str2 = fVar.f66522c;
            }
            e1.S(luckyMoneyHKReceiveUI.getContext(), str2);
            luckyMoneyHKReceiveUI.finish();
        }
        return null;
    }
}
