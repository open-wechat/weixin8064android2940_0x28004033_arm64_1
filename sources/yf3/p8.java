package yf3;

import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;

/* loaded from: classes7.dex */
public class p8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f435826d;

    public p8(a9 a9Var) {
        this.f435826d = a9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a9 a9Var = this.f435826d;
        if (a9Var.f435374e.C1.isFinishing()) {
            return;
        }
        NormalUserFooterPreference normalUserFooterPreference = a9Var.f435374e;
        qi1.c.c(normalUserFooterPreference.C1, normalUserFooterPreference.K.h1(), true);
        qi1.c.l(a9Var.f435374e.C1);
    }
}
