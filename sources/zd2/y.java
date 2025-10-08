package zd2;

import android.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y f444344d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strEncodeToString;
        ConcurrentHashMap safeSetValue = (ConcurrentHashMap) obj;
        kotlin.jvm.internal.o.g(safeSetValue, "$this$safeSetValue");
        for (Map.Entry entry : safeSetValue.entrySet()) {
            ((yd2.k0) entry.getValue()).f434928a = false;
            StringBuilder sb6 = new StringBuilder("dismiss reddot of ");
            sb6.append((String) entry.getKey());
            sb6.append(", lastBuffer:");
            com.tencent.mm.protobuf.g gVar = ((yd2.k0) entry.getValue()).f434929b;
            if (gVar != null) {
                try {
                    strEncodeToString = Base64.encodeToString(gVar.g(), 2);
                    kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
                } catch (Throwable unused) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder", "ByteString encode failed.", null);
                    strEncodeToString = "";
                }
            } else {
                strEncodeToString = null;
            }
            sb6.append(strEncodeToString);
            String str = sb6.toString();
            kotlin.jvm.internal.o.g(str, "str");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveBoxSlice", "redDotFlowLog ".concat(str), null);
        }
        return oh5.f0.f319900a;
    }
}
