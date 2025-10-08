package yr2;

import android.graphics.drawable.Drawable;
import android.view.View;
import as2.l1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import e10.s;
import java.util.HashMap;

/* loaded from: classes7.dex */
public abstract class c implements c75.c {

    /* renamed from: g */
    public static final HashMap f438945g = new HashMap();

    /* renamed from: d */
    public final String f438946d;

    /* renamed from: e */
    public final long f438947e;

    /* renamed from: f */
    public final Runnable f438948f;

    public c(String id6, long j16) {
        String str;
        kotlin.jvm.internal.o.g(id6, "id");
        this.f438946d = id6;
        this.f438947e = j16;
        this.f438948f = new b(this);
        HashMap map = f438945g;
        a aVar = (a) map.get(id6);
        boolean z16 = aVar != null ? aVar.f438943c : false;
        a aVar2 = (a) map.get(id6);
        if (aVar2 == null || (str = aVar2.f438942b) == null) {
            str = id6 + "-removeSelf";
        }
        map.put(id6, new a(id6, str, z16));
    }

    public int a() {
        return ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).f8934g ? a3.a(R.color.r_) : a3.a(R.color.r7);
    }

    public Drawable b() {
        return fv4.a.e(a3.f181964e, R.raw.wechat_icon, 0.0f);
    }

    public String c() {
        String string = a3.f181960a.getString(R.string.feh);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final boolean d() {
        a aVar = (a) f438945g.get(this.f438946d);
        if (aVar != null) {
            return aVar.f438943c;
        }
        return false;
    }

    public abstract boolean e();

    public abstract boolean f();

    public void g() {
        m2.j("MicroMsg.ForceNotifyMsgItem", "id=" + this.f438946d + " onAddToList", null);
    }

    public void i() {
    }

    public void j() {
        if (d()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("id=");
        String str = this.f438946d;
        sb6.append(str);
        sb6.append(" onExpose");
        m2.j("MicroMsg.ForceNotifyMsgItem", sb6.toString(), null);
        String strQ = q();
        a aVar = (a) f438945g.get(str);
        if (aVar != null) {
            aVar.f438943c = true;
        }
        ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).n(strQ);
        long j16 = this.f438947e;
        if (j16 != 0) {
            ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).k(this.f438948f, j16, strQ);
        }
    }

    public abstract void k(View view);

    public void m(boolean z16) {
        if (d()) {
            StringBuilder sb6 = new StringBuilder("id=");
            String str = this.f438946d;
            sb6.append(str);
            sb6.append(" onHide");
            m2.j("MicroMsg.ForceNotifyMsgItem", sb6.toString(), null);
            a aVar = (a) f438945g.get(str);
            if (aVar != null) {
                aVar.f438943c = false;
            }
            ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).n(q());
        }
    }

    public abstract void n(s0 s0Var, View view, int i16);

    public void o() {
        StringBuilder sb6 = new StringBuilder("id=");
        String str = this.f438946d;
        sb6.append(str);
        sb6.append(" onRemoveFromList");
        m2.j("MicroMsg.ForceNotifyMsgItem", sb6.toString(), null);
        a aVar = (a) f438945g.get(str);
        if (aVar != null) {
            aVar.f438943c = false;
        }
        ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).n(q());
    }

    public void p() {
        m2.j("MicroMsg.ForceNotifyMsgItem", "id=" + this.f438946d + " onUpdateInList", null);
        String strQ = q();
        ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).n(strQ);
        if (d()) {
            ((l1) ((d10.k) ((s) n0.c(s.class))).aa()).k(this.f438948f, this.f438947e, strQ);
        }
    }

    public final String q() {
        String str;
        a aVar = (a) f438945g.get(this.f438946d);
        return (aVar == null || (str = aVar.f438942b) == null) ? "" : str;
    }

    public /* synthetic */ c(String str, long j16, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? 0L : j16);
    }
}
