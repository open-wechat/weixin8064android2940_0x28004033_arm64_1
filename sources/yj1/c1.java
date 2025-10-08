package yj1;

import com.tencent.mm.plugin.brandservice.conversation.ui.BizFansSettingUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizFansSettingUI f437182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(BizFansSettingUI bizFansSettingUI, Continuation continuation) {
        super(2, continuation);
        this.f437182d = bizFansSettingUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f437182d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return null;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.ui.base.preference.r preferenceScreen = this.f437182d.getPreferenceScreen();
        kotlin.jvm.internal.o.d(preferenceScreen);
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).m("biz_fans_msg_loading_pref", false);
        return null;
    }
}
