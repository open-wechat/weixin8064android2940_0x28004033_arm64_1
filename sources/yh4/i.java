package yh4;

import java.util.List;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f436973d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(List list) {
        super(1);
        this.f436973d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f436973d.add(new o((float) it.optDouble("x1", 0.0d), (float) it.optDouble("y1", 0.0d), (float) it.optDouble("x2", 0.0d), (float) it.optDouble("y2", 0.0d)));
        return f0.f319900a;
    }
}
