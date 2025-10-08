package zk2;

import wq4.fu1;

/* loaded from: classes.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f445898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445899e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f445900f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f445901g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f445902h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(kotlinx.coroutines.q2 q2Var, kotlin.jvm.internal.h0 h0Var, di5.q qVar, int i16, int i17) {
        super(3);
        this.f445898d = q2Var;
        this.f445899e = h0Var;
        this.f445900f = qVar;
        this.f445901g = i16;
        this.f445902h = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errMsg = (String) obj2;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g((fu1) obj3, "<anonymous parameter 2>");
        kotlinx.coroutines.o2.a(this.f445898d, null, 1, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f445899e.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f445900f.invoke(Boolean.valueOf(zBooleanValue), Integer.valueOf(this.f445901g), Integer.valueOf(this.f445902h));
        return oh5.f0.f319900a;
    }
}
