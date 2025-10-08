package yr2;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import as2.l1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import dz0.w6;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import s00.x0;
import tw4.u7;
import wq4.b21;
import wq4.hj0;
import xr2.c0;
import xr2.l0;

/* loaded from: classes7.dex */
public final class o extends c implements e10.p {

    /* renamed from: h */
    public final String f438972h;

    /* renamed from: i */
    public final String f438973i;

    /* renamed from: m */
    public final String f438974m;

    /* renamed from: n */
    public final String f438975n;

    /* renamed from: o */
    public final String f438976o;

    /* renamed from: p */
    public final String f438977p;

    /* renamed from: q */
    public final String f438978q;

    /* renamed from: r */
    public final String f438979r;

    /* renamed from: s */
    public final String f438980s;

    /* renamed from: t */
    public final String f438981t;

    /* renamed from: u */
    public final int f438982u;

    /* renamed from: v */
    public final String f438983v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String forcePushId, String avatarUrl, String nickname, String wording, String feedId, String liveId, String nonceId, String str, String str2, String str3, String str4, String str5, String str6, int i16, String str7) {
        super(forcePushId, 0L, 2, null);
        kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
        kotlin.jvm.internal.o.g(avatarUrl, "avatarUrl");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f438972h = nickname;
        this.f438973i = feedId;
        this.f438974m = liveId;
        this.f438975n = nonceId;
        this.f438976o = str;
        this.f438977p = str2;
        this.f438978q = str3;
        this.f438979r = str4;
        this.f438980s = str5;
        this.f438981t = str6;
        this.f438982u = i16;
        this.f438983v = str7;
    }

    @Override // yr2.c
    public String c() throws Resources.NotFoundException {
        String string = a3.f181960a.getResources().getString(R.string.fep);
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
    public void g() throws JSONException {
        int i16;
        super.g();
        String str = this.f438973i;
        JSONObject jSONObject = new JSONObject();
        String str2 = this.f438981t;
        if (str2 != null) {
            jSONObject.put("push_type", str2);
        }
        String str3 = this.f438980s;
        if (str3 != null) {
            jSONObject.put("notice_id", str3);
        }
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
        ((c0) qVar).ga(str, i16, 2, this.f438946d, false, jSONObject.toString());
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }

    @Override // yr2.c
    public void i() {
        int size = l1.I.a().f8960q.size();
        ((c0) ((e10.q) n0.c(e10.q.class))).ma(3, 2, this.f438973i, size, this.f438946d);
    }

    @Override // yr2.c
    public void j() throws JSONException {
        super.j();
        String str = this.f438973i;
        if (str == null || str.length() == 0) {
            return;
        }
        hj0 hj0Var = new hj0();
        hj0Var.set(0, Long.valueOf(v.Y(str)));
        hj0Var.set(1, this.f438979r);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedActionType", 38);
        jSONObject.put("strValue", this.f438980s);
        hj0Var.set(3, jSONObject.toString());
        hj0Var.set(2, this.f438983v);
        String str2 = z.f182616a;
        if (vs4.c.a()) {
            u7.m(a3.f181960a, "\u5f00\u59cb\u76f4\u64adliveinfo\u9884\u52a0\u8f7d");
        }
        bv4.m mVarC = n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0 x0Var = (x0) mVarC;
        long jY = v.Y(this.f438974m);
        xb5.d dVar = xb5.d.f422270e;
        b21 b21Var = new b21();
        b21Var.set(0, Integer.valueOf(this.f438982u));
        b21Var.set(1, 1);
        x0.g9(x0Var, jY, true, null, null, 5, null, null, b21Var, 96, null);
        ((w6) ((f5) n0.c(f5.class))).sg(null, 18054, hj0Var);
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
            ((c0) ((e10.q) n0.c(e10.q.class))).ma(2, 2, this.f438973i, size, this.f438946d);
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
