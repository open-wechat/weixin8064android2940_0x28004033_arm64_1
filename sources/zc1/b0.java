package zc1;

import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.Result;
import y45.g2;

/* loaded from: classes6.dex */
public final class b0 implements g2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f443475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMWebView f443476e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f443477f;

    public b0(kotlinx.coroutines.q qVar, MMWebView mMWebView, Runnable runnable) {
        this.f443475d = qVar;
        this.f443476e = mMWebView;
        this.f443477f = runnable;
    }

    @Override // y45.g2
    public void B3(int i16, int i17, int i18, int i19) {
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f443475d;
        if (rVar.m()) {
            rVar.resumeWith(Result.m311constructorimpl(Integer.valueOf(i17)));
        }
        this.f443476e.B.remove(this);
        x3.l(this.f443477f);
    }
}
