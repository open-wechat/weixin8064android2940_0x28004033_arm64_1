package z60;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import oh5.n;
import tw4.g3;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a */
    public static final i f442042a = new i();

    /* renamed from: b */
    public static final oh5.g f442043b = oh5.h.a(f.f442037d);

    /* renamed from: c */
    public static final oh5.g f442044c = oh5.h.a(d.f442034d);

    /* renamed from: d */
    public static final oh5.g f442045d = oh5.h.a(c.f442033d);

    /* renamed from: e */
    public static final oh5.g f442046e = oh5.h.a(a.f442031d);

    /* renamed from: f */
    public static final oh5.g f442047f = oh5.h.a(b.f442032d);

    public final boolean a(TextView textView, int i16, boolean z16) {
        int i17;
        int i18;
        if (textView == null) {
            return false;
        }
        if (!z16 && f442042a.b(i16)) {
            return false;
        }
        Context context = textView.getContext();
        h0 h0Var = new h0();
        h0Var.f292782d = (String) ((n) f442045d).getValue();
        if (i16 == 7) {
            h0Var.f292782d = (String) ((n) f442047f).getValue();
            i17 = R.string.o7q;
            i18 = R.string.o7p;
        } else if (i16 != 8) {
            i17 = R.string.o1t;
            i18 = R.string.o1r;
        } else {
            h0Var.f292782d = (String) ((n) f442046e).getValue();
            i17 = R.string.nu4;
            i18 = R.string.nu3;
        }
        String string = context.getString(i17);
        o.f(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(context.getString(i18, string));
        spannableStringBuilder.setSpan(new e(h0Var, context), spannableStringBuilder.length() - string.length(), spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        return true;
    }

    public final boolean b(int i16) {
        if (i16 != 7 && i16 != 8) {
            i16 = 0;
        }
        oh5.g gVar = f442044c;
        Boolean bool = (Boolean) ((HashMap) ((n) gVar).getValue()).get(Integer.valueOf(i16));
        if (bool != null && bool.booleanValue()) {
            return bool.booleanValue();
        }
        boolean zI = ((r4) ((n) f442043b).getValue()).i("ConfirmScene_" + i16, false);
        ((HashMap) ((n) gVar).getValue()).put(Integer.valueOf(i16), Boolean.valueOf(zI));
        return zI;
    }

    public final void c(int i16) {
        if (i16 != 7 && i16 != 8) {
            i16 = 0;
        }
        ((HashMap) ((n) f442044c).getValue()).put(Integer.valueOf(i16), Boolean.TRUE);
        ((r4) ((n) f442043b).getValue()).C("ConfirmScene_" + i16, true);
    }

    public final void d(Context context, int i16, di5.a block) {
        o.g(context, "context");
        o.g(block, "block");
        if (b(i16)) {
            block.invoke();
            return;
        }
        g3 g3Var = new g3(context);
        g3Var.Q.setVisibility(8);
        g3Var.S.setVisibility(8);
        g gVar = new g(g3Var, block, i16);
        Button button = g3Var.N;
        button.setOnClickListener(gVar);
        g3Var.P.setOnClickListener(new h(g3Var));
        String string = context.getString(R.string.o1u);
        TextView textView = g3Var.L;
        textView.setText(string);
        textView.setVisibility(0);
        button.setText(context.getString(R.string.yq));
        int color = context.getColor(R.color.FG_0);
        TextView textView2 = g3Var.M;
        textView2.setTextColor(color);
        a(textView2, i16, false);
        textView2.setVisibility(0);
        textView2.setGravity(8388611);
        textView2.setTextSize(14.0f);
        g3Var.A();
    }
}
