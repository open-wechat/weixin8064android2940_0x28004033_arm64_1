package yw3;

import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import pw3.x0;
import wq4.q84;

/* loaded from: classes4.dex */
public class h extends i {
    @Override // yw3.f
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImage");
        SnsMethodCalculate.markEndTimeMs("getMediaType", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImage");
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01cc  */
    @Override // yw3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yw3.h.q():boolean");
    }

    public final boolean u(a aVar, q84 q84Var, String str, float f16) {
        SnsMethodCalculate.markStartTimeMs("createUserAlbum", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImage");
        String strG0 = x0.g0(q84Var);
        if (w6.k(aVar.d() + strG0)) {
            SnsMethodCalculate.markEndTimeMs("createUserAlbum", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImage");
            return true;
        }
        boolean zV1 = h2.v1(aVar.d(), str, strG0, f16);
        SnsMethodCalculate.markEndTimeMs("createUserAlbum", "com.tencent.mm.plugin.sns.model.download.SnsDownloadImage");
        return zV1;
    }
}
