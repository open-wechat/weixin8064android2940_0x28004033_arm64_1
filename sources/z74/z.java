package z74;

import b94.e2;
import b94.k2;
import b94.l3;
import b94.n3;
import b94.t2;
import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import gf5.ya0;
import pa0.m4;
import urgen.ur_0025.UR_2C0D;
import urgen.ur_0025.UR_5769;
import urgen.ur_0025.UR_C8FE;
import vj.i9;
import vj.k9;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f442563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var) {
        super(0);
        this.f442563d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ((m4) ((k9) bv4.n0.c(k9.class))).getClass();
        mf1.h hVar = (mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa();
        boolean zK = hVar.k();
        boolean zI = hVar.i();
        m2.j("MicroMsg.TingUtilService", "isHeadsetOn isHeadsetPlugged:" + zK + " isBluetoothOn:" + zI, null);
        ya0 ya0Var = zK ? ya0.TingAudioSessionRoute_Headphones : zI ? ya0.TingAudioSessionRoute_Bluetooth : ya0.TingAudioSessionRoute_Default;
        l3 l3VarIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (l3VarIa != null) {
            UR_5769.UR_0F3E(((n3) l3VarIa).getCppPointer(), ya0Var.f246355d);
        }
        b0 b0Var = this.f442563d;
        String strR0 = b0Var.r0();
        kotlin.jvm.internal.o.f(strR0, "<get-playerId>(...)");
        t2 t2Var = b0Var.f442418e;
        if (t2Var == null) {
            t2Var = b0Var.f442417d == g74.a.f236590g ? t2.f13507i : t2.f13505g;
        }
        e2 e2Var = (e2) UR_2C0D.UR_21C5(strR0, t2Var.f13511d);
        if (e2Var == null) {
            return null;
        }
        k2 k2Var = (k2) e2Var;
        UR_C8FE.UR_860D(k2Var.getCppPointer(), b0Var.f442419f);
        UR_C8FE.UR_578E(k2Var.getCppPointer(), b0Var.f442420g);
        UR_C8FE.UR_4F23(k2Var.getCppPointer(), (j) ((oh5.n) b0Var.f442422i).getValue());
        b84.b.f13067a.a();
        return e2Var;
    }
}
