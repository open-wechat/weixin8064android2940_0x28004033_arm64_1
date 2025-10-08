package yp3;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.setting.ui.setting.cg;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.widget.dialog.k3;
import i90.t0;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;
import tw4.u7;

/* loaded from: classes14.dex */
public abstract class k0 {
    public static void a(Context context, int i16, int i17, long j16, long j17, lp3.u uVar, boolean z16) {
        lp3.k kVar = z16 ? new lp3.k(context, i16, i17, j16, j17, uVar, true) : new lp3.k(context, i16, i17, j16, j17, uVar);
        kVar.f299114g = true;
        if (kVar.f299112e instanceof Activity) {
            lp3.j jVar = new lp3.j(kVar);
            kVar.f299117m = jVar;
            x3.i(jVar, 200L);
        }
        lp3.h hVar = new lp3.h(kVar);
        kVar.f299116i = hVar;
        x3.i(hVar, 60000L);
        j1.n().f345592b.a(4071, kVar);
        j1.n().f345592b.g(kVar.f299124t ? new lp3.x(kVar.f299115h, kVar.f299119o, kVar.f299123s, kVar.f299122r, true) : new lp3.x(kVar.f299115h, kVar.f299119o, kVar.f299121q, kVar.f299120p, false));
    }

    public static void b(Context context, long j16, boolean z16, t0 t0Var) {
        if (z16) {
            k(context, context.getString(e(j16)), new w(context, j16 | 0, j16, t0Var), true);
            return;
        }
        long j17 = j16 | 0;
        m2.j("MicroMsg.SafeSwitchTipDialog", "doSave. switchValue = 0, WhichExtFunctionSwitch= " + j17, null);
        a(context, 3, 2, j17, 0L, new x(t0Var), true);
    }

    public static List c(Context context) {
        ArrayList arrayList = new ArrayList();
        if ("zh_CN".equals(k2.f(context))) {
            arrayList.add(context.getResources().getString(R.string.iog));
            arrayList.add(context.getResources().getString(R.string.iob));
            arrayList.add(context.getResources().getString(R.string.iod));
            arrayList.add(context.getResources().getString(R.string.io9));
        } else {
            arrayList.add(context.getResources().getString(R.string.iof));
            arrayList.add(context.getResources().getString(R.string.ioa));
            arrayList.add(context.getResources().getString(R.string.ioc));
            arrayList.add(context.getResources().getString(R.string.io8));
        }
        return arrayList;
    }

    public static List d(Context context) {
        ArrayList arrayList = new ArrayList();
        if (f(context)) {
            arrayList.add(context.getString(R.string.ioe));
            arrayList.add(context.getString(R.string.io_));
            arrayList.add(context.getString(R.string.ijn));
            arrayList.add(context.getString(R.string.ijm));
        } else {
            arrayList.add(context.getString(R.string.n18));
            arrayList.add(context.getString(R.string.n17));
            arrayList.add(context.getString(R.string.n10));
            arrayList.add(context.getString(R.string.n0z));
        }
        return arrayList;
    }

    public static int e(long j16) {
        return j16 == 34359738368L ? R.string.ijj : j16 == 67108864 ? R.string.iji : j16 == 2097152 ? R.string.ijk : j16 == 16777216 ? R.string.ijg : j16 == 8 ? R.string.ijl : j16 == 256 ? R.string.ijh : j16 == 8388608 ? R.string.lxp : R.string.ijp;
    }

    public static boolean f(Context context) {
        String strF = k2.f(context);
        return "zh_TW".equals(strF) || "zh_HK".equals(strF) || "zh_CN".equals(strF) || "en".equals(strF);
    }

    public static void g(Context context, String str, String str2, String str3, i90.s0 s0Var) throws Resources.NotFoundException {
        s sVar = new s(s0Var);
        m mVar = new m(context);
        TextView textView = mVar.L;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = mVar.M;
        if (textView2 != null) {
            textView2.setText(str2);
        }
        e0 e0Var = new e0(mVar);
        Button button = mVar.N;
        if (button != null) {
            button.setOnClickListener(e0Var);
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).vb(context, c(context), str2, d(context), mVar.M);
        f0 f0Var = new f0(mVar);
        Button button2 = mVar.P;
        if (button2 != null) {
            button2.setOnClickListener(f0Var);
        }
        if (x8.K0(str3)) {
            String string = context.getResources().getString(R.string.ijc);
            if (button != null) {
                button.setText(string);
            }
        } else if (button != null) {
            button.setText(str3);
        }
        mVar.l(new g0(sVar, mVar));
        if (button2 != null) {
            button2.setTextColor(button2.getResources().getColor(R.color.FG_0));
        }
        if (button != null) {
            button.setBackground(button.getResources().getDrawable(R.drawable.jw));
        }
        if (button != null) {
            button.setTextColor(button.getResources().getColor(R.color.gj));
        }
        if (textView2 != null) {
            textView2.setTextSize(1, 14.0f);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dl);
        LinearLayout linearLayout = mVar.S;
        if (linearLayout != null && (linearLayout.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ((LinearLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = dimensionPixelSize;
        }
        h0 h0Var = new h0(mVar);
        mVar.K = h0Var;
        k3 k3Var = mVar.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198390i = h0Var;
        }
        View view = mVar.T;
        if (view != null) {
            mVar.j(view);
        }
        mVar.A();
    }

    public static void h(Context context, long j16, CheckBoxPreference checkBoxPreference, t0 t0Var, int i16) {
        j(context, j16, new i0(checkBoxPreference), t0Var, i16, false);
    }

    public static void i(Context context, long j16, j0 j0Var, t0 t0Var, int i16) throws Resources.NotFoundException {
        j(context, j16, j0Var, t0Var, i16, false);
    }

    public static void j(Context context, long j16, j0 j0Var, t0 t0Var, int i16, boolean z16) throws Resources.NotFoundException {
        k(context, context.getString(e(j16)), new u(context, i16, j16 | 0, j0Var, t0Var, z16), i16 == 3);
    }

    public static void k(Context context, String str, cg cgVar, boolean z16) throws Resources.NotFoundException {
        String string = f(context) ? context.getString(R.string.ijo) : context.getString(R.string.n11);
        m mVar = new m(context);
        TextView textView = mVar.L;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = mVar.M;
        if (textView2 != null) {
            textView2.setText(string);
        }
        a0 a0Var = new a0(mVar);
        Button button = mVar.N;
        if (button != null) {
            button.setOnClickListener(a0Var);
        }
        TextView textView3 = mVar.Q;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).vb(context, c(context), string, d(context), mVar.M);
        b0 b0Var = new b0(mVar);
        Button button2 = mVar.P;
        if (button2 != null) {
            button2.setOnClickListener(b0Var);
        }
        String string2 = context.getResources().getString(R.string.ijd);
        if (button != null) {
            button.setText(string2);
        }
        mVar.l(new c0(cgVar, mVar));
        d0 d0Var = new d0(mVar);
        mVar.K = d0Var;
        k3 k3Var = mVar.f198536e;
        if (k3Var != null) {
            k3Var.f198504b.f198390i = d0Var;
        }
        View view = mVar.T;
        if (view != null) {
            mVar.j(view);
        }
        mVar.A();
    }

    public static void l(Context context) {
        u7.i(context, context.getResources().getString(R.string.ije), R.raw.icons_filled_error);
    }

    public static void m(Context context) {
        u7.i(context, context.getResources().getString(R.string.ijf), R.raw.icons_filled_done);
    }
}
