package ye1;

import wm4.k4;

/* loaded from: classes13.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f435080d;

    /* renamed from: e */
    public final /* synthetic */ float f435081e;

    /* renamed from: f */
    public final /* synthetic */ x f435082f;

    public s(x xVar, String str, float f16) {
        this.f435082f = xVar;
        this.f435080d = str;
        this.f435081e = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f435082f;
        if (xVar.f435092c) {
            lc0.y yVar = xVar.f435091b;
            float f16 = this.f435081e;
            String str = this.f435080d;
            ((k4) yVar).g(str, f16);
            xVar.f435097h = str;
        }
    }
}
