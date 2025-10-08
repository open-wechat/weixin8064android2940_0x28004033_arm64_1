package yc4;

import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class r implements Runnable {
    public r(s sVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        i2 i2VarFa = v.fa();
        if (i2VarFa.f166597x.f14646b) {
            m2.j("MicroMsg.Voip.VoipService", "no allow to show main ui", null);
            i2VarFa.G();
            return;
        }
        md4.a aVar = i2VarFa.f166587n;
        if (aVar == null) {
            m2.j("MicroMsg.Voip.VoipService", "do not need voip resume", null);
            return;
        }
        m2.j("MicroMsg.Voip.VoipService", "on voip resume", null);
        String str = aVar.f304360c;
        boolean z16 = aVar.f304358a;
        boolean z17 = aVar.f304359b;
        long j16 = aVar.f304361d;
        i2VarFa.G();
        i2VarFa.M(a3.f181960a, str, j16, z16, z17, true);
    }
}
