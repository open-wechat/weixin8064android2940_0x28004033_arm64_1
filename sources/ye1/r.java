package ye1;

import wm4.k4;

/* loaded from: classes13.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ff.q f435076d;

    /* renamed from: e */
    public final /* synthetic */ int f435077e;

    /* renamed from: f */
    public final /* synthetic */ float f435078f;

    /* renamed from: g */
    public final /* synthetic */ x f435079g;

    public r(x xVar, ff.q qVar, int i16, float f16) {
        this.f435079g = xVar;
        this.f435076d = qVar;
        this.f435077e = i16;
        this.f435078f = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f435079g;
        if (xVar.f435092c) {
            int iOrdinal = this.f435076d.ordinal();
            float f16 = this.f435078f;
            int i16 = this.f435077e;
            if (iOrdinal == 0) {
                ((k4) xVar.f435091b).E(3, i16);
                xVar.f435093d = f16;
                return;
            }
            if (iOrdinal == 1) {
                ((k4) xVar.f435091b).E(0, i16);
                xVar.f435094e = f16;
            } else if (iOrdinal == 2) {
                ((k4) xVar.f435091b).E(2, i16 * 2);
                xVar.f435095f = f16 * 2.0f;
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                ((k4) xVar.f435091b).E(1, i16);
                xVar.f435096g = f16;
            }
        }
    }
}
