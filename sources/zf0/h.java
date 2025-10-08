package zf0;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.cara.CaraCppLiveCellProphet;
import com.tencent.wechat.aff.cara.CaraCppLiveReddotProphet;
import java.util.Optional;
import qr.t0;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f444502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f444503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f444504f;

    public h(l lVar, String str, Boolean bool) {
        this.f444502d = lVar;
        this.f444503e = str;
        this.f444504f = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f444502d;
        lVar.getClass();
        String str = this.f444503e;
        qf0.e eVar = new qf0.e("LiveHomeRedDot", str);
        eVar.f336423f = System.currentTimeMillis();
        eVar.a();
        m2.j(lVar.f444525d, "discoverLiveHomeDataPrepare " + str, null);
        if (wl.a.a()) {
            lVar.getClass();
            ((vl.b) ((t0) n0.c(t0.class))).requireAccountInitialized();
            boolean zIsEmpty = TextUtils.isEmpty(str);
            Boolean bool = this.f444504f;
            if (zIsEmpty) {
                new CaraCppLiveCellProphet().reportThatPreload(Optional.of(Boolean.valueOf(bool != null ? bool.booleanValue() : false)));
            } else {
                new CaraCppLiveReddotProphet().reportThatPreload(str, Optional.of(Boolean.valueOf(bool != null ? bool.booleanValue() : false)));
            }
        }
    }
}
