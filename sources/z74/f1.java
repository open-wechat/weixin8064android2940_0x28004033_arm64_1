package z74;

import android.os.Looper;
import b94.e2;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import dl.ik;
import f74.u4;
import f74.v4;
import gf5.hc0;
import gf5.jc0;
import gf5.kb0;
import java.util.Iterator;
import vj.ja;
import vj.ka;

/* loaded from: classes9.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f442453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f442454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f442455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jc0 f442456g;

    public f1(g1 g1Var, hc0 hc0Var, int i16, int i17, jc0 jc0Var) {
        this.f442453d = g1Var;
        this.f442454e = i16;
        this.f442455f = i17;
        this.f442456g = jc0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e2 e2VarJ0;
        b0 b0Var;
        e2 e2VarJ02;
        i1 i1Var = this.f442453d.f442461e;
        b0 b0Var2 = i1Var.f442471d;
        a84.c cVarO0 = b0Var2 != null ? b0Var2.o0() : null;
        int i16 = this.f442455f;
        if (cVarO0 != null) {
            int i17 = i1Var.f442476i;
            int i18 = this.f442454e;
            if (i18 != i17) {
                ja jaVar = ka.f383150e;
                if ((i18 == 2 || (i17 == 3 && i18 == 1)) && (b0Var = i1Var.f442471d) != null && (e2VarJ02 = b0Var.j0()) != null) {
                    o74.r.f317237d.getClass();
                    o74.i.f317223a.b(e2VarJ02);
                }
                i1Var.f442476i = i18;
            }
            if (i16 != i1Var.f442477m) {
                Iterator it = i1Var.f442473f.iterator();
                while (it.hasNext()) {
                    ((t) it.next()).x(cVarO0, i16);
                }
                int i19 = v4.i(i16);
                if (i19 >= 0) {
                    kb0 tingItem = cVarO0.i();
                    long jG = cVarO0.g();
                    kotlin.jvm.internal.o.g(tingItem, "tingItem");
                    MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
                    ik ikVar = musicPlayerEvent.f51857g;
                    ikVar.f213155a = i19;
                    if (i19 == 2) {
                        boolean z16 = i1.f442470r;
                        i1.f442470r = false;
                        ikVar.f213162h = z16;
                        jc0 jc0Var = this.f442456g;
                        ikVar.f213161g = jc0Var != null ? jc0Var.f241299e : 0;
                    }
                    ikVar.f213156b = v4.j(tingItem);
                    if (u4.h(tingItem)) {
                        ikVar.f213163i = tingItem.d().m().getAppId();
                        ikVar.f213156b.f272607d = 11;
                    }
                    ikVar.f213159e = "";
                    ikVar.f213158d = jG;
                    musicPlayerEvent.b(Looper.getMainLooper());
                }
                i1Var.f442477m = i16;
            }
        }
        b0 b0Var3 = i1Var.f442471d;
        if (b0Var3 == null || (e2VarJ0 = b0Var3.j0()) == null) {
            return;
        }
        if (i16 == 3) {
            o74.r.f317237d.getClass();
            o74.i.f317223a.e(e2VarJ0, true);
        } else if (i16 == 4 || i16 == 5 || i16 == 6 || i16 == 11 || i16 == 12) {
            o74.r.f317237d.getClass();
            o74.i.f317223a.e(e2VarJ0, true);
        }
    }
}
