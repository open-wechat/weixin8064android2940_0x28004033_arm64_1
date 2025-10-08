package yq0;

import java.util.List;

/* loaded from: classes6.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f438553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f438554e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f438555f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(b3 b3Var, a3 a3Var, int i16) {
        super(0);
        this.f438553d = b3Var;
        this.f438554e = a3Var;
        this.f438555f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        b3 b3Var = this.f438553d;
        if (b3Var.f438480e) {
            b3Var.f438481f = true;
            a3 a3Var = this.f438554e;
            List list = a3Var.f438467d;
            int i16 = this.f438555f;
            ((b3) list.get(i16)).f438480e = false;
            a3Var.notifyItemChanged(i16);
        }
        return oh5.f0.f319900a;
    }
}
