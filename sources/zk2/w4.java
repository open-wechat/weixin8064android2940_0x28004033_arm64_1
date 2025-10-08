package zk2;

import wq4.fu1;

/* loaded from: classes.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f445835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f445836e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f445837f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f445838g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(kotlinx.coroutines.q2 q2Var, kotlin.jvm.internal.h0 h0Var, di5.p pVar, boolean z16) {
        super(3);
        this.f445835d = q2Var;
        this.f445836e = h0Var;
        this.f445837f = pVar;
        this.f445838g = z16;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errMsg = (String) obj2;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        kotlin.jvm.internal.o.g((fu1) obj3, "<anonymous parameter 2>");
        kotlinx.coroutines.o2.a(this.f445835d, null, 1, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f445836e.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f445837f.invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(this.f445838g));
        return oh5.f0.f319900a;
    }
}
