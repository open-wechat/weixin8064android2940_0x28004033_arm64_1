package yc2;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class w0 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ boolean f434649a;

    /* renamed from: b */
    public final /* synthetic */ long f434650b;

    public w0(boolean z16, long j16) {
        this.f434649a = z16;
        this.f434650b = j16;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f434650b + view.hashCode();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (!this.f434649a) {
            ((p0) bv4.n0.c(p0.class)).Hb(q3.f434377r1, 0, System.currentTimeMillis() - ((p0) bv4.n0.c(p0.class)).f434214p);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("object_id", ah0.v.t(this.f434650b));
        x0.f434680a.a(jSONObject);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd("watch_live_pay_expose", string);
    }
}
