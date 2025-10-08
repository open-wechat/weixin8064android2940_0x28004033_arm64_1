package yq0;

import java.util.List;

/* loaded from: classes6.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f438464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q1 f438465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f438466f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(r1 r1Var, q1 q1Var, int i16) {
        super(0);
        this.f438464d = r1Var;
        this.f438465e = q1Var;
        this.f438466f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        r1 r1Var = this.f438464d;
        if (r1Var.f438616e) {
            r1Var.f438617f = true;
            q1 q1Var = this.f438465e;
            List list = q1Var.f438604d;
            int i16 = this.f438466f;
            ((r1) list.get(i16)).f438616e = false;
            q1Var.notifyItemChanged(i16);
        }
        return oh5.f0.f319900a;
    }
}
