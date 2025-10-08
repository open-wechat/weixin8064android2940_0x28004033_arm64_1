package yy0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f440379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yz0.f f440380e;

    public b(long j16, yz0.f fVar) {
        this.f440379d = j16;
        this.f440380e = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashSet hashSet = e.f440396a;
        HashSet hashSet2 = e.f440396a;
        m2.j("MicroMsg.AddrBookSyncHelper", "syncAddrBook running:%b setSize:%d call:%d callback:%s", false, Integer.valueOf(hashSet2.size()), Long.valueOf(this.f440379d), this.f440380e);
        hashSet2.add(this.f440380e);
        rz0.p0.j(true);
        ((rd5.t0) rd5.t0.f344539d).p(new d(null));
    }
}
