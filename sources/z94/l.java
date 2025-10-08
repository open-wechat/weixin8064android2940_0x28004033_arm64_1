package z94;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class l implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f442939d;

    public l(z zVar) {
        this.f442939d = zVar;
    }

    @Override // oq3.e
    public void a(int i16) {
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onSeekTo %d", Integer.valueOf(i16));
        z zVar = this.f442939d;
        zVar.f(i16);
        c0 c0Var = zVar.G;
        e4 e4Var = c0Var.F;
        if (e4Var != null) {
            e4Var.d();
            c0Var.F.c(2000L, 2000L);
        }
        oh4.a.a(22);
    }

    @Override // oq3.e
    public void b() {
        m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "onSeekPre", null);
        e4 e4Var = this.f442939d.G.F;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
