package y90;

import bv4.n0;
import com.tencent.mm.autogen.events.ExtStepCountEvent;
import com.tencent.mm.plugin.sport.model.c0;
import com.tencent.mm.plugin.sport.model.t;
import com.tencent.mm.plugin.sport.model.z;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.v8;
import dl.w8;
import java.io.IOException;
import l14.r;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException, IOException {
        int i16;
        ExtStepCountEvent extStepCountEvent = (ExtStepCountEvent) iEvent;
        com.tencent.mm.plugin.sport.model.f fVarDa = ((r) n0.c(r.class)).da();
        fVarDa.getClass();
        v8 v8Var = extStepCountEvent.f51559g;
        int i17 = v8Var.f214339a;
        w8 w8Var = extStepCountEvent.f51560h;
        if (i17 != 2) {
            if (i17 == 3) {
                try {
                    JSONObject jSONObjectC = t.c();
                    JSONObject jSONObjectOptJSONObject = jSONObjectC.optJSONObject("extStepApiConfig");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = jSONObjectC.optJSONObject("stepExtConfig");
                    }
                    if (jSONObjectOptJSONObject != null) {
                        w8Var.f214447a = jSONObjectOptJSONObject.toString();
                    }
                    if (x8.K0(w8Var.f214447a)) {
                        ql3.f.INSTANCE.idkeyStat(625L, 5L, 1L, false);
                        w8Var.f214449c = 3905;
                    } else {
                        w8Var.f214449c = 1;
                    }
                } catch (Exception unused) {
                    ql3.f.INSTANCE.idkeyStat(625L, 6L, 1L, false);
                    w8Var.f214449c = 3905;
                }
                w8Var.f214448b = true;
            }
            return true;
        }
        long j16 = v8Var.f214340b;
        long jC = kc.c();
        long j17 = extStepCountEvent.f51559g.f214341c;
        m2.j("MicroMsg.Sport.ExtApiStepManager", "ExtStepCountEvent PASSIVE_UPDATE stepCount:%s timestamp:%s version:%s", Long.valueOf(j16), Long.valueOf(jC), Long.valueOf(j17));
        if (!c0.e()) {
            i16 = 3906;
        } else if (c0.b()) {
            z zVar = z.f161938a;
            long jA = zVar.a("KEY_EXT_API_LAST_STEP_TIME_LONG", 0L);
            long jA2 = zVar.a("KEY_EXT_API_TODAY_STEP_LONG", 0L);
            if (jC - jA < 300000) {
                m2.s("MicroMsg.Sport.ExtApiStepManager", "update interval must larger than 5 minute, lastUpdateTime:%d lastUpdateStep:%d newUpdateTime:%d newUpdateStep:%d", Long.valueOf(jA), Long.valueOf(jA2), Long.valueOf(jC), Long.valueOf(j16));
                i16 = 3903;
            } else {
                JSONObject jSONObjectC2 = t.c();
                if (!x8.T0(jC, jA)) {
                    jA = c0.g();
                    jA2 = 0;
                }
                long j18 = jC - jA;
                long jOptInt = ((j18 / 300000) + (j18 % 300000 > 0 ? 1 : 0)) * jSONObjectC2.optInt("stepCounterMaxStep5m");
                long j19 = j16 - jA2;
                if (j19 < 0 || j19 > jOptInt) {
                    m2.s("MicroMsg.Sport.ExtApiStepManager", "invalid step in 5 minute actual: %d max: %d", Long.valueOf(j19), Long.valueOf(jOptInt));
                    i16 = 3904;
                } else {
                    m2.j("MicroMsg.Sport.ExtApiStepManager", "can update time: %s, step: %d", c0.f(jC), Long.valueOf(j16));
                    zVar.d("KEY_EXT_API_LAST_STEP_TIME_LONG", jC);
                    zVar.d("KEY_EXT_API_TODAY_STEP_LONG", j16);
                    zVar.d("KEY_EXT_API_VERSION_LONG", j17);
                    i16 = 1;
                }
            }
        } else {
            i16 = 3902;
        }
        w8Var.f214449c = i16;
        if (i16 == 1) {
            if (fVarDa.f161894b == 0) {
                fVarDa.f161894b = z.f161938a.a("KEY_LAST_UPLOAD_EXT_API_STEP_TIME_LONG", 0L);
            }
            boolean zD = c0.d(fVarDa.f161894b, jC);
            boolean zC = c0.c(fVarDa.a(), j16);
            if (zD && zC) {
                fVarDa.c(j16);
                ql3.f.INSTANCE.idkeyStat(625L, 1L, 1L, false);
            } else {
                ql3.f.INSTANCE.idkeyStat(625L, 2L, 1L, false);
            }
        } else {
            ql3.f.INSTANCE.idkeyStat(625L, 4L, 1L, false);
        }
        w8Var.f214448b = true;
        return true;
    }
}
