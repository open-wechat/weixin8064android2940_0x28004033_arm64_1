package y92;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.mic.panel.FinderLiveMicGiftMemberPanelTabView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMicGiftMemberPanelTabView f433119d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView, Continuation continuation) {
        super(2, continuation);
        this.f433119d = finderLiveMicGiftMemberPanelTabView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f433119d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderLiveMicGiftMemberPanelTabView finderLiveMicGiftMemberPanelTabView = this.f433119d;
        finderLiveMicGiftMemberPanelTabView.f105823f.setVisibility(8);
        finderLiveMicGiftMemberPanelTabView.f105824g.setVisibility(0);
        TextView textView = finderLiveMicGiftMemberPanelTabView.f105822e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(textView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicGiftMemberPanelTabView", "showErrorTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textView, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicGiftMemberPanelTabView", "showErrorTipsView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
