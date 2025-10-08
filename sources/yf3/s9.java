package yf3;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.ui.MMActivity;
import i31.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class s9 extends j9 {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NormalUserFooterPreference f435937g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(NormalUserFooterPreference normalUserFooterPreference) {
        super(normalUserFooterPreference);
        this.f435937g = normalUserFooterPreference;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        nt0.n8.e().s(30, this);
        nt0.n8.e().s(a.CTRL_INDEX, this);
        nt0.n8.e().s(p61.h.CTRL_INDEX, this);
    }

    @Override // yf3.j9, yf3.a9
    public void f() {
        i();
        o();
        nt0.n8.e().a(30, this);
        nt0.n8.e().a(a.CTRL_INDEX, this);
        nt0.n8.e().a(p61.h.CTRL_INDEX, this);
        super.f();
    }

    @Override // yf3.j9, yf3.a9
    public void i() {
        NormalUserFooterPreference normalUserFooterPreference = this.f435937g;
        View view = normalUserFooterPreference.f144964p0;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyBaseHandler", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyBaseHandler", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = normalUserFooterPreference.f144967r1;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyBaseHandler", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$VertifyBaseHandler", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Button button = normalUserFooterPreference.f144971v1;
        if (button != null) {
            button.setVisibility(8);
        }
        Button button2 = normalUserFooterPreference.f144976y1;
        if (button2 != null) {
            button2.setVisibility(8);
        }
        Button button3 = normalUserFooterPreference.f144972w1;
        if (button3 != null) {
            button3.setVisibility(8);
        }
        Button button4 = normalUserFooterPreference.f144970u1;
        if (button4 != null) {
            button4.setVisibility(8);
        }
        TextView textView = normalUserFooterPreference.f144977z1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        o();
    }

    @Override // yf3.a9, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        List list;
        if (n1Var.getType() == 30 || n1Var.getType() == 667 || n1Var.getType() == 853) {
            o();
            NormalUserFooterPreference normalUserFooterPreference = this.f435937g;
            if (com.tencent.mm.sdk.platformtools.x8.U0(normalUserFooterPreference.f186180d)) {
                if (i16 == 0 && i17 == 0) {
                    if (n1Var.getType() == 30) {
                        com.tencent.mm.pluginsdk.model.a3 a3Var = (com.tencent.mm.pluginsdk.model.a3) n1Var;
                        StringBuilder sb6 = new StringBuilder("VerifyBaseHandler onSceneEnd, opCode = ");
                        int i18 = a3Var.f178571g;
                        sb6.append(i18);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NormalUserFooterPreference", sb6.toString(), null);
                        if ((i18 == 1 || i18 == 3) && (list = a3Var.f178570f) != null && list.contains(normalUserFooterPreference.K.h1())) {
                            normalUserFooterPreference.A1 = true;
                            p();
                            NormalUserFooterPreference normalUserFooterPreference2 = ((w9) this).f435937g;
                            a9 a9Var = normalUserFooterPreference2.Z;
                            if (a9Var != null) {
                                a9Var.i();
                            }
                            j9 j9Var = new j9(normalUserFooterPreference2);
                            normalUserFooterPreference2.Z = j9Var;
                            j9Var.h();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                dq4.r.k((String) it.next(), normalUserFooterPreference.M, "NormalUserFooterPreference verify onsceneEnd opCode: " + i18);
                            }
                            ((com.tencent.mm.booter.notification.x) nt0.n8.f()).h();
                            return;
                        }
                        return;
                    }
                    if (n1Var.getType() == 667 || n1Var.getType() == 853) {
                        normalUserFooterPreference.A1 = true;
                        p();
                        NormalUserFooterPreference normalUserFooterPreference3 = ((w9) this).f435937g;
                        a9 a9Var2 = normalUserFooterPreference3.Z;
                        if (a9Var2 != null) {
                            a9Var2.i();
                        }
                        j9 j9Var2 = new j9(normalUserFooterPreference3);
                        normalUserFooterPreference3.Z = j9Var2;
                        j9Var2.h();
                        dq4.r.k(normalUserFooterPreference.K.h1(), normalUserFooterPreference.M, "NormalUserFooterPreference verify onsceneEnd openIm");
                        ((com.tencent.mm.booter.notification.x) nt0.n8.f()).h();
                        return;
                    }
                }
                MMActivity mMActivity = normalUserFooterPreference.C1;
                if (i16 == 4 && i17 == -302) {
                    int i19 = n1Var.getType() == 30 ? ((com.tencent.mm.pluginsdk.model.a3) n1Var).f178571g : 0;
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NormalUserFooterPreference", "VerifyBaseHandler onSceneEnd, verify relation out of date, opCode = %d", Integer.valueOf(i19));
                    if (i19 == 3 || n1Var.getType() == 853) {
                        tw4.e1.z(mMActivity, mMActivity.getString(R.string.bja), mMActivity.getString(R.string.f46545yv), mMActivity.getString(R.string.f45978i6), mMActivity.getString(R.string.f46319sg), new r9(this), null);
                        return;
                    }
                    return;
                }
                if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
                    return;
                }
                Context context = normalUserFooterPreference.f186180d;
                if (i16 == 1) {
                    if (nt0.n8.e().n()) {
                        nt0.n8.e().m();
                        return;
                    } else {
                        if (com.tencent.mm.network.v2.a(context)) {
                            com.tencent.mm.pluginsdk.ui.tools.c5.a(context);
                            return;
                        }
                        return;
                    }
                }
                if (i16 == 2) {
                    co.a.makeText(context, context.getString(R.string.f46471wu), 0).show();
                    return;
                }
                if (i16 != 4) {
                    return;
                }
                if (i17 == -100 || i17 == -2023) {
                    rg0.j1.i();
                    rg0.j1.b();
                    tw4.e1.L(context, rg0.m.f345540w, is4.a.r(context, R.string.f46545yv), new p9(this), new q9(this));
                    return;
                }
                if (i16 == 4 && i17 == -34) {
                    str = mMActivity.getString(R.string.fbm);
                } else if (i16 == 4 && i17 == -94) {
                    str = mMActivity.getString(R.string.fbp);
                } else if (i16 != 4 || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    str = mMActivity.getString(R.string.iil);
                }
                co.a.makeText(mMActivity, str, 1).show();
            }
        }
    }

    public final void p() {
        com.tencent.mm.storage.d3 d3Var;
        com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
        NormalUserFooterPreference normalUserFooterPreference = this.f435937g;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) h7VarR).n(normalUserFooterPreference.K.h1(), true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            com.tencent.mm.storage.d3 d3Var2 = normalUserFooterPreference.K;
            if (((com.tencent.mm.storage.o3) nt0.n8.b().r()).l0(d3Var2)) {
                d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(normalUserFooterPreference.K.h1(), true);
                d3Var = d3VarN;
            } else {
                d3Var = null;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NormalUserFooterPreference", "insert contact failed, username = " + d3Var2.h1(), null);
            }
        } else {
            d3Var = d3VarN;
        }
        normalUserFooterPreference.K = d3Var;
        com.tencent.mm.storage.d3 d3Var3 = normalUserFooterPreference.K;
        if (d3Var3 != null) {
            nt0.b2.k0(d3Var3);
        }
    }
}
