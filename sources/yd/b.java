package yd;

import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.jsapi.o1;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.plugin.appbrand.widget.input.j2;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.m0;
import mf.p0;

/* loaded from: classes8.dex */
public final class b implements j2, x, v, w, mf.h {

    /* renamed from: d, reason: collision with root package name */
    public final p5 f434791d;

    /* renamed from: f, reason: collision with root package name */
    public int f434793f;

    /* renamed from: g, reason: collision with root package name */
    public k2 f434794g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f434795h;

    /* renamed from: e, reason: collision with root package name */
    public final o1 f434792e = new o1();

    /* renamed from: i, reason: collision with root package name */
    public boolean f434796i = true;

    public b(p5 p5Var, kotlin.jvm.internal.i iVar) {
        this.f434791d = p5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void a(boolean z16) {
        this.f434795h = z16;
        if (!this.f434796i) {
            m2.j("MicroMsg.AppBrandPageViewKeyboardHeightEmitter", "onKeyboardStateChanged been called, but interrupted", null);
            return;
        }
        int i16 = z16 ? this.f434793f : 0;
        p5 p5Var = this.f434791d;
        t8 t8VarC1 = p5Var.c1();
        kotlin.jvm.internal.o.f(t8VarC1, "getService(...)");
        this.f434792e.x(i16, t8VarC1, p5Var, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        ViewGroup viewGroup = this.f434791d.F;
        if (viewGroup == null) {
            return;
        }
        kotlin.jvm.internal.o.d(viewGroup);
        k2 k2VarE = g1.e(viewGroup);
        this.f434794g = k2VarE;
        if (k2VarE != null) {
            k2VarE.a(this);
        }
        p0 p0Var = p0.f304700a;
        p0.f304701b.add(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        if (this.f434795h) {
            p5 p5Var = this.f434791d;
            if (p5Var.c1() != null) {
                t8 t8VarC1 = p5Var.c1();
                kotlin.jvm.internal.o.f(t8VarC1, "getService(...)");
                this.f434792e.x(0, t8VarC1, p5Var, null);
            }
        }
        k2 k2Var = this.f434794g;
        if (k2Var != null) {
            k2Var.g(this);
        }
        this.f434794g = null;
        p0 p0Var = p0.f304700a;
        m0.a(p0.f304701b).remove(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public void d(int i16) {
        this.f434793f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.j2
    public int getHeight() {
        return this.f434793f;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        k2 k2Var = this.f434794g;
        if (k2Var != null) {
            k2Var.g(this);
        }
        p0 p0Var = p0.f304700a;
        m0.a(p0.f304701b).remove(this);
    }
}
