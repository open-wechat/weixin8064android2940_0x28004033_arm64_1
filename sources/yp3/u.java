package yp3;

import android.content.Context;
import com.tencent.mm.plugin.setting.ui.setting.cg;
import i90.t0;

/* loaded from: classes14.dex */
public class u implements cg {

    /* renamed from: a */
    public final /* synthetic */ Context f438393a;

    /* renamed from: b */
    public final /* synthetic */ int f438394b;

    /* renamed from: c */
    public final /* synthetic */ long f438395c;

    /* renamed from: d */
    public final /* synthetic */ j0 f438396d;

    /* renamed from: e */
    public final /* synthetic */ t0 f438397e;

    /* renamed from: f */
    public final /* synthetic */ boolean f438398f;

    public u(Context context, int i16, long j16, j0 j0Var, t0 t0Var, boolean z16) {
        this.f438393a = context;
        this.f438394b = i16;
        this.f438395c = j16;
        this.f438396d = j0Var;
        this.f438397e = t0Var;
        this.f438398f = z16;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.cg
    public void a(boolean z16) {
        if (z16) {
            k0.a(this.f438393a, this.f438394b, 1, this.f438395c, 0L, new t(this), this.f438398f);
        } else {
            this.f438397e.a();
        }
    }
}
