package y94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f433282d;

    /* renamed from: e */
    public final /* synthetic */ f f433283e;

    public e(f fVar, List list) {
        this.f433283e = fVar;
        this.f433282d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        x94.z0 z0VarS4 = this.f433283e.f421631g.s4();
        int iE = z0VarS4.e();
        m2.j("MicroMsg.TopStory.TopStoryFSVideoAdapter", "callbackToSuccess originSize: %d insertSize %d", Integer.valueOf(iE), Integer.valueOf(this.f433282d.size()));
        List list = this.f433282d;
        synchronized (z0VarS4) {
            if (!x8.L0(list)) {
                ((LinkedList) z0VarS4.b()).addAll(list);
            }
        }
        f fVar = this.f433283e;
        fVar.notifyItemChanged(iE + fVar.x());
    }
}
