package yp3;

import android.content.Context;
import com.tencent.mm.plugin.setting.ui.setting.cg;
import i90.t0;

/* loaded from: classes14.dex */
public class z implements cg {

    /* renamed from: a */
    public final /* synthetic */ Context f438406a;

    /* renamed from: b */
    public final /* synthetic */ long f438407b;

    /* renamed from: c */
    public final /* synthetic */ t0 f438408c;

    public z(Context context, long j16, t0 t0Var) {
        this.f438406a = context;
        this.f438407b = j16;
        this.f438408c = t0Var;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.cg
    public void a(boolean z16) {
        if (z16) {
            k0.a(this.f438406a, 3, 1, this.f438407b, 0L, new y(this), false);
        } else {
            this.f438408c.a();
        }
    }
}
