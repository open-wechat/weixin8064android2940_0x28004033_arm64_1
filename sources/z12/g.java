package z12;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.o;
import l32.u;
import qi2.t;

/* loaded from: classes2.dex */
public class g {

    /* renamed from: d */
    public final AppCompatActivity f441035d;

    /* renamed from: e */
    public i1 f441036e;

    public g(AppCompatActivity activity) {
        o.g(activity, "activity");
        this.f441035d = activity;
    }

    public boolean a() {
        return !(this instanceof t);
    }

    public void b(i1 bottomSheet) {
        o.g(bottomSheet, "bottomSheet");
        bottomSheet.f198461i = new a(this);
        bottomSheet.f198469q = new b(this);
        bottomSheet.f198483x = new c(this);
    }

    public void c(i1 bottomSheet) {
        o.g(bottomSheet, "bottomSheet");
        bottomSheet.f198463m = new d(this);
        bottomSheet.f198475t = new e(this);
    }

    public View d() {
        return null;
    }

    public void e(i1 bottomSheet) {
        o.g(bottomSheet, "bottomSheet");
    }

    public void f() {
    }

    public int g() {
        return 0;
    }

    public void h(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
    }

    public void i(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
    }

    public void j(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
    }

    public void k(Context context, View menuView, int i16, MenuItem menuItem) {
        o.g(context, "context");
        o.g(menuView, "menuView");
        o.g(menuItem, "menuItem");
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public void n() {
        m2.j("FinderShareHandler", "onCreate: " + this, null);
    }

    public void o() {
    }

    public void p() {
    }

    public void q() {
    }

    public void r() {
    }

    public void s() {
        if (this.f441036e == null) {
            i1 i1Var = new i1((Context) this.f441035d, g(), true);
            if (u()) {
                i1Var.r(d(), true);
            }
            e(i1Var);
            b(i1Var);
            c(i1Var);
            i1Var.f198453d = new f(this);
            this.f441036e = i1Var;
        }
        i1 i1Var2 = this.f441036e;
        if (i1Var2 != null) {
            i1Var2.u();
        }
    }

    public boolean t() {
        return !(this instanceof s22.b);
    }

    public boolean u() {
        return false;
    }

    public boolean v() {
        return this instanceof u;
    }
}
