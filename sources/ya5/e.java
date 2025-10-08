package ya5;

import android.view.View;
import bb5.g;
import com.tencent.mm.zoomimage.subsampling.internal.e0;
import com.tencent.mm.zoomimage.subsampling.internal.g0;
import com.tencent.mm.zoomimage.subsampling.internal.i0;
import com.tencent.mm.zoomimage.subsampling.internal.j;
import com.tencent.mm.zoomimage.subsampling.internal.m0;
import com.tencent.mm.zoomimage.subsampling.internal.n;
import com.tencent.mm.zoomimage.subsampling.internal.p;
import com.tencent.mm.zoomimage.subsampling.internal.r;
import com.tencent.mm.zoomimage.subsampling.internal.v1;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: a */
    public final g f433474a;

    /* renamed from: b */
    public x0 f433475b;

    /* renamed from: c */
    public final m0 f433476c;

    /* renamed from: d */
    public final View f433477d;

    /* renamed from: e */
    public final i2 f433478e;

    /* renamed from: f */
    public final i2 f433479f;

    /* renamed from: g */
    public final i2 f433480g;

    /* renamed from: h */
    public final i2 f433481h;

    /* renamed from: i */
    public final i2 f433482i;

    /* renamed from: j */
    public final e3 f433483j;

    /* renamed from: k */
    public final i2 f433484k;

    /* renamed from: l */
    public final i2 f433485l;

    /* renamed from: m */
    public final i2 f433486m;

    /* renamed from: n */
    public final i2 f433487n;

    /* renamed from: o */
    public final i2 f433488o;

    /* renamed from: p */
    public final i2 f433489p;

    /* renamed from: q */
    public final i2 f433490q;

    /* renamed from: r */
    public final e3 f433491r;

    /* renamed from: s */
    public final e3 f433492s;

    /* renamed from: t */
    public final e3 f433493t;

    /* renamed from: u */
    public final e3 f433494u;

    public e(g zoomableEngine) {
        o.g(zoomableEngine, "zoomableEngine");
        this.f433474a = zoomableEngine;
        m0 m0Var = new m0("SubsamplingEngine", zoomableEngine.f14107a, null, new b(this), new c(this), new d(this));
        this.f433476c = m0Var;
        View view = zoomableEngine.f14108b;
        this.f433477d = view;
        Boolean bool = Boolean.FALSE;
        m0Var.f201623i.getClass();
        this.f433478e = h3.a(m0Var.f201631q);
        this.f433479f = h3.a(Integer.valueOf(m0Var.f201630p));
        this.f433480g = h3.a(Boolean.valueOf(m0Var.f201632r));
        this.f433481h = h3.a(Boolean.valueOf(m0Var.f201633s));
        i2 i2VarA = h3.a(bool);
        this.f433482i = i2VarA;
        this.f433483j = i2VarA;
        this.f433484k = h3.a(m0Var.f201636v);
        i2 i2VarA2 = h3.a(Boolean.valueOf(m0Var.f201637w));
        this.f433485l = i2VarA2;
        i2 i2VarA3 = h3.a(m0Var.f201638x);
        this.f433486m = i2VarA3;
        i2 i2VarA4 = h3.a(m0Var.f201639y);
        this.f433487n = i2VarA4;
        this.f433488o = h3.a(Integer.valueOf(m0Var.f201640z));
        i2 i2VarA5 = h3.a(m0Var.A);
        this.f433489p = i2VarA5;
        this.f433490q = h3.a(m0Var.B);
        this.f433491r = i2VarA2;
        this.f433492s = i2VarA5;
        this.f433493t = i2VarA3;
        this.f433494u = i2VarA4;
        view.addOnAttachStateChangeListener(new a(this));
        if (view.isAttachedToWindow()) {
            a();
        }
    }

    public final void a() {
        if (this.f433475b != null) {
            return;
        }
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        this.f433475b = y0.a(f3Var);
        m0 m0Var = this.f433476c;
        m0Var.getClass();
        wa5.b.d();
        if (m0Var.f201620f != null) {
            return;
        }
        x0 x0VarA = y0.a(f3Var);
        m0Var.f201620f = x0VarA;
        l.d(x0VarA, null, null, new j(m0Var, null), 3, null);
        l.d(x0VarA, null, null, new com.tencent.mm.zoomimage.subsampling.internal.l(m0Var, null), 3, null);
        l.d(x0VarA, null, null, new n(m0Var, null), 3, null);
        l.d(x0VarA, null, null, new p(m0Var, null), 3, null);
        l.d(x0VarA, null, null, new r(m0Var, null), 3, null);
        androidx.lifecycle.o oVar = m0Var.f201634t;
        if (oVar != null) {
            oVar.a(m0Var.f201628n);
        }
        if (m0Var.f201629o != null) {
            m0Var.f("setImage");
        }
    }

    public final void b(boolean z16) {
        ((g3) this.f433480g).i(Boolean.valueOf(z16));
        m0 m0Var = this.f433476c;
        m0Var.getClass();
        wa5.b.d();
        if (m0Var.f201632r != z16) {
            m0Var.f201616b.a(new e0(m0Var, z16));
            m0Var.f201632r = z16;
            v1 v1Var = m0Var.f201621g;
            if (v1Var == null || v1Var.f201763r == z16) {
                return;
            }
            v1Var.f201763r = z16;
            v1Var.d("disabledBackgroundTilesChanged");
        }
    }

    public final void c(int i16) {
        ((g3) this.f433479f).i(Integer.valueOf(i16));
        m0 m0Var = this.f433476c;
        m0Var.getClass();
        wa5.b.d();
        if (m0Var.f201630p != i16) {
            m0Var.f201616b.a(new g0(i16, m0Var));
            m0Var.f201630p = i16;
            v1 v1Var = m0Var.f201621g;
            if (v1Var == null) {
                return;
            }
            v1Var.f201762q = i16;
        }
    }

    public final void d(va5.n tileAnimationSpec) {
        o.g(tileAnimationSpec, "tileAnimationSpec");
        ((g3) this.f433478e).i(tileAnimationSpec);
        m0 m0Var = this.f433476c;
        m0Var.getClass();
        wa5.b.d();
        if (o.b(m0Var.f201631q, tileAnimationSpec)) {
            return;
        }
        m0Var.f201616b.a(new i0(m0Var, tileAnimationSpec));
        m0Var.f201631q = tileAnimationSpec;
        v1 v1Var = m0Var.f201621g;
        if (v1Var == null) {
            return;
        }
        v1Var.f201764s = tileAnimationSpec;
    }
}
