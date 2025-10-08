package yf5;

import android.view.View;
import gg5.w3;

/* loaded from: classes6.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436268d;

    public u0(a1 a1Var) {
        this.f436268d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a1 a1Var = this.f436268d;
        a1Var.getClass();
        w3.f("XWebNativeInterface", "xwebToJS, videoChangeStatus");
        a1Var.f436174f.evaluateJavascript("xwebVideoBridge.xwebToJS_Video_Play();", new o(a1Var));
        a1Var.y();
    }
}
