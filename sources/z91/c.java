package z91;

import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.m2;
import wk.v;
import wk.w;

/* loaded from: classes15.dex */
public class c {

    /* renamed from: b */
    public final RecordParam f442887b;

    /* renamed from: c */
    public final int f442888c;

    /* renamed from: d */
    public final int f442889d;

    /* renamed from: f */
    public b f442891f;

    /* renamed from: g */
    public final int f442892g;

    /* renamed from: a */
    public w f442886a = null;

    /* renamed from: e */
    public long f442890e = 0;

    /* renamed from: h */
    public final v f442893h = new a(this);

    public c(RecordParam recordParam) {
        this.f442888c = 0;
        this.f442889d = 0;
        this.f442892g = -1;
        recordParam = recordParam == null ? new RecordParam() : recordParam;
        this.f442888c = recordParam.f80892e;
        this.f442889d = recordParam.f80893f;
        this.f442892g = recordParam.f80897m;
        this.f442887b = recordParam;
    }

    public boolean a() {
        m2.j("MicroMsg.Record.AppBrandRecorder", j3.NAME, null);
        w wVar = this.f442886a;
        boolean zL = wVar != null ? wVar.l() : false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f442890e -= jCurrentTimeMillis;
        m2.j("MicroMsg.Record.AppBrandRecorder", "stop time ticket:%d, costTimeInMs:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.f442890e));
        return zL;
    }
}
