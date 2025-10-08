package zf0;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.cara.CaraCppLiveCellProphet;
import com.tencent.wechat.aff.cara.CaraCppLiveFeatureCenter;
import com.tencent.wechat.aff.cara.CaraCppLiveReddotProphet;
import gl.h7;
import java.util.Calendar;
import java.util.Date;
import java.util.Optional;
import qr.t0;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f444496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f444497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f444498f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Float f444499g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f444500h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f444501i;

    public g(l lVar, boolean z16, String str, Boolean bool, Float f16, String str2, String str3) {
        this.f444496d = lVar;
        this.f444497e = z16;
        this.f444498f = str;
        this.f444499g = f16;
        this.f444500h = str2;
        this.f444501i = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        l lVar = this.f444496d;
        String str = lVar.f444525d;
        boolean z16 = this.f444497e;
        String str2 = this.f444498f;
        String str3 = this.f444500h;
        if (!z16 || TextUtils.isEmpty(str2)) {
            m2.e(str, "red dot id null", null);
            cg0.b.f23558d.G0(2);
        } else {
            Object[] objArr = new Object[3];
            objArr[0] = str2;
            objArr[1] = str3 == null ? "" : str3;
            String str4 = this.f444501i;
            objArr[2] = str4 == null ? "" : str4;
            m2.j(str, "click reddotId:%s anchorId:%s title:%s", objArr);
            dg0.c cVar = cg0.b.f23557c;
            if (cVar == null) {
                m2.e(str, "db null?", null);
            } else if (tf0.a.c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(new Date(jCurrentTimeMillis));
                int i16 = calendar.get(7);
                int i17 = calendar.get(11);
                h7 h7Var = new h7();
                h7Var.field_reddotId = str2 == null ? "" : str2;
                h7Var.field_anchorId = str3 == null ? "" : str3;
                if (str4 == null) {
                    str4 = "";
                }
                h7Var.field_title = str4;
                h7Var.field_timestamp = jCurrentTimeMillis;
                h7Var.field_dayOfWeek = i16;
                h7Var.field_hourOfDay = i17;
                h7Var.field_action = 2;
                if (!cVar.G0(h7Var)) {
                    cVar.O0(h7Var);
                }
                m2.j(str, "save BaseLiveHomeRedDotEvent " + str2, null);
                pg0.b.b("LiveHomeRedDot", 501);
                qf0.e eVar = new qf0.e("LiveHomeRedDot", str2);
                eVar.f336425h = System.currentTimeMillis();
                eVar.a();
                if (!TextUtils.isEmpty(str2)) {
                    lVar.aa(str2 != null ? str2 : "", true);
                }
            }
        }
        if (wl.a.a()) {
            lVar.getClass();
            ((vl.b) ((t0) n0.c(t0.class))).requireAccountInitialized();
            if (!z16) {
                new CaraCppLiveCellProphet().reportThatCellConsume(Optional.of(Boolean.TRUE));
                new CaraCppLiveFeatureCenter().reportThatCellConsume();
            } else {
                new CaraCppLiveReddotProphet().reportThatReddotConsume(str2, Optional.of(Boolean.TRUE));
                CaraCppLiveFeatureCenter caraCppLiveFeatureCenter = new CaraCppLiveFeatureCenter();
                Float f16 = this.f444499g;
                caraCppLiveFeatureCenter.reportThatReddotConsume(str2, str3, Optional.of(Float.valueOf(f16 != null ? f16.floatValue() : 0.0f)));
            }
        }
    }
}
