package yr2;

import android.graphics.drawable.Drawable;
import android.view.View;
import as2.l1;
import bv4.n0;
import c75.s0;
import java.util.Map;
import xr2.c0;
import xr2.l0;

/* loaded from: classes7.dex */
public final class h extends c implements e10.m {

    /* renamed from: h, reason: collision with root package name */
    public final String f438956h;

    /* renamed from: i, reason: collision with root package name */
    public final String f438957i;

    /* renamed from: m, reason: collision with root package name */
    public final Map f438958m;

    /* renamed from: n, reason: collision with root package name */
    public final int f438959n;

    /* renamed from: o, reason: collision with root package name */
    public final String f438960o;

    /* renamed from: p, reason: collision with root package name */
    public final Drawable f438961p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f438962q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f438963r;

    /* renamed from: s, reason: collision with root package name */
    public final di5.l f438964s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String id6, String title, String desc, Map extraParams, int i16, String str, Drawable drawable, boolean z16, boolean z17, di5.l lVar) {
        super(id6, 0L, 2, null);
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(extraParams, "extraParams");
        this.f438956h = title;
        this.f438957i = desc;
        this.f438958m = extraParams;
        this.f438959n = i16;
        this.f438960o = str;
        this.f438961p = drawable;
        this.f438962q = z16;
        this.f438963r = z17;
        this.f438964s = lVar;
    }

    @Override // yr2.c
    public Drawable b() {
        Drawable drawable = this.f438961p;
        return drawable == null ? super.b() : drawable;
    }

    @Override // yr2.c
    public String c() {
        String str = this.f438960o;
        return str == null ? super.c() : str;
    }

    @Override // yr2.c
    public boolean e() {
        return this.f438962q;
    }

    @Override // yr2.c
    public boolean f() {
        return this.f438963r;
    }

    @Override // yr2.c
    public void g() {
        super.g();
        int i16 = 1;
        if (this.f438959n == 1) {
            e10.q qVar = (e10.q) n0.c(e10.q.class);
            bv4.m mVarC = n0.c(l0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (l0.ya((l0) mVarC, null, 1, null)) {
                bv4.m mVarC2 = n0.c(l0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                if (!l0.Ba((l0) mVarC2, null, 1, null)) {
                    i16 = 4;
                }
            } else {
                bv4.m mVarC3 = n0.c(l0.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                i16 = l0.Ba((l0) mVarC3, null, 1, null) ? 3 : 2;
            }
            ((c0) qVar).ga("", i16, 5, this.f438946d, false, null);
        }
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 3;
    }

    @Override // yr2.c
    public void i() {
        String str = (String) this.f438958m.get("weAppUsername");
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int size = l1.I.a().f8960q.size();
        ((c0) ((e10.q) n0.c(e10.q.class))).ma(3, this.f438959n == 1 ? 5 : 3, str2, size, this.f438946d);
    }

    @Override // yr2.c
    public void k(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        di5.l lVar = this.f438964s;
        if (lVar != null) {
            lVar.invoke(view);
        }
    }

    @Override // yr2.c
    public void m(boolean z16) {
        super.m(z16);
        if (z16) {
            String str = (String) this.f438958m.get("weAppUsername");
            if (str == null) {
                str = "";
            }
            String str2 = str;
            int size = l1.I.a().f8960q.size();
            ((c0) ((e10.q) n0.c(e10.q.class))).ma(2, this.f438959n == 1 ? 5 : 3, str2, size, this.f438946d);
        }
    }

    @Override // yr2.c
    public void n(s0 holder, View view, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        di5.l lVar = this.f438964s;
        if (lVar != null) {
            lVar.invoke(view);
        }
    }

    @Override // yr2.c
    public void o() {
        super.o();
        n nVarA = n.f438968c.a();
        nVarA.getClass();
        String forcePushId = this.f438946d;
        kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
        nVarA.f438971b.remove(forcePushId);
        zr2.a.f447209d.e(forcePushId);
    }
}
