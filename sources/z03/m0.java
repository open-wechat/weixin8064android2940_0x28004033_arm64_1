package z03;

import com.tencent.mm.autogen.events.LocationServerEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e8;
import com.tencent.mm.storage.i8;
import dl.gj;
import java.util.HashSet;
import java.util.Set;
import nt0.g9;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class m0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f440969d;

    public m0() {
        super(0);
        this.f440969d = false;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        int iT;
        int iT2;
        LocationServerEvent locationServerEvent = (LocationServerEvent) iEvent;
        if (!(locationServerEvent instanceof LocationServerEvent)) {
            return false;
        }
        m2.j("LocationServerListener", "e.data.eventType : " + locationServerEvent.f51828g.f212803a, null);
        int i16 = locationServerEvent.f51828g.f212803a;
        if (i16 == 0) {
            x03.s sVarDa = x03.j0.da();
            String str = locationServerEvent.f51828g.f212804b;
            sVarDa.getClass();
            sVarDa.f419268a = new HashSet();
            this.f440969d = true;
        } else if (i16 == 1) {
            x03.s sVarDa2 = x03.j0.da();
            i8 i8Var = locationServerEvent.f51828g.f212805c;
            sVarDa2.getClass();
            String[] strArr = new String[2];
            String strJ = i8Var.j();
            if (x8.K0(strJ)) {
                strArr[0] = "";
                strArr[1] = "";
            } else {
                boolean z16 = i8Var.J0() == 0;
                if (d3.E4(i8Var.V0()) && z16 && (iT2 = g9.t(strJ)) != -1) {
                    strJ = strJ.substring(iT2 + 1).trim();
                }
                e8 e8VarS7 = ((u1) ((i3) j1.s(i3.class))).Ka().S7(strJ);
                if (e8VarS7.b()) {
                    String str2 = e8VarS7.f183344e;
                    String str3 = e8VarS7.f183345f;
                    strArr[0] = str2;
                    strArr[1] = str3;
                } else {
                    strArr[0] = e8VarS7.f183344e;
                    strArr[1] = "";
                }
                if (x8.K0(strArr[0]) && x8.K0(strArr[1])) {
                    m2.j("MicroMsg.LocationServer", "pull from sever", null);
                    int iHashCode = i8Var.X1().hashCode();
                    Set set = sVarDa2.f419268a;
                    if (set != null) {
                        if (!((HashSet) set).contains(Integer.valueOf(iHashCode))) {
                            String strJ2 = i8Var.j();
                            boolean z17 = i8Var.J0() == 0;
                            if (d3.E4(i8Var.V0()) && z17 && (iT = g9.t(strJ2)) != -1) {
                                strJ2 = strJ2.substring(iT + 1).trim();
                            }
                            e8 e8VarD = e8.d(strJ2);
                            ((HashSet) sVarDa2.f419268a).add(Integer.valueOf(iHashCode));
                            o20.h hVar = new o20.h(e8VarD.f183341b, e8VarD.f183342c);
                            hVar.f316080f = i8Var;
                            ((ru0.g) ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa()).b(hVar, sVarDa2.f419269b);
                        }
                    }
                }
            }
            gj gjVar = locationServerEvent.f51829h;
            gjVar.f212930a = strArr[0];
            gjVar.f212931b = strArr[1];
        } else if (i16 == 2 && this.f440969d) {
            x03.s sVarDa3 = x03.j0.da();
            Set set2 = sVarDa3.f419268a;
            if (set2 != null) {
                ((HashSet) set2).clear();
            }
            ((ru0.g) ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa()).c(sVarDa3.f419269b);
        }
        return true;
    }
}
