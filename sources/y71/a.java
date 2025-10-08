package y71;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import ra0.n;
import ra0.q;

/* loaded from: classes14.dex */
public abstract class a implements h {

    /* renamed from: d */
    public final Map f432691d = new ConcurrentHashMap();

    public void a() {
        Iterator it = ((ConcurrentHashMap) this.f432691d).values().iterator();
        while (it.hasNext()) {
            ra0.g gVar = (ra0.g) ((f) it.next());
            gVar.getClass();
            m2.j("MicroMsg.TingAudioRecorder", "onRecorderStateChange onStart", null);
            ra0.e eVar = gVar.f343681a.f343687e;
            if (eVar != null) {
                n nVar = ((ra0.j) eVar).f343692a;
                q qVar = nVar.f343699e;
                q qVar2 = q.f343710e;
                if (qVar != qVar2) {
                    nVar.f343699e = qVar2;
                }
            }
        }
    }

    public void b(String tempFilePath, int i16, int i17) {
        int i18;
        Iterator it = ((ConcurrentHashMap) this.f432691d).values().iterator();
        while (it.hasNext()) {
            ra0.g gVar = (ra0.g) ((f) it.next());
            gVar.getClass();
            o.g(tempFilePath, "tempFilePath");
            m2.j("MicroMsg.TingAudioRecorder", "onRecorderStateChange onStop, tempFilePath: " + tempFilePath + ",duration: " + i16 + ",fileSize: " + i17, null);
            ra0.i iVar = gVar.f343681a;
            double dB = iVar.b();
            double d16 = iVar.f343683a;
            if (dB < d16) {
                m2.e("MicroMsg.TingAudioRecorder", "onRecorderStateChange record too short! audioTimeInSecond: " + iVar.b() + ", recordMinTimeInSecond: " + d16 + ',', null);
                i18 = 99993;
            } else {
                i18 = 0;
            }
            double dB2 = iVar.b();
            double d17 = iVar.f343684b;
            if (dB2 > d17) {
                m2.e("MicroMsg.TingAudioRecorder", "onRecorderStateChange record too long! audioTimeInSecond: " + iVar.b() + ", recordMaxTimeInSecond: " + d17 + ',', null);
                i18 = 99994;
            }
            ra0.e eVar = iVar.f343687e;
            if (eVar != null) {
                ((ra0.j) eVar).a(i18, tempFilePath);
            }
        }
    }
}
