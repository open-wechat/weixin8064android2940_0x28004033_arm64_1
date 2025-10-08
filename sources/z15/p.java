package z15;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.gallery.n0;
import nt0.n8;

/* loaded from: classes3.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f441115d;

    public p(q qVar) {
        this.f441115d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f441115d;
        long j16 = qVar.f441116d;
        qVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MediaGallery.MsgRangeList", "isBizChat = " + n0.C, null);
        boolean z16 = n0.C;
        String str = qVar.f441117e;
        qVar.f441123n = z16 ? n8.b().k().k(str, n0.B) : ((k8) n8.b().v()).s4(str);
        m2.j("MediaGallery.MsgRangeList", "<init>, totalCount = " + qVar.f441123n, null);
        m2.j("MediaGallery.MsgRangeList", "totalCount spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        qVar.f441124o = n0.C ? n8.b().k().l(qVar.f441117e, n0.B, j16) : ((k8) n8.b().v()).t4(str, j16);
        m2.j("MediaGallery.MsgRangeList", "min spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
        if (System.currentTimeMillis() - jCurrentTimeMillis2 > 1000) {
            m2.s("MediaGallery.MsgRangeList", "explain : %s", ((k8) n8.b().v()).d1(str, j16));
        }
        qVar.f441125p = qVar.f441124o;
        k kVar = k.f441108f;
        qVar.getClass();
        qVar.f441118f = kVar;
        StringBuilder sb6 = new StringBuilder("try get data, currentMsgId: ");
        long j17 = qVar.f441116d;
        sb6.append(j17);
        sb6.append(" state:");
        sb6.append(qVar.f441118f);
        m2.j("MediaGallery.MsgRangeList", sb6.toString(), null);
        if (qVar.f441118f == kVar) {
            m2.j("MediaGallery.MsgRangeList", "data prepared", null);
            qVar.f441128s.postDelayed(new o(qVar), 0L);
        }
        if (qVar.f441118f == k.f441107e) {
            m2.j("MediaGallery.MsgRangeList", "is fetching, return currentMsgId " + j17, null);
        }
    }
}
