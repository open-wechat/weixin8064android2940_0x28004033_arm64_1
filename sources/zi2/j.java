package zi2;

import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f445025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(JSONObject jSONObject) {
        super(0);
        this.f445025d = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f445025d.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }
}
