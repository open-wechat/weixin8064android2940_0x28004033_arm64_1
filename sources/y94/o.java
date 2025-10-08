package y94;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class o implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f433319d;

    public o(z zVar) {
        this.f433319d = zVar;
    }

    @Override // oq3.e
    public void a(int i16) {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onSeekTo %d", Integer.valueOf(i16));
        z zVar = this.f433319d;
        zVar.f(i16);
        zVar.G.B();
        oh4.a.a(22);
    }

    @Override // oq3.e
    public void b() {
        m2.j("MicroMsg.TopStory.TopStoryFSVideoContainer", "onSeekPre", null);
        this.f433319d.G.C();
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
