package yb0;

import android.content.Intent;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;

/* loaded from: classes.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f433539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(Intent intent) {
        super(0);
        this.f433539d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f433539d.getBooleanExtra(V2TXJSAdapterConstants.PUSHER_KEY_ZOOM, true));
    }
}
