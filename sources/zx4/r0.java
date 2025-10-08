package zx4;

import com.tencent.mm.ui.chatting.gallery.p6;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f448120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f448121e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(c cVar, long j16) {
        super(1);
        this.f448120d = cVar;
        this.f448121e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        n0 n0Var = (n0) obj;
        c cVar = this.f448120d;
        if (cVar != null) {
            if (n0Var == null || (str = n0Var.f448109b) == null) {
                str = "";
            }
            ((p6) cVar).b(this.f448121e, str);
        }
        return oh5.f0.f319900a;
    }
}
