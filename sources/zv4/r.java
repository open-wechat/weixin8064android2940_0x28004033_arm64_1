package zv4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.v0;
import tw4.u7;

/* loaded from: classes8.dex */
public class r implements wv4.i {
    public r(t tVar) {
    }

    @Override // wv4.i
    public void a(int i16, int i17, String str, String str2, int i18) {
        m2.j("MicroMsg.UDRLogic", "specifiedCheckResource fail projectId:%s,name:%s,errNo:%d,errCode:%d", str, str2, Integer.valueOf(i16), Integer.valueOf(i17));
        if (str2 == null) {
            str2 = "";
        }
        if (((v0) ((c0) n0.c(c0.class))).ga(str) != null) {
            ((v0) ((c0) n0.c(c0.class))).ga(str).haveSpecifiedResource(str, str2, i18, i16, i17);
        }
        if (!v9.f182561c) {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        u7.m(a3.f181960a, str2 + " update debugpkg fail errNo:" + i16 + " errCode:" + i17);
    }

    @Override // wv4.i
    public void c(String str, String str2, int i16) {
        m2.j("MicroMsg.UDRLogic", "specifiedCheckResource success projectId:%s,name:%s,version:%d", str, str2, Integer.valueOf(i16));
        if (((v0) ((c0) n0.c(c0.class))).ga(str) == null) {
            if (!v9.f182561c) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                return;
            }
            u7.m(a3.f181960a, str2 + " update debugpkg fail projectId:" + str + " not exist");
            return;
        }
        wv4.h hVarGa = ((v0) ((c0) n0.c(c0.class))).ga(str);
        y20.k kVar = y20.k.f428762d;
        hVarGa.haveSpecifiedResource(str, str2, i16, 0, 0);
        if (!v9.f182561c) {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            return;
        }
        u7.m(a3.f181960a, str2 + " has debugpkg version:" + i16);
    }
}
