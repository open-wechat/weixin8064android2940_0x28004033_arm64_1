package zn2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.o3;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a */
    public static final e f446370a = new e();

    public final String a(a aVar, Context context) throws Resources.NotFoundException {
        String str = aVar.f446360a;
        if (!(str == null || str.length() == 0)) {
            return aVar.f446360a;
        }
        if (aVar.f446362c) {
            String string = context.getResources().getString(R.string.sg);
            o.f(string, "getString(...)");
            return string;
        }
        String string2 = context.getResources().getString(R.string.x1);
        o.f(string2, "getString(...)");
        return string2;
    }

    public final int b(Context context, int i16) {
        return i16 != 1 ? i16 != 6 ? context.getResources().getColor(R.color.gj) : context.getResources().getColor(R.color.g9) : context.getResources().getColor(R.color.aax);
    }

    public final o3 c(Context context, View contentView, a leftBtnConfig, a rightBtnConfig, View view) {
        o.g(context, "context");
        o.g(contentView, "contentView");
        o.g(leftBtnConfig, "leftBtnConfig");
        o.g(rightBtnConfig, "rightBtnConfig");
        o3 o3Var = new o3(context, 1, 0);
        o3Var.m(a(leftBtnConfig, context), a(rightBtnConfig, context));
        int i16 = leftBtnConfig.f446361b;
        o3Var.u(b(context, i16));
        int i17 = rightBtnConfig.f446361b;
        int iB = b(context, i17);
        Button button = o3Var.f198549u;
        if (button != null) {
            button.setTextColor(iB);
        }
        o3Var.n(i16);
        o3Var.o(i17);
        b bVar = new b(leftBtnConfig, o3Var);
        c cVar = new c(rightBtnConfig, o3Var);
        o3Var.D = bVar;
        o3Var.E = cVar;
        o3Var.j(contentView);
        if (view != null) {
            o3Var.p(view);
        }
        o3Var.A();
        return o3Var;
    }

    public final o3 d(Context context, View contentView, a btnConfig, View view) throws Resources.NotFoundException {
        o.g(context, "context");
        o.g(contentView, "contentView");
        o.g(btnConfig, "btnConfig");
        o3 o3Var = new o3(context, 2, 0);
        String string = btnConfig.f446360a;
        if (string == null || string.length() == 0) {
            string = context.getResources().getString(R.string.vi);
        }
        o.d(string);
        o3Var.w(string);
        o3Var.v(btnConfig.f446361b);
        o3Var.F = new d(btnConfig, o3Var);
        o3Var.j(contentView);
        if (view != null) {
            o3Var.p(view);
        }
        o3Var.A();
        return o3Var;
    }
}
