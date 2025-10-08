package z61;

import com.tencent.mm.plugin.appbrand.y;
import db1.j;
import j61.c0;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g extends c0 {
    private static final int CTRL_INDEX = 470;
    private static final String NAME = "showStatusBar";

    public g() {
        super(j.class);
    }

    @Override // j61.c0
    public void C(y env, JSONObject data, int i16, Object obj) {
        j ext = (j) obj;
        o.g(env, "env");
        o.g(data, "data");
        o.g(ext, "ext");
        ext.d();
        env.a(i16, o("ok"));
    }
}
