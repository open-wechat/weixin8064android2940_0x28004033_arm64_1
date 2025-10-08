package yf1;

import com.tencent.mm.modelavatar.q0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f435302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(1);
        this.f435302d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ct4.z state = (ct4.z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof d)) {
            this.f435302d.a(new e((q0) state.d("Avatar_ImgFlag")));
        }
        return f0.f319900a;
    }
}
