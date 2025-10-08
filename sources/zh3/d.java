package zh3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f444867d;

    public d(f fVar) {
        this.f444867d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f444867d;
        fVar.getClass();
        m2.j("MicroMsg.Story.GLThread", "draw", null);
        f0 f0Var = fVar.f444886c;
        if (f0Var != null) {
            f0Var.b();
        }
        um0.g gVar = um0.i.f374260a;
        um0.h hVar = fVar.f444887d;
        gVar.v(hVar.f374256a, hVar.f374257b);
    }
}
