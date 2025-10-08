package zh3;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.Buffer;
import om0.t0;
import om0.w0;

/* loaded from: classes13.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f444916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hm0.d f444917e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a0 a0Var, hm0.d dVar) {
        super(2);
        this.f444916d = a0Var;
        this.f444917e = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        di5.a aVar;
        Buffer buffer = (Buffer) obj2;
        if (!((Boolean) obj).booleanValue()) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxFrameDrawFailed", null);
            g0.INSTANCE.B(986L, 19L, 1L);
        }
        a0 a0Var = this.f444916d;
        a0Var.f444818J++;
        m2.j(a0Var.f444831m, "onFrameDraw, drawFrameCount:" + this.f444916d.f444818J + ", encodeFrameCount:" + this.f444916d.I + ", isDecodeEnd:" + this.f444916d.K, null);
        w0 w0Var = this.f444916d.B;
        if (w0Var != null && (aVar = w0Var.f320834o) != null) {
            ((t0) aVar).invoke();
        }
        a0 a0Var2 = this.f444916d;
        if (!a0Var2.f444829k) {
            jm0.b bVar = a0Var2.f444836r;
            if (bVar != null) {
                bVar.a(0L);
            }
        } else if (buffer != null) {
            jm0.r rVar = a0Var2.f444837s;
            if (rVar != null) {
                hm0.d dVar = this.f444917e;
                int i16 = dVar.f263309b;
                int i17 = dVar.f263310c;
                if (rVar.f280995a < 0) {
                    m2.e("MicroMsg.X264TransEncoder", "writeRGBData error, buffId error", null);
                } else {
                    synchronized (rVar.f281000f) {
                        if (rVar.f280998d || rVar.f280999e) {
                            m2.e("MicroMsg.X264TransEncoder", "writeRGBData, already stop or cancel, ignore", null);
                        } else {
                            boolean z16 = x8.f182599a;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            SightVideoJNI.writeRGBDataForMMSight(rVar.f280995a, buffer, i16, i17, false, false, i16, i17);
                            StringBuilder sb6 = new StringBuilder("writeRGBData ");
                            sb6.append(i16);
                            sb6.append(", ");
                            sb6.append(i17);
                            sb6.append(" cost ");
                            sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                            sb6.append("ms, ");
                            int i18 = rVar.f281001g;
                            rVar.f281001g = i18 + 1;
                            sb6.append(i18);
                            m2.j("MicroMsg.X264TransEncoder", sb6.toString(), null);
                            if (!rVar.f281003i) {
                                yd5.i iVar = rVar.f280996b;
                                if (iVar != null) {
                                    iVar.h();
                                }
                                rVar.f281003i = true;
                            }
                        }
                    }
                }
            }
            a0 a0Var3 = this.f444916d;
            a0Var3.I++;
            a0.e(a0Var3);
        } else {
            m2.s(a0Var2.f444831m, "encode error, useX264Encode true but outputBuffer null", null);
        }
        k kVar = this.f444916d.f444835q;
        if (kVar != null) {
            kVar.d(false);
        }
        return oh5.f0.f319900a;
    }
}
