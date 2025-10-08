package yq2;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FlutterSlowFrameStackStruct;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.q;
import oh5.f0;
import oy1.e;
import ph5.z;
import qq2.h;

/* loaded from: classes11.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f438681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f438682e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f438683f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String[] f438684g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f438685h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f438686i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, long j16, c cVar, String[] strArr, String str2, int i16) {
        super(0);
        this.f438681d = str;
        this.f438682e = j16;
        this.f438683f = cVar;
        this.f438684g = strArr;
        this.f438685h = str2;
        this.f438686i = i16;
    }

    @Override // di5.a
    public Object invoke() {
        FlutterSlowFrameStackStruct flutterSlowFrameStackStruct = new FlutterSlowFrameStackStruct();
        flutterSlowFrameStackStruct.f55358i = flutterSlowFrameStackStruct.b("Runner", this.f438681d, true);
        long j16 = this.f438682e;
        flutterSlowFrameStackStruct.f55353d = j16;
        flutterSlowFrameStackStruct.f55359j = flutterSlowFrameStackStruct.b("KeyFrame", "", true);
        c cVar = this.f438683f;
        cVar.getClass();
        String[] strArr = this.f438684g;
        int length = 5000 / strArr.length;
        flutterSlowFrameStackStruct.f55354e = flutterSlowFrameStackStruct.b("StackTrace", c.a(cVar, (String) z.J(strArr), length), true);
        if (strArr.length > 1) {
            flutterSlowFrameStackStruct.f55360k = flutterSlowFrameStackStruct.b("StrackTrace2", c.a(cVar, strArr[1], length), true);
        }
        if (strArr.length > 2) {
            flutterSlowFrameStackStruct.f55361l = flutterSlowFrameStackStruct.b("StrackTrace3", c.a(cVar, strArr[2], length), true);
        }
        flutterSlowFrameStackStruct.f55365p = flutterSlowFrameStackStruct.b("Phase", this.f438685h, true);
        flutterSlowFrameStackStruct.f55366q = flutterSlowFrameStackStruct.b("Revision", h.a(), true);
        flutterSlowFrameStackStruct.f55367r = this.f438686i;
        flutterSlowFrameStackStruct.f55368s = flutterSlowFrameStackStruct.b("rev", com.tencent.mm.sdk.platformtools.z.f182620e, true);
        int iSa = ((e) ((e0) n0.c(e0.class))).sa(c0.clicfg_flutter_engine_slow_runner_report_duration_limit, 0);
        if (iSa <= 0 || j16 > iSa) {
            flutterSlowFrameStackStruct.k();
        }
        m2.j("MicroMsg.FlutterSlowRunnerReport", "report slow runner expt:" + iSa + " detail:" + flutterSlowFrameStackStruct.n(), null);
        return f0.f319900a;
    }
}
