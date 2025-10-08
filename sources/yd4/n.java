package yd4;

import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.video.ObservableTextureView;
import com.tencent.mm.plugin.voip.model.a2;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.plugin.voip.video.OpenGlView;
import com.tencent.mm.plugin.voip.widget.VoipBigIconButton;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import rd5.t0;

/* loaded from: classes13.dex */
public class n implements View.OnClickListener, pd4.d, TextureView.SurfaceTextureListener, a2 {
    public static int S;
    public static int T;
    public static final int[] U = {-1, R.string.kb9, R.string.kbd, R.string.kbc};
    public String F;
    public String G;
    public final VoipBigIconButton H;
    public final d4 K;
    public e4 L;
    public final k M;
    public m N;
    public l P;
    public String Q;
    public Drawable R;

    /* renamed from: d */
    public final VoipCSMainUI f434999d;

    /* renamed from: e */
    public final RelativeLayout f435000e;

    /* renamed from: f */
    public final ImageButton f435001f;

    /* renamed from: g */
    public final TextView f435002g;

    /* renamed from: h */
    public final TextView f435003h;

    /* renamed from: i */
    public final TextView f435004i;

    /* renamed from: m */
    public final TextView f435005m;

    /* renamed from: n */
    public final TextView f435006n;

    /* renamed from: o */
    public final TextView f435007o;

    /* renamed from: p */
    public final ImageView f435008p;

    /* renamed from: q */
    public final View f435009q;

    /* renamed from: r */
    public final OpenGlView f435010r;

    /* renamed from: s */
    public final OpenGlRender f435011s;

    /* renamed from: t */
    public final OpenGlView f435012t;

    /* renamed from: u */
    public final OpenGlRender f435013u;

    /* renamed from: w */
    public final q3 f435015w;

    /* renamed from: x */
    public final q3 f435016x;

    /* renamed from: y */
    public ce4.a f435017y;

    /* renamed from: z */
    public ObservableTextureView f435018z;

    /* renamed from: v */
    public boolean f435014v = false;
    public boolean A = false;
    public boolean B = false;
    public long C = -1;
    public boolean D = false;
    public final ce4.c E = new ce4.c();
    public final e4 I = new e4(Looper.getMainLooper(), (d4) new b(this), false);

    /* renamed from: J */
    public final e4 f434998J = new e4(Looper.getMainLooper(), (d4) new c(this), false);

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0287, code lost:
    
        if (r10 != null) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x029d, code lost:
    
        if (r10 == null) goto L180;
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0393  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public n(com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI r19) {
        /*
            Method dump skipped, instructions count: 964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yd4.n.<init>(com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI):void");
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void a() {
        this.f435007o.setVisibility(8);
    }

    public final int b(int i16) {
        return i16 == 1 ? R.string.kar : i16 == 0 ? R.string.kax : (i16 == -1 || i16 == 5) ? R.string.wu : (i16 == 403 || i16 == 404) ? R.string.kbe : i16 == 6 ? R.string.kb_ : i16 == 1001 ? R.string.kb7 : i16 == 10 ? R.string.kaw : com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n < 2 ? R.string.kaq : R.string.kax;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Point c(boolean r5) {
        /*
            r4 = this;
            com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI r0 = r4.f434999d
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            int r0 = r0.getHeight()
            int r0 = r0 / 5
            float r1 = (float) r0
            r5 = r5 ^ 1
            if (r5 == 0) goto L23
            zd4.c r5 = com.tencent.mm.plugin.voip_cs.model.g.da()     // Catch: java.lang.Exception -> L53
            com.tencent.mm.plugin.voip_cs.model.a r5 = r5.f444390a     // Catch: java.lang.Exception -> L53
            byte[] r5 = r5.field_capInfo     // Catch: java.lang.Exception -> L53
            goto L2b
        L23:
            zd4.c r5 = com.tencent.mm.plugin.voip_cs.model.g.da()     // Catch: java.lang.Exception -> L53
            com.tencent.mm.plugin.voip_cs.model.a r5 = r5.f444390a     // Catch: java.lang.Exception -> L53
            byte[] r5 = r5.f166850w     // Catch: java.lang.Exception -> L53
        L2b:
            if (r5 == 0) goto L6d
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.wrap(r5)     // Catch: java.lang.Exception -> L53
            int r2 = r5.getInt()     // Catch: java.lang.Exception -> L53
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r2 <= r3) goto L3f
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Exception -> L53
            r5.order(r2)     // Catch: java.lang.Exception -> L53
        L3f:
            r5.getShort()     // Catch: java.lang.Exception -> L53
            r5.getShort()     // Catch: java.lang.Exception -> L53
            int r5 = r5.getInt()     // Catch: java.lang.Exception -> L53
            float r5 = (float) r5
            r2 = 1120403456(0x42c80000, float:100.0)
            float r5 = r5 / r2
            r2 = 0
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 == 0) goto L6d
            goto L70
        L53:
            r5 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "update failed: "
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.voipcs.VoipCSViewManager"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r5, r2)
        L6d:
            r5 = 1061119713(0x3f3f66e1, float:0.74766356)
        L70:
            float r1 = r1 * r5
            int r5 = (int) r1
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>(r5, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yd4.n.c(boolean):android.graphics.Point");
    }

    public void e(int i16) {
        m2.j("MicroMsg.voipcs.VoipCSViewManager", "onRefreshed for action:" + i16, null);
        e4 e4Var = this.L;
        if (e4Var != null) {
            e4Var.d();
            this.L = null;
        }
        if (!this.I.e()) {
            this.I.d();
        }
        if (!this.f434998J.e()) {
            this.f434998J.d();
        }
        this.E.a();
        this.B = false;
        this.f435007o.setVisibility(0);
        this.f435007o.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        this.f435007o.setBackgroundResource(R.drawable.cgx);
        this.f435007o.setCompoundDrawables(null, null, null, null);
        this.f435007o.setCompoundDrawablePadding(0);
        this.f435007o.setText(b(i16));
        if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n == 2) {
            ((t0) t0.f344539d).g(new i(this));
        }
        this.f435015w.postDelayed(new j(this), 2000L);
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void f() {
    }

    public final void g(String str) {
        if (x8.K0(str)) {
            return;
        }
        this.P = new l(this);
        String str2 = this.f434999d.f167220n;
        if (str2 == null || str2.equals("")) {
            this.Q = str;
        } else {
            this.Q = this.f434999d.f167220n;
        }
        ((t0) t0.f344539d).g(this.P);
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void h(boolean z16) {
        TextView textView = this.f435007o;
        textView.setVisibility(0);
        textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        textView.setBackgroundResource(R.drawable.cgx);
        textView.setCompoundDrawables(null, null, null, null);
        textView.setCompoundDrawablePadding(0);
        textView.setText(b(1001));
    }

    public final void i(String str) {
        String str2;
        if (this.f434999d.f167226t) {
            str2 = str + a3.f181960a.getString(R.string.kam);
        } else {
            str2 = str + a3.f181960a.getString(R.string.kan);
        }
        this.f435006n.setText(str2);
    }

    public final void j(int i16) {
        String str = this.f434999d.f167221o;
        VoipBigIconButton voipBigIconButton = this.H;
        if (str == null || !str.equals("1")) {
            voipBigIconButton.setVisibility(8);
        } else {
            voipBigIconButton.setVisibility(i16);
        }
    }

    public final void k(boolean z16) {
        if (Build.MANUFACTURER.equalsIgnoreCase("sony")) {
            m2.j("MicroMsg.voipcs.VoipCSViewManager", "sony is not compatible,so we return.", null);
            return;
        }
        VoipCSMainUI voipCSMainUI = this.f434999d;
        if (z16) {
            voipCSMainUI.getWindow().clearFlags(1024);
        } else {
            voipCSMainUI.getWindow().setFlags(1024, 1024);
        }
    }

    public void l() {
        m2.j("MicroMsg.voipcs.VoipCSViewManager", "stop capture render", null);
        ObservableTextureView observableTextureView = this.f435018z;
        if (observableTextureView != null) {
            this.f435000e.removeView(observableTextureView);
            this.f435018z = null;
        }
        ce4.a aVar = this.f435017y;
        if (aVar != null) {
            aVar.i();
            this.f435017y.getClass();
            this.f435017y = null;
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void o() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip_cs/model/device/VoipCSViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.p7q) {
            if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n < 2) {
                com.tencent.mm.plugin.voip_cs.model.g.aa().f167168a = 2;
            } else {
                com.tencent.mm.plugin.voip_cs.model.g.aa().f167168a = 4;
            }
            com.tencent.mm.plugin.voip_cs.model.i iVarAa = com.tencent.mm.plugin.voip_cs.model.g.aa();
            iVarAa.f167172c = 1;
            iVarAa.E = 1;
            iVarAa.f167174d = (int) (System.currentTimeMillis() / 1000);
            com.tencent.mm.plugin.voip_cs.model.i iVarAa2 = com.tencent.mm.plugin.voip_cs.model.g.aa();
            if (iVarAa2.B == 0) {
                iVarAa2.f167193v = 3;
                if (iVarAa2.F == 0 && iVarAa2.W != 0) {
                    iVarAa2.F = ((int) (System.currentTimeMillis() / 1000)) - iVarAa2.W;
                }
            }
            com.tencent.mm.plugin.voip_cs.model.i iVarAa3 = com.tencent.mm.plugin.voip_cs.model.g.aa();
            if (iVarAa3.Z == 0 && iVarAa3.Y != 0) {
                iVarAa3.Z = (int) (System.currentTimeMillis() / 1000);
                iVarAa3.K = r0 - iVarAa3.Y;
            }
            e(0);
        } else {
            ImageButton imageButton = this.f435001f;
            int i16 = imageButton.getVisibility() == 0 ? 8 : 0;
            imageButton.setVisibility(i16);
            this.f435002g.setVisibility(i16);
            this.f435003h.setVisibility(i16);
            j(i16);
            k(i16 == 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/voip_cs/model/device/VoipCSViewManager", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // pd4.d
    public void r() {
        m2.e("MicroMsg.voipcs.VoipCSViewManager", "init camera fail\uff01", null);
    }

    @Override // pd4.d
    public void w(byte[] bArr, long j16, int i16, int i17, int i18, int i19, double d16) {
        int i26;
        int i27;
        if (this.A) {
            return;
        }
        k kVar = this.M;
        if (kVar.f434993a == null) {
            kVar.f434993a = new int[i16 * i17];
        }
        ce4.a aVar = this.f435017y;
        if (aVar.f335673d) {
            int i28 = OpenGlRender.B;
            i26 = 16;
        } else {
            i26 = 0;
        }
        int i29 = i26;
        if (aVar.f335674e) {
            int i36 = OpenGlRender.B;
            i27 = 12;
        } else {
            int i37 = OpenGlRender.B;
            i27 = 4;
        }
        if (this.D) {
            com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.videoEncodeToSend(bArr, bArr.length, i16, i17, i18 + i19);
            com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.E1++;
        }
        com.tencent.mm.plugin.voip_cs.model.g.da().f444390a.videoEncodeToLocal(bArr, (int) j16, i16, i17, i18 + i19, 0, 75, kVar.f434993a);
        int i38 = OpenGlRender.B;
        if (i38 == 1) {
            if (this.f435014v) {
                this.f435013u.d(kVar.f434993a, i16, i17, i29 + 1 + i27, false);
                return;
            } else {
                this.f435011s.d(kVar.f434993a, i16, i17, i29 + 1 + i27, false);
                return;
            }
        }
        if (i38 == 2) {
            if (this.f435014v) {
                this.f435013u.c(bArr, i16, i17, i29 + 3 + i27, false, 3);
            } else {
                this.f435011s.c(bArr, i16, i17, i29 + 3 + i27, false, 3);
            }
        }
    }
}
