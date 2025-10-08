package zb1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.share.widget.WxaShareMessagePage;
import com.tencent.mm.sdk.platformtools.x3;
import d30.l0;

/* loaded from: classes14.dex */
public class d implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f443348a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxaShareMessagePage f443349b;

    public d(WxaShareMessagePage wxaShareMessagePage, boolean z16) {
        this.f443349b = wxaShareMessagePage;
        this.f443348a = z16;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        x3.h(new c(this, bitmap));
    }
}
