package zu2;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class e implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f447562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f447563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f447564f;

    public e(m mVar, h0 h0Var, long j16) {
        this.f447562d = mVar;
        this.f447563e = h0Var;
        this.f447564f = j16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        m2.j("MicroMsg.GameResourceDownloadManager", "gamelog.download, downloadGameRes , tryDownload, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != 0 || i17 != 0) {
            return 0;
        }
        ((t0) t0.f344539d).h(new d(this.f447562d, this.f447563e, oVar, this.f447564f), "GameResourceDownloadRequest_callback");
        return 0;
    }
}
