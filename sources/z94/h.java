package z94;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f442925d;

    public h(i iVar) {
        this.f442925d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.TopStory.TopStoryListVideoAdapter", "show education pop window", null);
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(this.f442925d.f442929f.f421631g.B().getString(R.string.k1f));
        r1Var.a(true);
        r1Var.m(R.string.f46426vj);
        r1Var.l(new g(this));
        r1Var.e(new f(this));
        r1Var.o();
    }
}
