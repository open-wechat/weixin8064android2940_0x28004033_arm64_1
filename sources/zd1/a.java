package zd1;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.widget.f0;
import com.tencent.mm.plugin.appbrand.widget.halfscreen.j0;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f443555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.widget.c0 f443556e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c0 c0Var, com.tencent.mm.plugin.appbrand.widget.c0 c0Var2) {
        super(0);
        this.f443555d = c0Var;
        this.f443556e = c0Var2;
    }

    @Override // di5.a
    public Object invoke() {
        k6 k6VarI0;
        j0 j0Var;
        f0 f0Var;
        c0 c0Var = this.f443555d;
        if (c0Var != null && (k6VarI0 = c0Var.I0()) != null && (j0Var = k6VarI0.f79175w2) != null && (f0Var = j0Var.f85928d) != null) {
            f0Var.s(this.f443556e, null, true);
        }
        return oh5.f0.f319900a;
    }
}
