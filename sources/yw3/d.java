package yw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public class d implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ dm.i f440124d;

    /* renamed from: e */
    public final /* synthetic */ long f440125e;

    /* renamed from: f */
    public final /* synthetic */ f f440126f;

    public d(f fVar, dm.i iVar, long j16) {
        this.f440126f = fVar;
        this.f440124d = iVar;
        this.f440125e = j16;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        SnsMethodCalculate.markStartTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase$1");
        SnsMethodCalculate.markEndTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase$1");
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0503 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r31, int r32, dm.f r33, dm.g r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yw3.d.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase$1");
        byte[] bArr2 = new byte[0];
        SnsMethodCalculate.markEndTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.download.SnsCdnDownloadBase$1");
        return bArr2;
    }
}
