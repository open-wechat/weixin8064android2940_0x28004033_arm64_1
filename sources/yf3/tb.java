package yf3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.vas.VASActivity;
import di5.a;

/* loaded from: classes.dex */
public final class tb extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f435969d;

    /* renamed from: e */
    public final /* synthetic */ wb f435970e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(AppCompatActivity appCompatActivity, wb wbVar) {
        super(0);
        this.f435969d = appCompatActivity;
        this.f435970e = wbVar;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f435969d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.ui.vas.VASActivity");
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(((VASActivity) appCompatActivity).getContainerActivity());
        z3Var.f197543b = this.f435970e;
        return z3Var;
    }
}
