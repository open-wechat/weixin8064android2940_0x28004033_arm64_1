package zc1;

import com.tencent.mm.ui.widget.MMWebView;
import kotlin.Result;

/* loaded from: classes4.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f443479d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMWebView f443480e;

    public c0(kotlinx.coroutines.q qVar, MMWebView mMWebView) {
        this.f443479d = qVar;
        this.f443480e = mMWebView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.q qVar = this.f443479d;
        if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Integer.valueOf(this.f443480e.getWebScrollY())));
        }
    }
}
