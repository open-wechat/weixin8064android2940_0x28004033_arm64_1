package zd2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import dz0.pa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fe1;
import wq4.hh1;
import wq4.l00;

/* loaded from: classes3.dex */
public final class l0 extends e {

    /* renamed from: s, reason: collision with root package name */
    public static final h0 f443893s = new h0(null);

    /* renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f443894f;

    /* renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.q2 f443895g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f443896h;

    /* renamed from: i, reason: collision with root package name */
    public final LiveMutableData f443897i;

    /* renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.g0 f443898m;

    /* renamed from: n, reason: collision with root package name */
    public final LiveMutableData f443899n;

    /* renamed from: o, reason: collision with root package name */
    public final androidx.lifecycle.g0 f443900o;

    /* renamed from: p, reason: collision with root package name */
    public final LiveMutableData f443901p;

    /* renamed from: q, reason: collision with root package name */
    public i0 f443902q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f443903r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443894f = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c).plus(new kotlinx.coroutines.w0("cheer_animation_preload")));
        this.f443896h = new ArrayList();
        LiveMutableData liveMutableData = new LiveMutableData();
        this.f443897i = liveMutableData;
        this.f443898m = liveMutableData;
        LiveMutableData liveMutableData2 = new LiveMutableData();
        this.f443899n = liveMutableData2;
        this.f443900o = liveMutableData2;
        this.f443901p = new LiveMutableData();
    }

    public final String A3(l00 l00Var) {
        if (l00Var != null) {
            String string = l00Var.getString(0);
            if (!(string == null || string.length() == 0)) {
                pa paVar = (pa) bv4.n0.c(pa.class);
                String strA = com.tencent.mm.sdk.platformtools.z2.a(l00Var.getString(0));
                kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
                return ((dz0.d2) paVar).Fa("ec_cheer_animation_dir", strA);
            }
        }
        return "";
    }

    public final void B3(i0 originCheerInfo, LinkedList linkedList) {
        String string;
        kotlin.jvm.internal.o.g(originCheerInfo, "originCheerInfo");
        this.f443902q = originCheerInfo;
        StringBuilder sb6 = new StringBuilder("updateCheerAnimationInfo: ");
        if (linkedList != null) {
            StringBuilder sb7 = new StringBuilder("[ ");
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb7.append(f443893s.b((hh1) it.next()));
            }
            sb7.append(" ]");
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        } else {
            string = null;
        }
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("LiveCheerAnimationSlice", sb6.toString(), null);
        if (linkedList != null) {
            ArrayList arrayList = this.f443896h;
            arrayList.clear();
            arrayList.addAll(linkedList);
            boolean z16 = false;
            hh1 hh1Var = (hh1) ph5.n0.Y(linkedList, 0);
            kotlinx.coroutines.q2 q2Var = this.f443895g;
            if (q2Var != null && q2Var.a()) {
                z16 = true;
            }
            if (z16 || hh1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveCheerAnimationSlice", "checkPreload is doing, return", null);
            } else {
                this.f443895g = kotlinx.coroutines.l.d(this.f443894f, kotlinx.coroutines.p1.f293216c, null, new k0(hh1Var, this, null), 2, null);
            }
        }
    }

    public final void C3(fe1 fe1Var) {
        String str;
        Object next;
        StringBuilder sb6 = new StringBuilder("updateCheerSwitch isPluginActive: ");
        sb6.append(this.f443903r);
        sb6.append(" info: ");
        if (fe1Var != null) {
            str = "can_display: " + fe1Var.getBoolean(0) + " resource_id: " + fe1Var.getLong(1) + " speed: " + fe1Var.getDouble(2);
        } else {
            str = null;
        }
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("LiveCheerAnimationSlice", sb6.toString(), null);
        if (this.f443903r && fe1Var != null) {
            Iterator it = this.f443896h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((hh1) next).getLong(6) == fe1Var.getLong(1)) {
                        break;
                    }
                }
            }
            hh1 hh1Var = (hh1) next;
            this.f443897i.postValue(hh1Var != null ? new j0(hh1Var, fe1Var.getBoolean(0), fe1Var.getDouble(2), fe1Var.getLong(3)) : null);
        }
    }
}
