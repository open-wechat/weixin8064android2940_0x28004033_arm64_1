package y64;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class t implements s64.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f432452a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f432453b;

    public t(v vVar, di5.a aVar) {
        this.f432452a = vVar;
        this.f432453b = aVar;
    }

    @Override // s64.y
    public void b(int i16, dm.n nVar, dm.g gVar) {
        b74.r rVar;
        v vVar = this.f432452a;
        m2.j(vVar.f432459b, "stopCdnDownload()#onStop(), real cancel download task " + vVar.w() + ' ' + i16, null);
        q64.b bVar = nVar instanceof q64.b ? (q64.b) nVar : null;
        if (bVar != null && (rVar = vVar.f432471n) != null) {
            b74.r.a(rVar, new b74.h(bVar.U1, nVar, gVar, SystemClock.uptimeMillis()), null, 2, null);
        }
        this.f432453b.invoke();
    }
}
