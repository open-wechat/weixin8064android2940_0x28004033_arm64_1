package zp1;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.c1;
import com.tencent.mm.modelbase.d1;
import com.tencent.mm.modelbase.x0;
import com.tencent.mm.modelbase.y0;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import vk.j;

/* loaded from: classes13.dex */
public class d implements x0, y0, s7 {

    /* renamed from: q */
    public static volatile d f446658q;

    /* renamed from: d */
    public final c1 f446659d;

    /* renamed from: e */
    public String f446660e;

    /* renamed from: f */
    public boolean f446661f;

    /* renamed from: g */
    public final boolean f446662g;

    /* renamed from: i */
    public u7 f446664i;

    /* renamed from: n */
    public int f446666n;

    /* renamed from: o */
    public SensorController f446667o;

    /* renamed from: h */
    public boolean f446663h = false;

    /* renamed from: m */
    public long f446665m = -1;

    /* renamed from: p */
    public final List f446668p = new LinkedList();

    public d() {
        this.f446661f = true;
        ((f7) ((d1) n0.c(d1.class))).getClass();
        j jVar = new j(a3.f181960a, 0);
        this.f446659d = jVar;
        Boolean bool = (Boolean) j1.u().d().l(26, Boolean.FALSE);
        this.f446662g = bool.booleanValue();
        boolean zBooleanValue = true ^ bool.booleanValue();
        this.f446661f = zBooleanValue;
        jVar.f383675p = this;
        jVar.f383674o = this;
        jVar.e(zBooleanValue);
        if (this.f446667o == null) {
            this.f446667o = new SensorController(a3.f181960a);
        }
        if (this.f446664i == null) {
            this.f446664i = new u7(a3.f181960a);
        }
    }

    public static d b() {
        if (f446658q == null) {
            synchronized (d.class) {
                if (f446658q == null) {
                    f446658q = new d();
                }
            }
        }
        return f446658q;
    }

    @Override // com.tencent.mm.modelbase.y0
    public void a() {
        e();
    }

    public boolean c() {
        c1 c1Var = this.f446659d;
        if (c1Var != null) {
            return ((j) c1Var).b();
        }
        m2.s("MicroMsg.RecordVoiceHelper", "check is play, but player is null", null);
        return false;
    }

    public boolean d(String str, int i16) {
        c1 c1Var = this.f446659d;
        if (c1Var == null) {
            m2.s("MicroMsg.RecordVoiceHelper", "start play error, path %s, voiceType %d, player is null", str, Integer.valueOf(i16));
            return false;
        }
        ((j) c1Var).g(false);
        SensorController sensorController = this.f446667o;
        if (sensorController != null && !sensorController.f181941h) {
            sensorController.b(this);
            if (this.f446664i.a(new b(this))) {
                this.f446665m = 0L;
            } else {
                this.f446665m = -1L;
            }
        }
        this.f446660e = str;
        this.f446666n = i16;
        if (!x8.K0(str)) {
            if (((j) c1Var).f(str, this.f446661f, true, i16)) {
                f3.a("keep_app_silent");
                for (c cVar : this.f446668p) {
                    if (cVar != null) {
                        cVar.d(str);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void e() {
        m2.j("MicroMsg.RecordVoiceHelper", "stop play", null);
        f3.b("keep_app_silent");
        c1 c1Var = this.f446659d;
        if (c1Var != null) {
            ((j) c1Var).g(false);
            for (c cVar : this.f446668p) {
                if (cVar != null) {
                    cVar.c();
                }
            }
        }
        SensorController sensorController = this.f446667o;
        if (sensorController != null) {
            sensorController.a();
        }
        u7 u7Var = this.f446664i;
        if (u7Var != null) {
            u7Var.b();
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public void l1(boolean z16) {
        if (x8.K0(this.f446660e)) {
            return;
        }
        if (this.f446663h) {
            this.f446663h = !z16;
            return;
        }
        if (!z16) {
            long j16 = this.f446665m;
            if (j16 != -1 && SystemClock.elapsedRealtime() - j16 > 400) {
                this.f446663h = true;
                return;
            }
        }
        this.f446663h = false;
        c1 c1Var = this.f446659d;
        if (c1Var != null) {
            c1Var.getClass();
        }
        if (this.f446662g) {
            if (c1Var != null) {
                ((j) c1Var).e(false);
            }
            this.f446661f = false;
        } else {
            if (c1Var != null && !((j) c1Var).b()) {
                ((j) c1Var).e(true);
                this.f446661f = true;
                return;
            }
            if (c1Var != null) {
                ((j) c1Var).e(z16);
            }
            this.f446661f = z16;
            if (z16) {
                return;
            }
            d(this.f446660e, this.f446666n);
        }
    }

    @Override // com.tencent.mm.modelbase.x0
    public void onCompletion() {
        e();
    }
}
