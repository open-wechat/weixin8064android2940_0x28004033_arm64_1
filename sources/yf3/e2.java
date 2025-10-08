package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import java.util.List;

/* loaded from: classes.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f435505e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(ContactMoreInfoUI contactMoreInfoUI, com.tencent.mm.storage.d3 d3Var) {
        super(2);
        this.f435504d = contactMoreInfoUI;
        this.f435505e = d3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g((List) obj, "<anonymous parameter 0>");
        ContactMoreInfoUI.L6(this.f435504d, this.f435505e, 42);
        return oh5.f0.f319900a;
    }
}
