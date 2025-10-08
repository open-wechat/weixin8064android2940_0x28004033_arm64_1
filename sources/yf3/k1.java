package yf3;

import com.tencent.mm.plugin.profile.ui.ContactInfoUI;

/* loaded from: classes7.dex */
public class k1 extends de5.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f435687d;

    public k1(ContactInfoUI contactInfoUI, String str) {
        this.f435687d = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        String str = this.f435687d;
        vj.o oVarB = bu0.z.b(str);
        if (oVarB != null) {
            if (oVarB.L0()) {
                return "_EnterpriseChat";
            }
            if (oVarB.P0()) {
                return "_EnterpriseFatherBiz";
            }
            if (oVarB.O0()) {
                return "_EnterpriseChildBiz";
            }
        }
        if (com.tencent.mm.storage.d3.E4(str)) {
            return "_chatroom";
        }
        if (com.tencent.mm.storage.d3.E3(str)) {
            return "_bottle";
        }
        if (com.tencent.mm.storage.d3.j4(str)) {
            return "_QQ";
        }
        if (!nt0.b2.B(str)) {
            return "";
        }
        return "_" + str;
    }
}
