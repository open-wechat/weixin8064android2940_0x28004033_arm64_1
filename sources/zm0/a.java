package zm0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f446264a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static int f446265b = 3;

    /* renamed from: c, reason: collision with root package name */
    public static int f446266c = 40;

    /* renamed from: d, reason: collision with root package name */
    public static int f446267d = 40;

    /* renamed from: e, reason: collision with root package name */
    public static p f446268e;

    public final void a(String type, int i16) {
        o.g(type, "type");
        m2.j("MicroMsg.VendorConfig", "setConfig: " + type + ", " + i16, null);
        r4 r4VarH = r4.H("vendor_effect_config");
        if (o.b(type, oa.b.LEVEL)) {
            f446265b = i16;
            r4VarH.putInt("vendor_fb_level", i16);
        } else if (o.b(type, "skin")) {
            f446266c = i16;
            r4VarH.putInt("vendor_skin_rate", i16);
        } else if (o.b(type, "slim")) {
            f446267d = i16;
            r4VarH.putInt("vendor_slim_rate", i16);
        }
        p pVar = f446268e;
        if (pVar != null) {
            pVar.invoke(type, Integer.valueOf(i16));
        }
    }
}
