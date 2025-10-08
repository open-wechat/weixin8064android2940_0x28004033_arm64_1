package zx4;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.tencent.mm.autogen.events.CancelDealQBarStrEvent;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mNotifyDealQBarStrResultListener$1;
import com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mScanQRCodeFailEventListener$1;
import com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mScanQRCodeResultEventListener$1;
import dl.q1;
import dl.s3;
import go3.z2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.o;
import nt0.b2;
import wq4.nk5;
import wq4.q70;
import zx4.f0;
import zx4.g0;
import zx4.m0;
import zx4.v;
import zx4.y;

/* loaded from: classes13.dex */
public final class m0 {

    /* renamed from: m */
    public static final y f448095m = new y(null);

    /* renamed from: a */
    public final Activity f448096a;

    /* renamed from: b */
    public final boolean f448097b;

    /* renamed from: c */
    public final String f448098c;

    /* renamed from: d */
    public final HashMap f448099d;

    /* renamed from: e */
    public final HashMap f448100e;

    /* renamed from: f */
    public final HashMap f448101f;

    /* renamed from: g */
    public final HashMap f448102g;

    /* renamed from: h */
    public final HashMap f448103h;

    /* renamed from: i */
    public final oh5.g f448104i;

    /* renamed from: j */
    public final ImageScanCodeManager$mScanQRCodeResultEventListener$1 f448105j;

    /* renamed from: k */
    public final ImageScanCodeManager$mScanQRCodeFailEventListener$1 f448106k;

    /* renamed from: l */
    public final ImageScanCodeManager$mNotifyDealQBarStrResultListener$1 f448107l;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.sdk.event.IListener, com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mScanQRCodeResultEventListener$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.tencent.mm.sdk.event.IListener, com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mScanQRCodeFailEventListener$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.tencent.mm.sdk.event.IListener, com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mNotifyDealQBarStrResultListener$1] */
    public m0(Activity context, boolean z16, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f448097b = true;
        this.f448099d = new HashMap();
        this.f448100e = new HashMap();
        this.f448101f = new HashMap();
        this.f448102g = new HashMap();
        this.f448103h = new HashMap();
        this.f448104i = oh5.h.a(d0.f448042d);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r16 = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mScanQRCodeResultEventListener$1
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileResultEvent event = (RecogQBarOfImageFileResultEvent) iEvent;
                o.g(event, "event");
                y.a(m0.f448095m, new g0(this.f189339d, event));
                return false;
            }
        };
        this.f448105j = r16;
        ?? r26 = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mScanQRCodeFailEventListener$1
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RecogQBarOfImageFileFailedEvent event = (RecogQBarOfImageFileFailedEvent) iEvent;
                o.g(event, "event");
                y.a(m0.f448095m, new f0(this.f189338d, event));
                return false;
            }
        };
        this.f448106k = r26;
        ?? r36 = new IListener<NotifyDealQBarStrResultEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.gallery.scan.ImageScanCodeManager$mNotifyDealQBarStrResultListener$1
            {
                this.__eventId = 1280295539;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NotifyDealQBarStrResultEvent event = (NotifyDealQBarStrResultEvent) iEvent;
                o.g(event, "event");
                m0 m0Var = this.f189337d;
                m0Var.getClass();
                String str2 = event.f51885g.f213421a;
                if (str2 == null) {
                    str2 = "";
                }
                ArrayList<v> arrayList = (ArrayList) m0Var.f448103h.get(str2);
                if (arrayList != null) {
                    for (v vVar : arrayList) {
                        if (vVar != null) {
                            vVar.a(event);
                        }
                    }
                }
                m0Var.f448102g.remove(str2);
                return false;
            }
        };
        this.f448107l = r36;
        this.f448096a = context;
        this.f448097b = z16;
        this.f448098c = str;
        m2.j("MicroMsg.ImageScanCodeManager", "scanCode enableScan: %b, talker: %s", Boolean.valueOf(z16), str);
        if (z16) {
            r16.alive();
            r26.alive();
            r36.alive();
        }
    }

    public final boolean a(z zVar) {
        if (zVar != null && zVar.f448173i) {
            return false;
        }
        return zVar != null && zVar.f448169e == 1;
    }

    public final void b(y0 codeResult, ImageQBarDataBean codePointInfo, v vVar) {
        kotlin.jvm.internal.o.g(codeResult, "codeResult");
        kotlin.jvm.internal.o.g(codePointInfo, "codePointInfo");
        String str = codePointInfo.f149281d;
        if (str == null) {
            str = "";
        }
        HashMap map = this.f448103h;
        if (!map.containsKey(str)) {
            map.put(str, new ArrayList());
        }
        Object obj = map.get(str);
        kotlin.jvm.internal.o.d(obj);
        if (!((ArrayList) obj).contains(vVar)) {
            Object obj2 = map.get(str);
            kotlin.jvm.internal.o.d(obj2);
            ((ArrayList) obj2).add(vVar);
        }
        this.f448102g.put(str, codeResult);
        DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
        Activity activity = this.f448096a;
        s3 s3Var = dealQBarStrEvent.f51426g;
        s3Var.f214054b = activity;
        s3Var.f214053a = codePointInfo.f149281d;
        s3Var.f214055c = codePointInfo.f149282e;
        s3Var.f214056d = codePointInfo.f149283f;
        s3Var.f214061i = 37;
        int i16 = codeResult.f448156f;
        if (i16 != -1) {
            s3Var.f214061i = i16;
        }
        s3Var.f214059g = 4;
        int i17 = codeResult.f448157g;
        if (i17 != -1) {
            s3Var.f214059g = i17;
        }
        s3Var.f214058f = codeResult.f448158h;
        s3Var.f214057e = codeResult.f448159i;
        s3Var.f214063k = codeResult.f448161k;
        s3Var.f214062j = codeResult.f448162l;
        s3Var.f214064l = codeResult.f448160j;
        s3Var.f214065m = codeResult.f448163m;
        q70 q70Var = new q70();
        nk5 nk5Var = new nk5();
        String str2 = this.f448098c;
        nk5Var.f405722e = d3.g4(str2) ? 4 : (d3.d4(str2) || b2.P(str2)) ? 2 : b2.E(str2) ? 3 : 1;
        q70Var.f408079d = nk5Var;
        String str3 = codeResult.f448164n;
        q70Var.f408080e = str3 != null ? str3 : "";
        s3Var.f214068p = q70Var;
        s3Var.f214071s = codePointInfo.f149288n;
        s3Var.f214070r = codePointInfo.f149287m;
        s3Var.f214069q = codePointInfo.f149292r;
        s3Var.f214067o = codeResult.f448154d;
        dealQBarStrEvent.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(zx4.z r11, zx4.u r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zx4.m0.c(zx4.z, zx4.u):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap d(z zVar, tw4.f0 f0Var, Bitmap bitmap, Point point) {
        Rect rect;
        Bitmap bitmapU;
        Point point2 = bitmap != null ? new Point(bitmap.getWidth(), bitmap.getHeight()) : null;
        if (bitmap == null || point2 == null || point2.x != point.x || point2.y != point.y) {
            try {
                Window window = this.f448096a.getWindow();
                Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(window != null ? window.getDecorView() : null);
                m2.j("MicroMsg.ImageScanCodeManager", "getScreenCropBitmap try to screenShot, result: " + bitmapW, null);
                zVar.f448172h = true;
                return bitmapW;
            } catch (Throwable th6) {
                m2.n("MicroMsg.ImageScanCodeManager", th6, "getScreenCropBitmap exception", new Object[0]);
                return null;
            }
        }
        boolean z16 = f0Var instanceof View;
        PointF pointFC = z2.c(z16 ? (View) f0Var : null, 0.0f, 0.0f);
        PointF pointFC2 = z2.c(z16 ? (View) f0Var : null, (z16 ? (View) f0Var : null) != null ? r8.getMeasuredWidth() : 0.0f, (z16 ? (View) f0Var : null) != null ? r11.getMeasuredHeight() : 0.0f);
        if (pointFC == null || pointFC2 == null) {
            rect = new Rect(0, 0, point.x, point.y);
        } else {
            int iMax = Integer.max((int) (pointFC.x * point.x), 0);
            int iMax2 = Integer.max((int) (pointFC.y * point.y), 0);
            rect = new Rect(iMax, iMax2, Integer.min(Integer.max((int) (pointFC2.x * point.x), iMax), point.x), Integer.min(Integer.max((int) (pointFC2.y * point.y), iMax2), point.y));
        }
        rect.toString();
        if (rect.width() == 0 || rect.height() == 0) {
            m2.s("MicroMsg.ImageScanCodeManager", "getScreenCropBitmap cropRect invalid, use sourceBitmap", null);
            return bitmap;
        }
        try {
            bitmapU = com.tencent.mm.sdk.platformtools.x.U(bitmap, rect, false);
        } catch (Throwable th7) {
            m2.n("MicroMsg.ImageScanCodeManager", th7, "getBitmapFromRect exception", new Object[0]);
            bitmapU = null;
        }
        if (bitmapU == null) {
            m2.s("MicroMsg.ImageScanCodeManager", "getScreenCropBitmap cropBitmap null, use sourceBitmap", null);
            return bitmap;
        }
        bitmapU.toString();
        zVar.f448172h = true;
        return bitmapU;
    }

    public final void e(z zVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (zVar.f448172h && zVar.f448174j && (bitmap = zVar.f448168d) != null) {
            kotlin.jvm.internal.o.d(bitmap);
            if (bitmap.isRecycled() || (bitmap2 = zVar.f448168d) == null) {
                return;
            }
            bitmap2.recycle();
        }
    }

    public final void f() {
        if (this.f448097b) {
            dead();
            dead();
            dead();
        }
        y.a(f448095m, new j0(this));
        Set<String> setKeySet = this.f448102g.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            CancelDealQBarStrEvent cancelDealQBarStrEvent = new CancelDealQBarStrEvent();
            Activity activity = this.f448096a;
            q1 q1Var = cancelDealQBarStrEvent.f51372g;
            q1Var.f213891b = activity;
            q1Var.f213890a = str;
            cancelDealQBarStrEvent.e();
        }
        this.f448103h.clear();
    }

    public final void g(View view, long j16, String str, String str2, Bitmap bitmap, boolean z16, int i16, boolean z17, u uVar) {
        if (this.f448097b) {
            if (str2 == null || str2.length() == 0) {
                return;
            }
            y.a(f448095m, new k0(this, view, j16, str, str2, bitmap, z16, i16, z17, uVar));
        }
    }
}
