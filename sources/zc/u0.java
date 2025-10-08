package zc;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes6.dex */
public class u0 extends k implements a {

    /* renamed from: h */
    public final View f443450h;

    /* renamed from: i */
    public final o0 f443451i;

    /* renamed from: m */
    public SwipeBackLayout f443452m;

    /* renamed from: n */
    public final Bundle f443453n;

    /* renamed from: o */
    public String f443454o;

    public u0(x xVar, o0 o0Var, Bundle bundle) {
        super(xVar);
        this.f443454o = null;
        s0 s0Var = new s0(this);
        this.f443453n = bundle == null ? new Bundle() : bundle;
        this.f443451i = o0Var;
        x xVar2 = this.f443408f;
        if (o0Var == null) {
            w wVar = ((u) xVar2).f443449a;
            Integer num = wVar.f443463h;
            wVar.f443463h = null;
            o0 o0VarA = q0.a(wVar.f443457b, num);
            o0Var = (o0VarA == null || !o0VarA.f443427g.equals(wVar.c())) ? null : o0VarA;
        }
        o0Var = o0Var == null ? new o0(this.f443406d, ((u) xVar2).f443449a.c()) : o0Var;
        this.f443451i = o0Var;
        o0Var.g((LinkedList) ((u) this.f443408f).f443449a.f443460e.f443394a.clone(), this);
        o0Var.f443428h = s0Var;
        View viewK = k();
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(this.f443406d, null);
        this.f443452m = swipeBackLayout;
        swipeBackLayout.setScrimColor(0);
        this.f443452m.addView(viewK);
        this.f443452m.setContentView(viewK);
        this.f443452m.d(new r0(this, new boolean[]{false}));
        this.f443450h = this.f443452m;
    }

    @Override // zc.k
    public void a() {
        f();
        this.f443407e.a(b0.class);
        o0 o0Var = this.f443451i;
        ViewParent parent = o0Var.f443429i.getView().getParent();
        if (parent instanceof ViewGroup) {
            m2.j("Luggage.LuggageWebCore", "removeSelfFromParent", null);
            ((ViewGroup) parent).removeView(o0Var.f443429i.getView());
        }
        i();
    }

    @Override // zc.k
    public void b(String str, Bundle bundle) {
        this.f443451i.j(str);
    }

    @Override // zc.k
    public boolean c() {
        o0 o0Var = this.f443451i;
        if (!(o0Var.f443429i.canGoBack() && o0Var.f443437t)) {
            return false;
        }
        o0Var.f443429i.goBack();
        return true;
    }

    @Override // zc.a
    public l0 getRuntime() {
        return this.f443451i;
    }

    public void i() {
        this.f443451i.a();
    }

    public String j() {
        return "";
    }

    public View k() {
        return this.f443451i.f443429i.getView();
    }
}
