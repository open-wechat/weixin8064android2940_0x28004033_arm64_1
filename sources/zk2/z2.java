package zk2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import tw4.u7;

/* loaded from: classes3.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f445894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f445895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f445896f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(Context context, m3 m3Var, qd2.k0 k0Var) {
        super(5);
        this.f445894d = context;
        this.f445895e = m3Var;
        this.f445896f = k0Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        int iIntValue = ((Number) obj3).intValue();
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = this.f445894d;
        k4Var.g3(context, false);
        m3 m3Var = this.f445895e;
        if (zBooleanValue || iIntValue == -200187) {
            this.f445896f.G = false;
            m3.a(m3Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(m3Var.f445660h, "issue coupon failed", null);
            u7.g(context, ((MMActivity) context).getResources().getString(R.string.edx, Integer.valueOf(iIntValue)));
        }
        return oh5.f0.f319900a;
    }
}
