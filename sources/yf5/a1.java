package yf5;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.provider.Settings;
import android.view.Display;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.ScaleGestureDetector;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import com.tencent.xweb.VideoJsCallback;
import com.tencent.xweb.WebView;
import com.tencent.xweb.extension.video.ClickableFrameLayout;
import com.tencent.xweb.extension.video.VideoStatusLayout;
import com.tencent.xweb.n1;
import com.tencent.xwebsdk.R;
import gg5.w3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Timer;

/* loaded from: classes14.dex */
public class a1 implements a, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener {
    public ImageView A;
    public TextView B;
    public TextView C;
    public Drawable C1;
    public TextView D;
    public TextView E;
    public boolean E1;
    public TextView F;
    public boolean F1;
    public TextView G;
    public boolean G1;
    public TextView H;
    public boolean H1;
    public d I;
    public int I1;

    /* renamed from: J */
    public WebChromeClient.CustomViewCallback f436171J;
    public GestureDetector K;
    public ScaleGestureDetector L;
    public boolean M;
    public double N;
    public double P;
    public double Q;
    public boolean R;
    public int T;
    public int W;
    public int X;
    public boolean Y;
    public VideoJsCallback Z;

    /* renamed from: d */
    public Application f436172d;

    /* renamed from: e */
    public WeakReference f436173e;

    /* renamed from: f */
    public WebView f436174f;

    /* renamed from: g */
    public ViewGroup f436175g;

    /* renamed from: h */
    public z0 f436176h;

    /* renamed from: i */
    public FrameLayout f436177i;

    /* renamed from: l1 */
    public float f436178l1;

    /* renamed from: m */
    public View f436179m;

    /* renamed from: n */
    public ViewGroup f436180n;

    /* renamed from: o */
    public VideoStatusLayout f436181o;

    /* renamed from: p */
    public View f436182p;

    /* renamed from: p0 */
    public AudioManager f436183p0;

    /* renamed from: q */
    public ProgressBar f436185q;

    /* renamed from: q1 */
    public Window f436186q1;

    /* renamed from: r */
    public TextView f436187r;

    /* renamed from: r1 */
    public WindowManager.LayoutParams f436188r1;

    /* renamed from: s */
    public TextView f436189s;

    /* renamed from: s1 */
    public String f436190s1;

    /* renamed from: t */
    public ClickableFrameLayout f436191t;

    /* renamed from: u */
    public LinearLayout f436193u;

    /* renamed from: v */
    public LinearLayout f436195v;

    /* renamed from: v1 */
    public OrientationEventListener f436196v1;

    /* renamed from: w */
    public FrameLayout f436197w;

    /* renamed from: w1 */
    public boolean f436198w1;

    /* renamed from: x */
    public ImageView f436199x;

    /* renamed from: x0 */
    public int f436200x0;

    /* renamed from: x1 */
    public Timer f436201x1;

    /* renamed from: y */
    public ImageView f436202y;

    /* renamed from: y0 */
    public double f436203y0;

    /* renamed from: z */
    public ImageView f436205z;

    /* renamed from: z1 */
    public boolean f436206z1;
    public double S = 1.0d;
    public int U = -3;
    public int V = -3;

    /* renamed from: p1 */
    public float f436184p1 = 1.0f;

    /* renamed from: t1 */
    public boolean f436192t1 = false;

    /* renamed from: u1 */
    public boolean f436194u1 = false;

    /* renamed from: y1 */
    public int f436204y1 = 0;
    public final Application.ActivityLifecycleCallbacks A1 = new k0(this);
    public final y0 B1 = new m0(this);
    public x0 D1 = x0.None;

    public void A(double d16) {
        w3.f("XWebNativeInterface", "xwebToJS, videoPlaybackRate rate:" + d16);
        w(new b0(this));
        this.f436174f.evaluateJavascript(String.format("xwebVideoBridge.xwebToJS_Video_RateChange(%f);", Double.valueOf(d16)), new q(this));
    }

    @Override // com.tencent.xweb.o0
    public void a(double d16) {
        w3.f("XWebNativeInterface", "xwebToJS, videoSeek time:" + d16);
        this.f436174f.evaluateJavascript(String.format("xwebVideoBridge.xwebToJS_Video_Seek(%f);", Double.valueOf(d16)), new p(this));
    }

    @Override // yf5.a
    public void b(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        n1 n1Var;
        w3.f("XWebNativeInterface", "onShowCustomView");
        if (!this.f436198w1) {
            z0 z0Var = new z0(p());
            this.f436176h = z0Var;
            z0Var.setId(R.id.xweb_video_fullscreen_root);
            FrameLayout frameLayout = new FrameLayout(p());
            this.f436177i = frameLayout;
            frameLayout.setId(R.id.xweb_video_fullscreen_background);
            GestureDetector gestureDetector = new GestureDetector(p(), this);
            this.K = gestureDetector;
            gestureDetector.setOnDoubleTapListener(this);
            this.L = new ScaleGestureDetector(p(), this);
            this.K.setIsLongpressEnabled(false);
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(p()).inflate(R.layout.xweb_video_control, (ViewGroup) null);
            this.f436180n = viewGroup;
            viewGroup.setVisibility(8);
            this.f436195v = (LinearLayout) this.f436180n.findViewById(R.id.layoutTitleBar);
            ImageView imageView = (ImageView) this.f436180n.findViewById(R.id.imageBack);
            this.f436199x = imageView;
            imageView.setOnClickListener(new r(this));
            this.f436185q = (ProgressBar) this.f436180n.findViewById(R.id.progressLoading);
            this.f436181o = (VideoStatusLayout) this.f436180n.findViewById(R.id.layoutStatus);
            ClickableFrameLayout clickableFrameLayout = (ClickableFrameLayout) this.f436180n.findViewById(R.id.layoutBlank);
            this.f436191t = clickableFrameLayout;
            clickableFrameLayout.setGestureDetector(this.K);
            this.f436191t.setOnTouchListener(new c0(this));
            this.f436193u = (LinearLayout) this.f436180n.findViewById(R.id.layoutVideoControl);
            this.f436182p = this.f436180n.findViewById(R.id.layoutProgress);
            this.f436187r = (TextView) this.f436180n.findViewById(R.id.tv_current_time);
            this.f436189s = (TextView) this.f436180n.findViewById(R.id.tv_total_time);
            d dVar = new d(this.f436180n.findViewById(R.id.player_progress_root));
            this.I = dVar;
            dVar.f436223a = new o0(this);
            ImageView imageView2 = (ImageView) this.f436180n.findViewById(R.id.imageMute);
            this.f436202y = imageView2;
            if (this.f436192t1) {
                imageView2.setVisibility(0);
                this.f436202y.setOnClickListener(new r0(this));
            } else {
                imageView2.setVisibility(8);
            }
            TextView textView = (TextView) this.f436180n.findViewById(R.id.textViewRate);
            this.B = textView;
            if (this.f436194u1) {
                textView.setVisibility(0);
                this.B.setOnClickListener(new s0(this));
            } else {
                textView.setVisibility(8);
            }
            ImageView imageView3 = (ImageView) this.f436180n.findViewById(R.id.imageExit);
            this.f436205z = imageView3;
            imageView3.setOnClickListener(new t0(this));
            ImageView imageView4 = (ImageView) this.f436180n.findViewById(R.id.imagePlay);
            this.A = imageView4;
            imageView4.setOnClickListener(new u0(this));
            FrameLayout frameLayout2 = (FrameLayout) this.f436180n.findViewById(R.id.layoutRate);
            this.f436197w = frameLayout2;
            TextView textView2 = (TextView) frameLayout2.findViewById(R.id.textViewRate05);
            this.C = textView2;
            textView2.setOnClickListener(new v0(this));
            TextView textView3 = (TextView) this.f436197w.findViewById(R.id.textViewRate075);
            this.D = textView3;
            textView3.setOnClickListener(new w0(this));
            TextView textView4 = (TextView) this.f436197w.findViewById(R.id.textViewRate10);
            this.E = textView4;
            textView4.setOnClickListener(new h(this));
            TextView textView5 = (TextView) this.f436197w.findViewById(R.id.textViewRate15);
            this.F = textView5;
            textView5.setOnClickListener(new i(this));
            TextView textView6 = (TextView) this.f436197w.findViewById(R.id.textViewRate20);
            this.G = textView6;
            textView6.setOnClickListener(new j(this));
            TextView textView7 = (TextView) this.f436197w.findViewById(R.id.textViewRate30);
            this.H = textView7;
            textView7.setOnClickListener(new k(this));
            this.f436198w1 = true;
        }
        this.f436179m = view;
        this.f436171J = customViewCallback;
        if (view != null || this.f436174f.isXWalkKernel()) {
            if (this.f436174f.isXWalkKernel()) {
                n1 n1Var2 = gg5.t0.f247072c;
                if (n1Var2 != null) {
                    n1Var2.b(577L, 53L, 1L);
                }
            } else if (this.f436174f.isSysKernel() && (n1Var = gg5.t0.f247072c) != null) {
                n1Var.b(577L, 57L, 1L);
            }
            l();
        }
        o();
    }

    @Override // com.tencent.xweb.o0
    public void c() {
        w3.f("XWebNativeInterface", "xwebToJS, videoPause");
        this.f436174f.evaluateJavascript("xwebVideoBridge.xwebToJS_Video_NewPause();", new n(this));
    }

    @Override // com.tencent.xweb.o0
    public boolean d() {
        return true;
    }

    @Override // yf5.a
    public void e() {
        w3.f("XWebNativeInterface", "onHideCustomView");
        w3.f("XWebNativeInterface", "resumeFocus");
        if ((this.f436174f.getView() instanceof ViewGroup) && this.W != 0) {
            ((ViewGroup) this.f436174f.getView()).setDescendantFocusability(this.W);
            this.W = 0;
        }
        if ((this.f436174f.getWebViewUI() instanceof ViewGroup) && this.X != 0) {
            ((ViewGroup) this.f436174f.getView()).setDescendantFocusability(this.X);
            this.X = 0;
        }
        n();
        if (this.f436198w1) {
            this.f436198w1 = false;
            this.f436175g = null;
            this.f436176h = null;
            this.f436177i = null;
            GestureDetector gestureDetector = this.K;
            if (gestureDetector != null) {
                gestureDetector.setOnDoubleTapListener(null);
                this.K = null;
            }
            this.L = null;
            this.f436180n = null;
            this.I = null;
            this.f436182p = null;
            this.f436185q = null;
            this.f436187r = null;
            this.f436189s = null;
            this.f436181o = null;
            this.f436191t.setGestureDetector(null);
            this.f436191t.setOnTouchListener(null);
            this.f436191t = null;
            this.f436195v = null;
            this.f436193u = null;
            this.B = null;
            this.C = null;
            this.D = null;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.f436197w = null;
            this.f436205z.setOnClickListener(null);
            this.f436205z = null;
            this.A.setOnClickListener(null);
            this.A = null;
            this.f436199x.setOnClickListener(null);
            this.f436199x = null;
            this.f436202y.setOnClickListener(null);
            this.f436202y = null;
            w3.f("XWebNativeInterface", "uninitView");
        }
        this.f436179m = null;
        WebChromeClient.CustomViewCallback customViewCallback = this.f436171J;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.f436171J = null;
        }
    }

    @Override // yf5.a
    public boolean f(Object obj) {
        w3.f("XWebNativeInterface", "setVideoJsCallback:" + obj);
        this.Z = (VideoJsCallback) obj;
        return true;
    }

    @Override // yf5.a
    public void g(boolean z16, boolean z17) {
        if (this.f436174f == null || !z17 || this.f436190s1 == null) {
            return;
        }
        w3.f("XWebNativeInterface", "evaluteJavascript, isPageStart:" + z16);
        String str = this.f436190s1;
        if (z16) {
            str = "window.addEventListener('DOMContentLoaded', function() {" + str + "});this.xwebReturn = function (){return \"1\";};this.xwebReturn()";
        }
        this.f436174f.evaluateJavascript(str, new l(this));
    }

    @Override // com.tencent.xweb.o0
    public void h() {
        w3.f("XWebNativeInterface", "xwebToJS, videoPlay");
        this.f436174f.evaluateJavascript("xwebVideoBridge.xwebToJS_Video_NewPlay();", new m(this));
    }

    @Override // yf5.a
    public void i(boolean z16) {
        w3.f("XWebNativeInterface", "disableJsCallback:" + z16);
        this.Y = z16;
    }

    @Override // yf5.a
    public void j(Object obj) {
        try {
            new gg5.j0(obj, "addJavascriptInterface", Object.class, String.class).b(this, "xwebToNative");
        } catch (Exception e16) {
            w3.d("XWebNativeInterface", "registerJavascriptInterface, error", e16);
        }
    }

    public final Activity k(Context context) {
        Context baseContext;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
            return null;
        }
        return k(baseContext);
    }

    public void l() {
        SurfaceView surfaceViewR;
        w3.f("XWebNativeInterface", "attach start");
        if (this.G1) {
            w3.f("XWebNativeInterface", "attach, has entered fullscreen");
            return;
        }
        Activity activityZ = z();
        if (activityZ == null) {
            w3.f("XWebNativeInterface", "attach, activity is null");
            return;
        }
        this.f436173e = new WeakReference(activityZ);
        OrientationEventListener orientationEventListener = this.f436196v1;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.f436196v1 = null;
        }
        n0 n0Var = new n0(this, p().getApplicationContext(), 3);
        this.f436196v1 = n0Var;
        n0Var.enable();
        this.f436176h.setWindowFocusChangedListener(this.B1);
        Application application = activityZ.getApplication();
        this.f436172d = application;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.A1);
        }
        w3.f("XWebNativeInterface", "registerActivityLifecycleCallback activity:" + activityZ + ", mApplication:" + this.f436172d);
        v();
        x0 x0Var = this.D1;
        if (x0Var == x0.None) {
            this.D1 = x0.Attaching;
        } else if (x0Var == x0.Detaching) {
            this.D1 = x0.DetachingAttached;
            return;
        }
        this.G1 = true;
        ((FrameLayout) activityZ.getWindow().getDecorView()).addView(this.f436176h, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f436176h.setBackgroundColor(0);
        if (this.f436174f.isXWalkKernel()) {
            ViewGroup viewGroup = (ViewGroup) this.f436174f.getView().getParent();
            this.f436175g = viewGroup;
            viewGroup.removeView(this.f436174f.getView());
            this.f436176h.addView(this.f436174f.getView(), this.f436176h.getChildCount());
            this.f436177i.setBackgroundColor(0);
            w(new p0(this));
        } else {
            t(true);
            this.D1 = x0.Attached;
        }
        View view = this.f436179m;
        if (view != null) {
            this.f436177i.addView(view);
            this.f436177i.setBackgroundColor(0);
            z0 z0Var = this.f436176h;
            z0Var.addView(this.f436177i, z0Var.getChildCount(), new FrameLayout.LayoutParams(-1, -1, 17));
            if (this.f436174f.isSysKernel()) {
                View view2 = this.f436179m;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/xweb/extension/video/XWebNativeInterface", "attach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/xweb/extension/video/XWebNativeInterface", "attach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        this.f436176h.addView(this.f436180n, new FrameLayout.LayoutParams(-1, -1, 17));
        if (this.f436174f.isSysKernel() && (surfaceViewR = r(this.f436179m)) != null) {
            surfaceViewR.setZOrderMediaOverlay(true);
        }
        Drawable background = this.f436174f.getView().getBackground();
        this.C1 = background;
        if (background != null) {
            this.C1 = background.getConstantState().newDrawable().mutate();
        }
        this.f436174f.getView().setBackground(new ColorDrawable(-16777216));
        if (this.f436174f.isSysKernel()) {
            this.f436176h.postDelayed(new q0(this), 200L);
        }
        w3.f("XWebNativeInterface", "attach end");
    }

    public final boolean m(double d16) {
        return Double.isInfinite(d16) || d16 <= 0.0d;
    }

    public void n() {
        w3.f("XWebNativeInterface", "detach start");
        if (!this.G1) {
            w3.f("XWebNativeInterface", "detach, has exited fullscreen");
            return;
        }
        this.f436173e = null;
        this.f436183p0 = null;
        this.f436186q1 = null;
        this.f436188r1 = null;
        OrientationEventListener orientationEventListener = this.f436196v1;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.f436196v1 = null;
        }
        this.f436176h.setWindowFocusChangedListener(null);
        w3.f("XWebNativeInterface", "unRegisterActivityLifecycleCallback application:" + this.f436172d);
        Application application = this.f436172d;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.A1);
            this.f436172d = null;
        }
        x0 x0Var = this.D1;
        if (x0Var == x0.Attached) {
            this.D1 = x0.Detaching;
        } else if (x0Var == x0.Attaching) {
            this.D1 = x0.AttachingDetached;
            return;
        }
        if (this.C1 != null) {
            this.f436174f.getView().setBackground(this.C1);
            this.C1 = null;
        } else {
            this.f436174f.getView().setBackground(new ColorDrawable(0));
        }
        if (this.f436174f.isXWalkKernel()) {
            this.f436176h.removeView(this.f436174f.getView());
            this.f436175g.addView(this.f436174f.getView(), 0);
        }
        View view = this.f436179m;
        if (view != null) {
            ViewParent parent = view.getParent();
            FrameLayout frameLayout = this.f436177i;
            if (parent == frameLayout) {
                frameLayout.removeView(this.f436179m);
            }
        }
        ViewParent parent2 = this.f436177i.getParent();
        z0 z0Var = this.f436176h;
        if (parent2 == z0Var) {
            z0Var.removeView(this.f436177i);
        }
        ViewParent parent3 = this.f436180n.getParent();
        z0 z0Var2 = this.f436176h;
        if (parent3 == z0Var2) {
            z0Var2.removeView(this.f436180n);
        }
        this.f436180n.setVisibility(8);
        int i16 = this.U;
        if (i16 != -3) {
            x(i16);
            this.U = -3;
        }
        t(false);
        if (this.f436176h.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f436176h.getParent()).removeView(this.f436176h);
        }
        x0 x0Var2 = this.D1;
        x0 x0Var3 = x0.DetachingAttached;
        x0 x0Var4 = x0.None;
        if (x0Var2 == x0Var3) {
            this.D1 = x0Var4;
            l();
        } else {
            this.D1 = x0Var4;
        }
        this.G1 = false;
        this.M = false;
        w3.f("XWebNativeInterface", "detach end");
    }

    public final void o() {
        int descendantFocusability;
        int descendantFocusability2;
        if ((this.f436174f.getView() instanceof ViewGroup) && (descendantFocusability2 = ((ViewGroup) this.f436174f.getView()).getDescendantFocusability()) != 131072) {
            this.W = descendantFocusability2;
            ((ViewGroup) this.f436174f.getView()).setDescendantFocusability(131072);
        }
        if ((this.f436174f.getWebViewUI() instanceof ViewGroup) && (descendantFocusability = ((ViewGroup) this.f436174f.getWebViewUI()).getDescendantFocusability()) != 131072) {
            this.X = descendantFocusability;
            ((ViewGroup) this.f436174f.getWebViewUI()).setDescendantFocusability(131072);
        }
        w3.f("XWebNativeInterface", "fixFocus, requestFocus return:" + this.f436174f.getView().requestFocus());
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        w3.f("XWebNativeInterface", "xwebToJS, videoChangeStatus");
        this.f436174f.evaluateJavascript("xwebVideoBridge.xwebToJS_Video_Play();", new o(this));
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f436204y1 = 0;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x011e A[PHI: r5
  0x011e: PHI (r5v17 double) = (r5v13 double), (r5v14 double) binds: [B:124:0x011c, B:127:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onScroll(android.view.MotionEvent r16, android.view.MotionEvent r17, float r18, float r19) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf5.a1.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f436197w;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            w(new b0(this));
            return true;
        }
        Timer timer = this.f436201x1;
        if (timer != null) {
            timer.cancel();
            this.f436201x1.purge();
            this.f436201x1 = null;
        }
        if (gg5.b.a(p()).b()) {
            w(new w(this));
        } else {
            if (this.f436195v.getVisibility() == 0) {
                w(new x(this));
            } else {
                w(new w(this));
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }

    @JavascriptInterface
    public void onSpecialVideoEnterFullscreen(int i16) {
        w3.f("XWebNativeInterface", "onSpecialVideoEnterFullscreen:" + i16);
        boolean zIsXWalkKernel = this.f436174f.isXWalkKernel();
        n1 n1Var = gg5.t0.f247072c;
        if (n1Var != null) {
            int i17 = i16 == 0 ? zIsXWalkKernel ? 163 : com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX : i16 == 1 ? zIsXWalkKernel ? 164 : 160 : i16 == 2 ? zIsXWalkKernel ? 165 : 161 : i16 == 3 ? zIsXWalkKernel ? 166 : 162 : 0;
            if (i17 > 0) {
                n1Var.b(577L, i17, 1L);
            }
        }
    }

    @JavascriptInterface
    public void onSpecialVideoHook(int i16) {
        w3.f("XWebNativeInterface", "onSpecialVideoHook:" + i16);
        boolean zIsXWalkKernel = this.f436174f.isXWalkKernel();
        n1 n1Var = gg5.t0.f247072c;
        if (n1Var != null) {
            int i17 = i16 == 0 ? zIsXWalkKernel ? 155 : 151 : i16 == 1 ? zIsXWalkKernel ? 156 : 152 : i16 == 2 ? zIsXWalkKernel ? 157 : ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS : i16 == 3 ? zIsXWalkKernel ? 158 : 154 : 0;
            if (i17 > 0) {
                n1Var.b(577L, i17, 1L);
            }
        }
    }

    @JavascriptInterface
    public boolean onVideoEmptied() {
        w3.f("XWebNativeInterface", "onVideoEmptied");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback == null) {
            return false;
        }
        videoJsCallback.onVideoEmptied();
        return true;
    }

    @JavascriptInterface
    public void onVideoEnded() {
        w3.f("XWebNativeInterface", "onVideoEnded");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoEnded();
        }
    }

    @JavascriptInterface
    public void onVideoEnterFullscreen(boolean z16, long j16, double d16, double d17, boolean z17, boolean z18, double d18, double d19, double[] dArr) {
        double d26;
        n1 n1Var;
        n1 n1Var2;
        w3.f("XWebNativeInterface", "onVideoEnterFullscreen, isVideoTag:" + z16 + ",width:" + d16 + ",height:" + d17 + ",pause:" + z17 + ",seeking:" + z18 + ",currentTime:" + d18 + ",duration:" + d19 + ", accessibility:" + gg5.b.a(p()).b());
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            d26 = d19;
            videoJsCallback.onVideoEnterFullscreen(z16, j16, d16, d17, z17, z18, d18, d19, dArr);
        } else {
            d26 = d19;
        }
        if (this.f436174f.isXWalkKernel()) {
            n1 n1Var3 = gg5.t0.f247072c;
            if (n1Var3 != null) {
                n1Var3.b(577L, 54L, 1L);
            }
        } else if (this.f436174f.isSysKernel() && (n1Var = gg5.t0.f247072c) != null) {
            n1Var.b(577L, 58L, 1L);
        }
        if (z16) {
            if (this.f436174f.isXWalkKernel()) {
                n1 n1Var4 = gg5.t0.f247072c;
                if (n1Var4 != null) {
                    n1Var4.b(577L, 55L, 1L);
                }
            } else if (this.f436174f.isSysKernel() && (n1Var2 = gg5.t0.f247072c) != null) {
                n1Var2.b(577L, 59L, 1L);
            }
            this.M = true;
        } else {
            this.M = false;
        }
        this.N = d26;
        this.P = d16;
        this.Q = d17;
        if (z18) {
            onVideoSeeking();
        } else {
            onVideoSeeked();
        }
        w(new h0(this, d16, d17, z16));
        onVideoTimeUpdate(d18, d19, dArr);
        w(new d0(this, z17));
    }

    @JavascriptInterface
    public void onVideoError(int i16, String str) {
        w3.f("XWebNativeInterface", "onVideoError");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoError(i16, str);
        }
    }

    @JavascriptInterface
    public void onVideoExitFullscreen() {
        w3.f("XWebNativeInterface", "onVideoExitFullscreen");
        this.M = false;
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoExitFullscreen();
        }
        w(new i0(this));
    }

    @JavascriptInterface
    public void onVideoPause() {
        w3.f("XWebNativeInterface", "onVideoPause");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoPause();
        }
        w(new d0(this, true));
    }

    @JavascriptInterface
    public void onVideoPlay() {
        w3.f("XWebNativeInterface", "onVideoPlay");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoPlay();
        }
        w(new d0(this, false));
    }

    @JavascriptInterface
    public void onVideoPlaying() {
        w3.f("XWebNativeInterface", "onVideoPlaying");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoPlaying();
        }
        w(new z(this));
    }

    @JavascriptInterface
    public void onVideoRateChange(double d16) {
        w3.f("XWebNativeInterface", "onVideoRateChange, rate:" + d16);
        this.S = d16;
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoRateChange(d16);
        }
    }

    @JavascriptInterface
    public void onVideoSeeked() {
        w3.f("XWebNativeInterface", "onVideoSeeked");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoSeeked();
        }
        w(new z(this));
    }

    @JavascriptInterface
    public void onVideoSeeking() {
        w3.f("XWebNativeInterface", "onVideoSeeking");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoSeeking();
        }
        w(new y(this));
    }

    @JavascriptInterface
    public void onVideoSizeUpdate(double d16, double d17) {
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoSizeUpdate(d16, d17);
        }
        if (this.Q == d17 && this.P == d16) {
            return;
        }
        w3.f("XWebNativeInterface", "onVideoSizeUpdate width:" + d16 + ", height:" + d17);
        this.P = d16;
        this.Q = d17;
        w(new j0(this, d16, d17));
    }

    @JavascriptInterface
    public void onVideoTimeUpdate(double d16, double d17, double[] dArr) {
        this.N = d17;
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoTimeUpdate(d16, d17, dArr);
        }
        w(new f0(this, true, d16));
        w(new g0(this, d17, dArr));
    }

    @JavascriptInterface
    public void onVideoVolumeChange(boolean z16) {
        w3.f("XWebNativeInterface", "onVideoVolumeChange, muted:" + z16);
        this.R = z16;
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoVolumeChange(z16);
        }
        w(new e0(this, this.R));
    }

    @JavascriptInterface
    public void onVideoWaiting() {
        w3.f("XWebNativeInterface", "onVideoWaiting");
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback != null) {
            videoJsCallback.onVideoWaiting();
        }
        w(new y(this));
    }

    public final Context p() {
        return this.f436174f.getContext();
    }

    public final String q(double d16, double d17) {
        String str = String.format(Locale.getDefault(), "%02d", Integer.valueOf((int) (d16 / 3600.0d)));
        int i16 = (int) (d16 % 3600.0d);
        String str2 = String.format(Locale.getDefault(), "%02d", Integer.valueOf(i16 / 60));
        String str3 = String.format(Locale.getDefault(), "%02d", Integer.valueOf(i16 % 60));
        return d17 > 3600.0d ? String.format(Locale.getDefault(), "%s:%s:%s", str, str2, str3) : String.format(Locale.getDefault(), "%s:%s", str2, str3);
    }

    public final SurfaceView r(View view) {
        if (view instanceof SurfaceView) {
            return (SurfaceView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
            SurfaceView surfaceViewR = r(viewGroup.getChildAt(i16));
            if (surfaceViewR != null) {
                return surfaceViewR;
            }
        }
        return null;
    }

    public final TextureView s(View view) {
        if (view instanceof TextureView) {
            return (TextureView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
            TextureView textureViewS = s(viewGroup.getChildAt(i16));
            if (textureViewS != null) {
                return textureViewS;
            }
        }
        return null;
    }

    public void t(boolean z16) {
        Activity activityZ = z();
        if (activityZ == null) {
            w3.f("XWebNativeInterface", "onActivityFullscreen, activity is null");
            return;
        }
        if (!z16) {
            if (this.F1) {
                activityZ.getWindow().addFlags(2048);
            }
            if (!this.E1) {
                activityZ.getWindow().clearFlags(1024);
            }
            if (this.H1) {
                return;
            }
            this.f436176h.setSystemUiVisibility(this.I1);
            return;
        }
        if ((activityZ.getWindow().getAttributes().flags & 2048) != 0) {
            this.F1 = true;
            activityZ.getWindow().clearFlags(2048);
        } else {
            this.F1 = false;
        }
        if ((activityZ.getWindow().getAttributes().flags & 1024) != 0) {
            this.E1 = true;
        } else {
            this.E1 = false;
            activityZ.getWindow().addFlags(1024);
        }
        if ((this.f436176h.getSystemUiVisibility() & 4096) != 0 && (this.f436176h.getSystemUiVisibility() & 4) != 0 && (this.f436176h.getSystemUiVisibility() & 2) != 0) {
            this.H1 = true;
            return;
        }
        this.H1 = false;
        this.I1 = this.f436176h.getSystemUiVisibility();
        z0 z0Var = this.f436176h;
        z0Var.setSystemUiVisibility(z0Var.getSystemUiVisibility() | 4096 | 4 | 2);
    }

    public void u(int i16, int i17) {
        int i18;
        int iMax;
        int iMin;
        Activity activityZ = z();
        if (activityZ == null) {
            w3.f("XWebNativeInterface", "onVideoSizeChanged, activity is null");
            return;
        }
        if (i16 == 0 || i17 == 0) {
            w3.f("XWebNativeInterface", "onVideoSizeChanged width == 0 || height == 0 return");
            return;
        }
        if (this.U == -3) {
            this.U = activityZ.getRequestedOrientation();
        }
        if (i16 <= i17) {
            i18 = 1;
            x(1);
        } else {
            x(0);
            i18 = 0;
        }
        this.V = i18;
        w3.f("XWebNativeInterface", "onVideoSizeChanged, currentOrientation:" + i18);
        View view = this.f436179m;
        if (view != null) {
            Display defaultDisplay = ((WindowManager) p().getSystemService("window")).getDefaultDisplay();
            Point point = new Point(0, 0);
            defaultDisplay.getSize(point);
            if (i18 == 0) {
                iMin = Math.max(point.x, point.y);
                iMax = Math.min(point.x, point.y);
            } else {
                iMax = Math.max(point.x, point.y);
                iMin = Math.min(point.x, point.y);
            }
            double d16 = (i16 * 1.0d) / i17;
            double d17 = iMin;
            double d18 = iMax;
            if (d16 >= (d17 * 1.0d) / d18) {
                iMax = (int) (d17 * (1.0d / d16));
            } else {
                iMin = (int) (d18 * d16);
            }
            view.setLayoutParams(new FrameLayout.LayoutParams(iMin, iMax, 17));
        }
    }

    public void v() {
        Activity activityZ;
        if (this.f436183p0 == null) {
            this.f436183p0 = (AudioManager) p().getSystemService("audio");
        }
        this.f436200x0 = this.f436183p0.getStreamMaxVolume(3);
        this.f436203y0 = this.f436183p0.getStreamVolume(3);
        if (this.f436186q1 == null && (activityZ = z()) != null) {
            this.f436186q1 = activityZ.getWindow();
        }
        Window window = this.f436186q1;
        if (window != null && this.f436188r1 == null) {
            this.f436188r1 = window.getAttributes();
        }
        WindowManager.LayoutParams layoutParams = this.f436188r1;
        if (layoutParams != null) {
            float f16 = layoutParams.screenBrightness;
            this.f436184p1 = f16;
            if (f16 == -1.0f) {
                try {
                    this.f436184p1 = (float) (Settings.System.getInt(p().getContentResolver(), "screen_brightness") / 256.0d);
                } catch (Settings.SettingNotFoundException e16) {
                    w3.d("XWebNativeInterface", "get brightness error", e16);
                }
            }
        }
    }

    public void w(Runnable runnable) {
        if (this.Y) {
            return;
        }
        u uVar = new u(this, runnable);
        Activity activityZ = z();
        if (activityZ != null) {
            activityZ.runOnUiThread(uVar);
        } else {
            this.f436174f.getView().post(uVar);
        }
    }

    public final void x(int i16) {
        Activity activityZ = z();
        if (activityZ == null) {
            w3.f("XWebNativeInterface", "setRequestedOrientation activity = null");
            return;
        }
        VideoJsCallback videoJsCallback = this.Z;
        if (videoJsCallback == null || !videoJsCallback.onSetRequestedOrientation(i16)) {
            activityZ.setRequestedOrientation(i16);
        } else {
            w3.f("XWebNativeInterface", "setRequestedOrientation by wechat client");
        }
    }

    public void y() {
        Timer timer = this.f436201x1;
        if (timer != null) {
            timer.cancel();
            this.f436201x1.purge();
            this.f436201x1 = null;
        }
        if (gg5.b.a(p()).b()) {
            return;
        }
        Timer timer2 = new Timer();
        this.f436201x1 = timer2;
        timer2.schedule(new v(this), 7000L);
    }

    public final Activity z() {
        Activity activityK = k(this.f436174f.getContext());
        if (activityK == null) {
            w3.c("XWebNativeInterface", "tryGetActivity but no Activity");
        }
        return activityK;
    }
}
