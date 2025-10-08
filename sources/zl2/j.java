package zl2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.wechat.aff.finder.FinderDataService;
import gf5.qn;
import r53.i3;
import rg0.j1;

/* loaded from: classes9.dex */
public final class j extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f446088d;

    /* renamed from: e, reason: collision with root package name */
    public s53.z f446089e;

    /* renamed from: f, reason: collision with root package name */
    public e f446090f;

    /* renamed from: g, reason: collision with root package name */
    public String f446091g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f446092h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f446093i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446088d = "Finder.ConversationExposeReportUIC";
        this.f446090f = e.f446059d;
        this.f446091g = "";
        this.f446092h = oh5.h.a(new f(this));
        this.f446093i = oh5.h.a(h.f446080d);
    }

    public final d B3() {
        return (d) this.f446093i.getValue();
    }

    public final void C3(e source, String sessionId, int i16) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        if (source == e.f446059d) {
            return;
        }
        D3();
        this.f446090f = source;
        this.f446091g = sessionId;
        String strM0 = source == e.f446061f ? k12.b.f285577e.m0() : "";
        if (i16 > 0) {
            FinderDataService.getInstance().reportMsgReadCGIAsync(strM0, sessionId, qn.FinderPersonalMsgReadReportScene_Read, new g(this, source, i16, strM0, sessionId));
        } else {
            E3();
        }
    }

    public final void D3() {
        oh5.f0 f0Var;
        s53.z zVar = this.f446089e;
        String str = this.f446088d;
        if (zVar != null) {
            ((u1) ((i3) j1.s(i3.class))).Ka().cb(zVar);
            m2.j(str, hashCode() + ' ' + this.f446090f + " onMsgChange removeMsgListener " + zVar.hashCode(), null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(str, hashCode() + ' ' + this.f446090f + " onMsgChange removeMsgListener msg change is null!", null);
        }
        this.f446089e = null;
        this.f446091g = "";
    }

    public final void E3() {
        s53.z iVar = this.f446089e;
        if (iVar == null) {
            iVar = new i(this);
            ((u1) ((i3) j1.s(i3.class))).Ka().s0(iVar, null);
            m2.j(this.f446088d, hashCode() + ' ' + this.f446090f + " onMsgChange addMsgListener " + iVar.hashCode(), null);
        }
        this.f446089e = iVar;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        D3();
        ((q3) ((oh5.n) this.f446092h).getValue()).removeCallbacks(B3());
        if (B3().f446054d.length() > 0) {
            B3().run();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        D3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f446088d = "Finder.ConversationExposeReportUIC";
        this.f446090f = e.f446059d;
        this.f446091g = "";
        this.f446092h = oh5.h.a(new f(this));
        this.f446093i = oh5.h.a(h.f446080d);
    }
}
