package zl2;

import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.qt2;

/* loaded from: classes2.dex */
public final class n0 implements r8 {

    /* renamed from: a */
    public final /* synthetic */ o0 f446116a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.c0 f446117b;

    /* renamed from: c */
    public final /* synthetic */ r8 f446118c;

    public n0(o0 o0Var, kotlin.jvm.internal.c0 c0Var, r8 r8Var) {
        this.f446116a = o0Var;
        this.f446117b = c0Var;
        this.f446118c = r8Var;
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void a(com.tencent.mm.modelbase.f cgiBack) {
        kotlin.jvm.internal.o.g(cgiBack, "cgiBack");
        String str = cgiBack.f66522c;
        o0 o0Var = this.f446116a;
        if (str != null) {
            o0Var.f446128o.getClass();
            int i16 = 0;
            try {
                int iOptInt = new lf0.g(str).optInt("appera_times", 0);
                m2.j("FinderSafePreCheckHelper", "[getJumpAppearTimes] appearTimes:" + iOptInt, null);
                i16 = iOptInt;
            } catch (Exception e16) {
                m2.e("FinderSafePreCheckHelper", "[getJumpAppearTimes] catch exception:" + e16.getMessage(), null);
            }
            o0Var.f446122f = i16;
        }
        o0Var.f446126m = ((qt2) cgiBack.f66523d).getByteString(5);
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void b() {
        this.f446117b.f292771d = true;
        o0 o0Var = this.f446116a;
        o0Var.f446120d++;
        this.f446118c.b();
        m2.j("FinderSafePreCheckUIC", "[preCheckInner] onShowTipsDialog showCount:" + o0Var.f446120d, null);
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void c(m9 result) {
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("FinderSafePreCheckUIC", "[preCheckInner] onEndCheck confirm:" + result.f96919a + " fromDialog:" + result.f96920b, null);
        this.f446117b.f292771d = true;
        o0.B3(this.f446116a, this.f446118c, result);
    }
}
