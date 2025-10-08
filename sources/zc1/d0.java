package zc1;

import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public abstract class d0 {
    public static Object a(MMWebView mMWebView, int i16, int i17, Continuation continuation, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = 0;
        }
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        c0 c0Var = new c0(rVar, mMWebView);
        mMWebView.O0(new b0(rVar, mMWebView, c0Var));
        mMWebView.getView().scrollBy(i16, i17);
        x3.i(c0Var, 200L);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static void b(MMWebView mMWebView, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = mMWebView.getScrollX();
        }
        if ((i18 & 2) != 0) {
            i17 = mMWebView.getScrollY();
        }
        kotlin.jvm.internal.o.g(mMWebView, "<this>");
        mMWebView.getView().scrollTo(i16, i17);
    }
}
