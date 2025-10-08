package zh3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f444875d;

    public e(f fVar) {
        this.f444875d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f444875d;
        fVar.getClass();
        m2.j("MicroMsg.Story.GLThread", "destoryGL", null);
        um0.i.f374260a.s(fVar.f444887d);
        fVar.f444888e.quit();
        fVar.f444886c.c();
    }
}
