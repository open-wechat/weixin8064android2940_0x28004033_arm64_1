package ye2;

import android.app.Activity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.ph;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f435141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f435142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f435143f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j5 f435144g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f435145h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(boolean z16, p0 p0Var, kotlin.jvm.internal.f0 f0Var, j5 j5Var, kotlin.jvm.internal.g0 g0Var) {
        super(0);
        this.f435141d = z16;
        this.f435142e = p0Var;
        this.f435143f = f0Var;
        this.f435144g = j5Var;
        this.f435145h = g0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b bVar;
        boolean z16 = this.f435141d;
        p0 p0Var = this.f435142e;
        if (z16) {
            ah0.v.H(p0Var.j().getDataListJustForAdapter(), new g(this.f435145h));
            kotlin.jvm.internal.f0 f0Var = this.f435143f;
            if (f0Var.f292775d >= 0 && (bVar = p0Var.f435184e) != null) {
                ((ph) ((f1) bVar).a()).onItemRangeRemoved(f0Var.f292775d, 1);
            }
        } else {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) this.f435144g;
            if (baseFinderFeed != null) {
                we2.u0 u0Var = we2.u0.f391426a;
                String str = p0Var.f435182c;
                Activity activity = p0Var.f435180a;
                al2 al2VarL = p0Var.l();
                b bVar2 = p0Var.f435184e;
                u0Var.d(str, activity, al2VarL, bVar2 != null ? ((f1) bVar2).a() : null, p0Var.j(), 0, baseFinderFeed, true, false);
            }
        }
        return oh5.f0.f319900a;
    }
}
