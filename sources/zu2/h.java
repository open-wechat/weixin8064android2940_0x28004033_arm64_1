package zu2;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class h implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final h f447571d = new h();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        m2.j("MicroMsg.GameResourceDownloadReporter", "report, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        return 0;
    }
}
