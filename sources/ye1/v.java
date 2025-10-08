package ye1;

import wm4.k4;

/* loaded from: classes13.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ff.r f435087d;

    /* renamed from: e */
    public final /* synthetic */ String f435088e;

    /* renamed from: f */
    public final /* synthetic */ x f435089f;

    public v(x xVar, ff.r rVar, String str) {
        this.f435089f = xVar;
        this.f435087d = rVar;
        this.f435088e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f435089f;
        if (xVar.f435092c) {
            int iOrdinal = this.f435087d.ordinal();
            String str = this.f435088e;
            if (iOrdinal == 0) {
                long j16 = xVar.f435101l;
                if (j16 != 0) {
                    ((k4) xVar.f435091b).u(j16);
                    xVar.f435101l = 0L;
                }
                ((k4) xVar.f435091b).t(14, true);
                xVar.f435101l = ((k4) xVar.f435091b).m(0, str);
                return;
            }
            if (iOrdinal == 1) {
                long j17 = xVar.f435102m;
                if (j17 != 0) {
                    ((k4) xVar.f435091b).u(j17);
                    xVar.f435102m = 0L;
                }
                ((k4) xVar.f435091b).t(15, true);
                xVar.f435102m = ((k4) xVar.f435091b).m(1, str);
                return;
            }
            if (iOrdinal == 2) {
                long j18 = xVar.f435103n;
                if (j18 != 0) {
                    ((k4) xVar.f435091b).u(j18);
                    xVar.f435103n = 0L;
                }
                ((k4) xVar.f435091b).t(16, true);
                xVar.f435103n = ((k4) xVar.f435091b).m(2, str);
                return;
            }
            if (iOrdinal == 3) {
                long j19 = xVar.f435104o;
                if (j19 != 0) {
                    ((k4) xVar.f435091b).u(j19);
                    xVar.f435104o = 0L;
                }
                ((k4) xVar.f435091b).t(17, true);
                xVar.f435104o = ((k4) xVar.f435091b).m(3, str);
                return;
            }
            if (iOrdinal != 4) {
                return;
            }
            long j26 = xVar.f435105p;
            if (j26 != 0) {
                ((k4) xVar.f435091b).u(j26);
                xVar.f435105p = 0L;
            }
            ((k4) xVar.f435091b).t(18, true);
            xVar.f435105p = ((k4) xVar.f435091b).m(4, str);
        }
    }
}
