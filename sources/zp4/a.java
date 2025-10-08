package zp4;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FullScreenInputStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import nx4.c;
import wk5.i0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f446791a = new a();

    public final void a(int i16, c cVar) {
        b(i16, cVar, "", "");
    }

    public final void b(int i16, c cVar, String userSessionId, String wording) {
        o.g(userSessionId, "userSessionId");
        o.g(wording, "wording");
        int i17 = cVar != null && cVar.B() ? 2 : 1;
        FullScreenInputStruct fullScreenInputStruct = new FullScreenInputStruct();
        fullScreenInputStruct.f55427d = i16;
        fullScreenInputStruct.f55428e = i17;
        fullScreenInputStruct.f55429f = fullScreenInputStruct.b("sessionid", userSessionId, true);
        fullScreenInputStruct.f55430g = fullScreenInputStruct.b("Wording", wording, true);
        fullScreenInputStruct.k();
        Integer numValueOf = Integer.valueOf(fullScreenInputStruct.g());
        String strN = fullScreenInputStruct.n();
        o.f(strN, "toShowString(...)");
        m2.j("FSInputReporter", "report%s %s", numValueOf, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
