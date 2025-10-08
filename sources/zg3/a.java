package zg3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import rg0.j1;
import xg3.a1;
import xg3.b1;

/* loaded from: classes6.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f444698d;

    /* renamed from: e */
    public u0 f444699e;

    /* renamed from: f */
    public final String f444700f;

    /* renamed from: g */
    public final String f444701g;

    public a(String str, int i16, String str2, String str3) {
        l lVar = new l();
        lVar.f66577d = 11665;
        lVar.f66576c = "/cgi-bin/xmmailbroker/mb_createuploadurl";
        this.f444700f = str;
        z7 z7VarA = z7.a(str);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        a1 a1Var = new a1();
        a1Var.f423386d = j1.b().h();
        String str5 = z7VarA.f199965f;
        int iLastIndexOf = str5.lastIndexOf("/");
        a1Var.f423387e = iLastIndexOf >= 0 ? str5.substring(iLastIndexOf + 1) : str5;
        a1Var.f423388f = i16;
        a1Var.f423389g = str2;
        a1Var.f423390h = str3;
        this.f444701g = str2;
        lVar.f66574a = a1Var;
        lVar.f66575b = new b1();
        this.f444698d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f444699e = u0Var;
        return dispatch(sVar, this.f444698d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11665;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i18), str};
        int i19 = uk.b.f373543a;
        m2.j("MicroMsg.Mail.NetSceneCreateUploadUrl", "errType:%s errCode%s errMsg:%s", objArr);
        this.f444699e.onSceneEnd(i17, i18, str, this);
    }
}
