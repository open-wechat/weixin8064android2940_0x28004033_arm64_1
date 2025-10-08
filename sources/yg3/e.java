package yg3;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.vfs.w6;
import nt0.g9;
import r53.i3;
import rg0.j1;
import ug3.s;
import vr.e2;
import xg3.k0;
import xg3.t;

/* loaded from: classes7.dex */
public class e implements e2 {
    public static void b() {
        g9.k("qqmail");
        ((u1) ((i3) j1.s(i3.class))).ga().k("qqmail");
        k0 k0VarAa = ((s) ((t) n0.c(t.class))).aa();
        k0VarAa.getClass();
        w6.f("wcf://mailapp/");
        k0VarAa.f();
    }

    @Override // vr.e2
    public void Qf(int i16) {
        if ((i16 & 1) != 0) {
            b();
        }
    }
}
