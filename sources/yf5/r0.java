package yf5;

import android.view.View;
import com.tencent.xweb.n1;
import gg5.w3;

/* loaded from: classes6.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436263d;

    public r0(a1 a1Var) {
        this.f436263d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        n1 n1Var = gg5.t0.f247072c;
        if (n1Var != null) {
            n1Var.b(1749L, 7L, 1L);
        }
        a1 a1Var = this.f436263d;
        boolean z16 = !a1Var.R;
        a1Var.getClass();
        w3.f("XWebNativeInterface", "xwebToJS, videoMute muted:" + z16);
        a1Var.f436174f.evaluateJavascript(String.format("xwebVideoBridge.xwebToJS_Video_MuteChange(%b);", Boolean.valueOf(z16)), new s(a1Var));
    }
}
