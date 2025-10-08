package z24;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.d00;
import wq4.e00;
import wq4.go6;
import wq4.n55;
import wq4.tn6;
import wq4.yh6;

/* loaded from: classes7.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public o f441267d;

    /* renamed from: e */
    public u0 f441268e;

    /* renamed from: f */
    public String f441269f;

    /* renamed from: g */
    public int f441270g;

    /* renamed from: h */
    public tn6 f441271h;

    /* renamed from: i */
    public long f441272i;

    /* renamed from: m */
    public int f441273m;

    /* renamed from: n */
    public String f441274n;

    /* renamed from: o */
    public String f441275o;

    /* renamed from: p */
    public go6 f441276p;

    /* renamed from: q */
    public int f441277q = -1;

    /* renamed from: r */
    public yh6 f441278r;

    public a(String str, int i16, String str2, int i17, String str3, String str4) {
        K(str, i16, -1, -1L, str2, i17, str3, str4);
    }

    public final void K(String str, int i16, int i17, long j16, String str2, int i18, String str3, String str4) {
        l lVar = new l();
        lVar.f66574a = new d00();
        lVar.f66575b = new e00();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkvoicetrans";
        lVar.f66577d = 546;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f441267d = lVar.a();
        m2.j("MicroMsg.NetSceneCheckVoiceTrans", "voiceId:%s, totalLen:%d, encodeType: %d, svrMsgId: %s", str, Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16));
        if (i17 >= 0) {
            this.f441271h = d.a(i17, str2, 0L, "");
        }
        if (j16 > 0) {
            this.f441272i = j16;
        }
        this.f441269f = str;
        this.f441270g = i16;
        this.f441273m = i18;
        this.f441274n = str3;
        this.f441275o = str4;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f441268e = u0Var;
        o oVar = this.f441267d;
        d00 d00Var = (d00) oVar.f66620a.f66594a;
        d00Var.f396934d = this.f441269f;
        d00Var.f396935e = this.f441270g;
        d00Var.f396937g = this.f441271h;
        d00Var.f396938h = this.f441272i;
        d00Var.f396939i = this.f441273m;
        d00Var.f396940m = this.f441274n;
        d00Var.f396941n = this.f441275o;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 546;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            e00 e00Var = (e00) this.f441267d.f66621b.f66604a;
            if (e00Var == null) {
                return;
            }
            this.f441276p = e00Var.f397804e;
            this.f441277q = e00Var.f397803d;
            this.f441278r = e00Var.f397805f;
            n55 n55Var = e00Var.f397806g;
        } else {
            m2.j("MicroMsg.NetSceneCheckVoiceTrans", "end checkVoiceTrans, & errType:%d, errCode:%d, voiceId: %s ", Integer.valueOf(i17), Integer.valueOf(i18), this.f441269f);
        }
        this.f441268e.onSceneEnd(i17, i18, str, this);
    }

    public a(String str, int i16, int i17, long j16, String str2, int i18, String str3, String str4) {
        K(str, i16, i17, j16, str2, i18, str3, str4);
    }
}
