package zc;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class o0 extends l0 {

    /* renamed from: f */
    public final MutableContextWrapper f443426f;

    /* renamed from: g */
    public final Class f443427g;

    /* renamed from: h */
    public p0 f443428h;

    /* renamed from: i */
    public we.b f443429i;

    /* renamed from: m */
    public vc.l f443430m;

    /* renamed from: o */
    public xe.b f443432o;

    /* renamed from: p */
    public xe.d f443433p;

    /* renamed from: q */
    public String f443434q;

    /* renamed from: r */
    public final int f443435r;

    /* renamed from: n */
    public boolean f443431n = false;

    /* renamed from: s */
    public boolean f443436s = false;

    /* renamed from: t */
    public boolean f443437t = true;

    public o0(Context context, Class cls) {
        n0 n0Var = new n0(this);
        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(context);
        this.f443426f = mutableContextWrapper;
        cls = cls == null ? com.tencent.luggage.webview.default_impl.f.class : cls;
        this.f443427g = cls;
        new Handler(Looper.getMainLooper());
        this.f443435r = hashCode();
        this.f443432o = new xe.b();
        this.f443433p = new xe.d();
        this.f443432o.a(new xe.a(mutableContextWrapper));
        we.b bVar = (we.b) new hn5.b(cls, cls).d(mutableContextWrapper).f263458b;
        this.f443429i = bVar;
        bVar.setWebCore(this);
        this.f443429i.N(n0Var);
        this.f443430m = new vc.l(this.f443429i);
    }

    @Override // zc.l0
    public void a() {
        m2.j("Luggage.LuggageWebCore", "destroy", null);
        if (this.f443431n) {
            return;
        }
        this.f443429i.destroy();
    }

    @Override // zc.l0
    public vc.l d() {
        return this.f443430m;
    }

    @Override // zc.l0
    public String e() {
        return this.f443429i.getUserAgent();
    }

    public Object h() {
        try {
            return this.f443429i.getView();
        } catch (Exception e16) {
            m2.e(o0.class.getSimpleName(), "CoreImpl cast failed", e16);
            return null;
        }
    }

    public synchronized void i() {
        if (!this.f443436s) {
            m2.o("Luggage.LuggageWebCore", "try inject jsbridge", new Object[0]);
            this.f443430m.a();
            p0 p0Var = this.f443428h;
            if (p0Var != null) {
                vc.l lVar = this.f443430m;
                lVar.f380918a.evaluateJavascript(p0Var.a(), null);
            }
            this.f443436s = true;
        }
    }

    public void j(String str) {
        this.f443429i.loadUrl(str);
    }

    public void k() {
        if (this.f443431n) {
            this.f443431n = false;
            this.f443432o = new xe.b();
            this.f443433p = new xe.d();
            this.f443432o.a(new xe.a(this.f443426f));
        }
    }

    public void l(Context context) {
        this.f443426f.setBaseContext(context);
        we.b bVar = this.f443429i;
        if (bVar != null) {
            bVar.setContext(context);
        }
    }
}
