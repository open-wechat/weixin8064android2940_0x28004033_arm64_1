package yf3;

import java.util.HashMap;
import java.util.Map;
import tq1.a;

/* loaded from: classes.dex */
public final class s1 implements a {

    /* renamed from: a */
    public final /* synthetic */ v1 f435918a;

    /* renamed from: b */
    public final /* synthetic */ String f435919b;

    public s1(v1 v1Var, String str) {
        this.f435918a = v1Var;
        this.f435919b = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        HashMap map = new HashMap();
        if (kotlin.jvm.internal.o.b("view_clk", str)) {
            map.put("note_sid", (String) ((oh5.n) this.f435918a.f436013e).getValue());
            String str2 = this.f435919b;
            if (str2 == null) {
                str2 = "";
            }
            map.put("add_username", str2);
        }
        return map;
    }
}
