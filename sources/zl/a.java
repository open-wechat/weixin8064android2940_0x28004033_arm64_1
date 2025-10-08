package zl;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.network.h2;

/* loaded from: classes8.dex */
public class a implements CronetLogic.CronetTaskCallback {

    /* renamed from: a */
    public final /* synthetic */ h2 f446002a;

    /* renamed from: b */
    public final /* synthetic */ b f446003b;

    /* renamed from: c */
    public final /* synthetic */ String f446004c;

    public a(h2 h2Var, b bVar, String str) {
        this.f446002a = h2Var;
        this.f446003b = bVar;
        this.f446004c = str;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveChunkedData(CronetLogic.ChunkedData chunkedData, long j16) {
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public int onCronetReceiveHeader(CronetLogic.ResponseHeader responseHeader, int i16, String str) {
        return 0;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onCronetReceiveUploadProgress(long j16, long j17) {
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[SYNTHETIC] */
    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCronetTaskCompleted(java.lang.String r19, com.tencent.mars.cdn.CronetLogic.CronetTaskResult r20, java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zl.a.onCronetTaskCompleted(java.lang.String, com.tencent.mars.cdn.CronetLogic$CronetTaskResult, java.lang.String):void");
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskCallback
    public void onDownloadProgressChanged(String str, CronetLogic.CronetDownloadProgress cronetDownloadProgress) {
    }
}
