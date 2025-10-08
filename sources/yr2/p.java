package yr2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import as2.l1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import xr2.c0;
import xr2.l0;

/* loaded from: classes7.dex */
public final class p extends c {

    /* renamed from: h */
    public final String f438984h;

    /* renamed from: i */
    public final String f438985i;

    /* renamed from: m */
    public final String f438986m;

    /* renamed from: n */
    public final long f438987n;

    /* renamed from: o */
    public final String f438988o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String forcePushId, String username, String nickname, String wording, long j16, String str) {
        super(forcePushId, 0L, 2, null);
        kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(wording, "wording");
        this.f438984h = username;
        this.f438985i = nickname;
        this.f438986m = wording;
        this.f438987n = j16;
        this.f438988o = str;
    }

    @Override // yr2.c
    public String c() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.fes);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // yr2.c
    public boolean e() {
        return true;
    }

    @Override // yr2.c
    public boolean f() {
        return true;
    }

    @Override // yr2.c
    public void g() {
        int i16;
        super.g();
        String str = this.f438984h;
        e10.q qVar = (e10.q) n0.c(e10.q.class);
        bv4.m mVarC = n0.c(l0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (l0.ya((l0) mVarC, null, 1, null)) {
            bv4.m mVarC2 = n0.c(l0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            i16 = l0.Ba((l0) mVarC2, null, 1, null) ? 1 : 4;
        } else {
            bv4.m mVarC3 = n0.c(l0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            i16 = l0.Ba((l0) mVarC3, null, 1, null) ? 3 : 2;
        }
        ((c0) qVar).ga(str, i16, 1, this.f438946d, false, null);
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    @Override // yr2.c
    public void i() {
        int size = l1.I.a().f8960q.size();
        ((c0) ((e10.q) n0.c(e10.q.class))).ma(3, 1, this.f438984h, size, this.f438946d);
    }

    @Override // yr2.c
    public void k(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        cs2.d dVar = cs2.d.f205722a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dVar.a(context, this, n.f438968c.a().f438970a.size());
    }

    @Override // yr2.c
    public void m(boolean z16) {
        super.m(z16);
        if (z16) {
            int size = l1.I.a().f8960q.size();
            ((c0) ((e10.q) n0.c(e10.q.class))).ma(2, 1, this.f438984h, size, this.f438946d);
        }
    }

    @Override // yr2.c
    public void n(s0 holder, View view, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(view, "view");
        int size = l1.I.a().f8960q.size();
        cs2.d dVar = cs2.d.f205722a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dVar.a(context, this, size);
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
