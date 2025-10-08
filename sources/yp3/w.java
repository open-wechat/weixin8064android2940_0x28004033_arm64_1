package yp3;

import android.content.Context;
import com.tencent.mm.plugin.setting.ui.setting.cg;
import i90.t0;

/* loaded from: classes14.dex */
public class w implements cg {

    /* renamed from: a */
    public final /* synthetic */ Context f438400a;

    /* renamed from: b */
    public final /* synthetic */ long f438401b;

    /* renamed from: c */
    public final /* synthetic */ long f438402c;

    /* renamed from: d */
    public final /* synthetic */ t0 f438403d;

    public w(Context context, long j16, long j17, t0 t0Var) {
        this.f438400a = context;
        this.f438401b = j16;
        this.f438402c = j17;
        this.f438403d = t0Var;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.cg
    public void a(boolean z16) {
        if (z16) {
            k0.a(this.f438400a, 3, 1, this.f438401b, this.f438402c, new v(this), true);
        } else {
            this.f438403d.a();
        }
    }
}
