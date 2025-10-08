package ye1;

import com.tencent.mm.vfs.w6;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import wm4.k4;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f435083d;

    /* renamed from: e */
    public final /* synthetic */ ff.s f435084e;

    /* renamed from: f */
    public final /* synthetic */ x f435085f;

    public t(x xVar, String str, ff.s sVar) {
        this.f435085f = xVar;
        this.f435083d = str;
        this.f435084e = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f435083d;
        x xVar = this.f435085f;
        if (xVar.f435092c) {
            ou4.f fVar = new ou4.f();
            try {
                kotlin.jvm.internal.o.g(str, "<set-?>");
                fVar.f322562d = str;
                fVar.a(new JSONObject(w6.N(str.concat("/config.json"))));
                int iOrdinal = this.f435084e.ordinal();
                if (iOrdinal == 0) {
                    long j16 = xVar.f435099j;
                    if (j16 != 0) {
                        ((k4) xVar.f435091b).u(j16);
                        xVar.f435099j = 0L;
                    }
                    ((k4) xVar.f435091b).t(12, true);
                    xVar.f435099j = ((k4) xVar.f435091b).n(fVar);
                    ((k4) xVar.f435091b).I(true);
                    return;
                }
                if (iOrdinal == 1) {
                    long j17 = xVar.f435100k;
                    if (j17 != 0) {
                        ((k4) xVar.f435091b).u(j17);
                        xVar.f435100k = 0L;
                    }
                    ((k4) xVar.f435091b).t(13, true);
                    xVar.f435100k = ((k4) xVar.f435091b).n(fVar);
                    return;
                }
                if (iOrdinal != 2) {
                    return;
                }
                long j18 = xVar.f435098i;
                if (j18 != 0) {
                    ((k4) xVar.f435091b).u(j18);
                    xVar.f435098i = 0L;
                }
                ((k4) xVar.f435091b).t(11, true);
                xVar.f435098i = ((k4) xVar.f435091b).n(fVar);
            } catch (IOException | JSONException unused) {
            }
        }
    }
}
