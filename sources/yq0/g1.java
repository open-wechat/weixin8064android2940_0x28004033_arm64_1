package yq0;

import java.util.List;

/* loaded from: classes6.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f438516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f438517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f438518f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(x xVar, u uVar, int i16) {
        super(0);
        this.f438516d = xVar;
        this.f438517e = uVar;
        this.f438518f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = (w) this.f438516d;
        if (wVar.f438654e) {
            wVar.f438655f = true;
            u uVar = this.f438517e;
            List list = uVar.f438634d;
            int i16 = this.f438518f;
            Object obj = list.get(i16);
            w wVar2 = obj instanceof w ? (w) obj : null;
            if (wVar2 != null) {
                wVar2.f438654e = false;
            }
            uVar.notifyItemChanged(i16);
        }
        return oh5.f0.f319900a;
    }
}
