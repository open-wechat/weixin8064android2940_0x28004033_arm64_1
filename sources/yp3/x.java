package yp3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import i90.t0;
import wq4.cj0;

/* loaded from: classes14.dex */
public class x implements lp3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f438404a;

    public x(t0 t0Var) {
        this.f438404a = t0Var;
    }

    @Override // lp3.u
    public void a(Context context, boolean z16, cj0 cj0Var) {
        t0 t0Var = this.f438404a;
        if (cj0Var == null || !z16) {
            m2.j("MicroMsg.SafeSwitchTipDialog", "doSave. response = success", null);
            t0Var.a();
        } else {
            m2.j("MicroMsg.SafeSwitchTipDialog", "doSave. response = fail", null);
            t0Var.onSuccess();
        }
    }
}
