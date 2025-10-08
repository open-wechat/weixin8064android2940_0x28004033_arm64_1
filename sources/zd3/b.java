package zd3;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import vn.w0;
import wq4.vy;
import wq4.wy;
import wq4.xy;

/* loaded from: classes7.dex */
public final class b extends i {
    public b(String str, Integer num, String str2, String str3, Integer num2, Integer num3) {
        vy vyVar = new vy();
        xy xyVar = new xy();
        wy wyVar = new wy();
        wyVar.set(0, str == null ? "" : str);
        wyVar.set(1, Integer.valueOf(num != null ? num.intValue() : 0));
        wyVar.set(2, str2 == null ? "" : str2);
        wyVar.set(3, w0.n());
        wyVar.set(4, 1);
        wyVar.set(5, str3 != null ? str3 : "");
        wyVar.set(6, Integer.valueOf(num2 != null ? num2.intValue() : 1));
        wyVar.set(7, Integer.valueOf(num3 != null ? num3.intValue() : 4));
        vyVar.set(1, wyVar);
        StringBuilder sb6 = new StringBuilder("[param] sessionId: ");
        sb6.append(str);
        sb6.append(", palmCaptureMode: ");
        sb6.append(num);
        sb6.append(", sdkVersion: ");
        sb6.append(str2);
        sb6.append(", phoneUuid: ");
        wy wyVar2 = (wy) vyVar.getCustom(1);
        sb6.append(wyVar2 != null ? wyVar2.getString(3) : null);
        sb6.append(", appVersion: ");
        sb6.append(str3);
        sb6.append(", palmSideLimit: ");
        sb6.append(num2);
        sb6.append(", languageType:");
        sb6.append(num3);
        m2.j("MicroMsg.CgiOpenPalmServiceAuth", sb6.toString(), null);
        l lVar = new l();
        lVar.f66574a = vyVar;
        lVar.f66575b = xyVar;
        lVar.f66576c = "/cgi-bin/mmpay-bin/industry/checkonlineopenpalmserviceauth";
        lVar.f66577d = 5090;
        lVar.f66588o = 2;
        k(lVar.a());
    }
}
