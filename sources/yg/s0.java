package yg;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;

/* loaded from: classes11.dex */
public class s0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Long f436493a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f436494b;

    public s0(c1 c1Var, Long l16) {
        this.f436494b = c1Var;
        this.f436493a = l16;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        float thermalHeadroom;
        c3 c3Var = (c3) obj;
        Context context = this.f436494b.f436319k.d();
        int iLongValue = (int) (this.f436493a.longValue() / 1000);
        Integer num = dh.m.f211403a;
        kotlin.jvm.internal.o.g(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Object systemService = context.getSystemService("power");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.os.PowerManager");
                }
                thermalHeadroom = ((PowerManager) systemService).getThermalHeadroom(iLongValue);
            } catch (Exception e16) {
                vi.j.f("Matrix.battery.Utils", "getThermalHeadroom failed: " + e16.getMessage(), new Object[0]);
            }
        } else {
            thermalHeadroom = -1.0f;
        }
        vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + thermalHeadroom, new Object[0]);
        return thermalHeadroom == -1.0f ? c3.f436329o : Float.valueOf(thermalHeadroom);
    }
}
