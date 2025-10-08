package y71;

import android.media.AudioRecord;

/* loaded from: classes14.dex */
public class d extends a {

    /* renamed from: e, reason: collision with root package name */
    public al.d f432694e;

    /* renamed from: f, reason: collision with root package name */
    public g f432695f;

    /* renamed from: g, reason: collision with root package name */
    public long f432696g;

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f432697h = new b(this);

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public x71.c c(y71.g r18) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y71.d.c(y71.g):x71.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public x71.c d() {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y71.d.d():x71.c");
    }

    public synchronized void release() {
        this.f432695f = null;
        al.d dVar = this.f432694e;
        if (dVar != null) {
            synchronized (dVar) {
                al.g gVar = dVar.f4108a;
                synchronized (gVar) {
                    AudioRecord audioRecord = gVar.f4121a;
                    if (audioRecord != null) {
                        audioRecord.setRecordPositionUpdateListener(null);
                        gVar.f4121a.release();
                        gVar.f4121a = null;
                    }
                }
            }
            this.f432694e = null;
        }
    }
}
