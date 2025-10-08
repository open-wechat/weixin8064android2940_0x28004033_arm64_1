package z24;

import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dw0.t;
import ht.o0;
import jt.c1;
import sn0.g0;
import wq4.ai6;
import wq4.nh5;
import wq4.tn6;
import wq4.yh6;
import wq4.zh6;
import yy0.j1;

/* loaded from: classes7.dex */
public class c extends n1 implements l0 {

    /* renamed from: d */
    public String f441284d;

    /* renamed from: e */
    public tn6 f441285e;

    /* renamed from: f */
    public yh6 f441286f;

    /* renamed from: g */
    public String f441287g;

    /* renamed from: h */
    public int f441288h;

    /* renamed from: i */
    public String f441289i;

    /* renamed from: m */
    public String f441290m;

    /* renamed from: n */
    public long f441291n;

    /* renamed from: o */
    public String f441292o;

    /* renamed from: p */
    public o f441293p;

    /* renamed from: q */
    public u0 f441294q;

    public c(c cVar) {
        this.f441284d = cVar.f441284d;
        this.f441285e = cVar.f441285e;
        this.f441286f = cVar.f441286f;
        this.f441287g = cVar.f441287g;
        this.f441288h = cVar.f441288h;
        this.f441289i = cVar.f441289i;
        this.f441290m = cVar.f441290m;
        K();
    }

    public final void K() {
        l lVar = new l();
        lVar.f66574a = new zh6();
        lVar.f66575b = new ai6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadvoicefortrans";
        lVar.f66577d = 547;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f441293p = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f441294q = u0Var;
        if (!((x8.K0(this.f441287g) || x8.K0(this.f441284d) || this.f441286f == null || this.f441285e == null) ? false : true)) {
            m2.e("MicroMsg.NetSceneUploadVoiceForTrans", "doScene: Value not Valid, so, do nothing.", null);
            return -1;
        }
        zh6 zh6Var = (zh6) this.f441293p.f66620a.f66594a;
        zh6Var.f416022d = this.f441284d;
        zh6Var.f416023e = this.f441285e;
        yh6 yh6Var = this.f441286f;
        zh6Var.f416024f = yh6Var;
        String str = this.f441287g;
        int i16 = yh6Var.f415204e;
        int i17 = yh6Var.f415205f;
        nh5 nh5Var = new nh5();
        t tVarD = ((o0) ((c1) n0.c(c1.class))).fa(g0.S1(this.f441292o, this.f441291n), str).d(i16, i17);
        if (tVarD != null) {
            nh5Var = j1.a(tVarD.f216719a);
        }
        zh6Var.f416025g = nh5Var;
        zh6Var.f416026h = this.f441288h;
        zh6Var.f416027i = this.f441289i;
        zh6Var.f416028m = this.f441290m;
        return dispatch(sVar, this.f441293p, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 547;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        yh6 yh6Var = this.f441286f;
        if (yh6Var != null) {
            int i19 = yh6Var.f415205f;
        }
        if (i17 == 0 && i18 == 0) {
            this.f441286f = ((ai6) this.f441293p.f66621b.f66604a).f394828d;
        }
        this.f441294q.onSceneEnd(i17, i18, str, this);
        yh6 yh6Var2 = this.f441286f;
        if (yh6Var2 == null || yh6Var2.f415205f <= 0) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(yh6Var2 != null);
            m2.j("MicroMsg.NetSceneUploadVoiceForTrans", "succeeed finish: %B", objArr);
        }
    }

    public c(String str, yh6 yh6Var, int i16, String str2, int i17, String str3, String str4, long j16, String str5) {
        nh5.a.g(null, str2 != null);
        this.f441284d = str;
        this.f441286f = yh6Var;
        this.f441285e = d.a(i16, str2, j16, str5);
        this.f441287g = str2;
        this.f441288h = i17;
        this.f441289i = str3;
        this.f441290m = str4;
        this.f441291n = j16;
        this.f441292o = str5;
        K();
    }
}
