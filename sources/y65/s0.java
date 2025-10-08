package y65;

import com.tencent.mm.sdk.platformtools.m2;
import j1.d5;
import j1.u2;

/* loaded from: classes12.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f432648e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f432649f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c3.g0 f432650g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y1.d0 f432651h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(z65.n0 n0Var, d5 d5Var, u2 u2Var, c3.g0 g0Var, y1.d0 d0Var) {
        super(0);
        this.f432647d = n0Var;
        this.f432648e = d5Var;
        this.f432649f = u2Var;
        this.f432650g = g0Var;
        this.f432651h = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        z65.n0 n0Var = this.f432647d;
        n0Var.Q3("");
        if (!kotlin.jvm.internal.o.b(((z65.o0) this.f432648e.getValue()).name(), "NO_START")) {
            n0Var.f442184f.setValue(z65.o0.f442204d);
        }
        if (!((Boolean) this.f432649f.getValue()).booleanValue()) {
            c3.g0 g0Var = this.f432650g;
            if (g0Var == null) {
                m2.e("MicroMsg.ImageQuerySearchBar", "input service is null", null);
            }
            if (g0Var != null && g0Var.f19291b.get() != null) {
                ((zk5.o) ((c3.p0) g0Var.f19290a).f19330j).g(c3.h0.ShowKeyboard);
            }
            this.f432651h.a();
        }
        return oh5.f0.f319900a;
    }
}
