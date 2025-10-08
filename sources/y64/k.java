package y64;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q64.b f432437d;

    public k(q64.b bVar) {
        this.f432437d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CdnLogic.markVideoBufferingStatus(this.f432437d.field_mediaId, 0);
    }
}
