package yx0;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import nx0.g0;
import nx0.g1;
import nx0.n0;
import tw4.e1;

/* loaded from: classes4.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f440226a = new u();

    public static final void a(u uVar, boolean z16, v1 v1Var) {
        uVar.getClass();
        Context context = v1Var.f198618f.getContext();
        if (z16) {
            v1Var.p(false);
        } else {
            e1.D(context, context.getString(R.string.g0f), "", context.getString(R.string.g0e), false, null);
        }
    }

    public final void b(Context context, String talkUsername) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talkUsername, "talkUsername");
        v1 v1Var = new v1(context);
        v1Var.j(R.layout.bom);
        ViewGroup viewGroup = v1Var.B;
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.f41778hb1);
        TextView textView = (TextView) viewGroup.findViewById(R.id.f41780hb3);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.f41782hb5);
        Button button = (Button) viewGroup.findViewById(R.id.f41781hb4);
        Button button2 = (Button) viewGroup.findViewById(R.id.f41777hb0);
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.f41779hb2);
        g1 g1Var = g1.f315038d;
        g0 g0VarB = n0.b(talkUsername);
        if (g0VarB == null) {
            m2.e("MicroMsg.OpenIMKefuLocReqDialog", "%s maybe is wrong? getContactFromLocal return null", talkUsername);
            return;
        }
        com.tencent.mm.pluginsdk.ui.u.a(imageView, g0VarB.field_username);
        textView.setText(g0VarB.field_nickname);
        textView2.setText(vx0.g.b(g0VarB.D0()));
        v1Var.q();
        textView3.setOnClickListener(new m(viewGroup));
        button.setOnClickListener(new o(viewGroup, g0VarB, v1Var));
        button2.setOnClickListener(new s(viewGroup, g0VarB, v1Var));
    }
}
