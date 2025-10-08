package yx0;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.i0;
import com.tencent.mm.R;
import com.tencent.mm.openim.ui.dialog.OpenIMKefuConfirmDialogView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class j extends i0 implements zx0.b {

    /* renamed from: f, reason: collision with root package name */
    public final Context f440198f;

    /* renamed from: g, reason: collision with root package name */
    public final i15.a f440199g;

    /* renamed from: h, reason: collision with root package name */
    public OpenIMKefuConfirmDialogView f440200h;

    /* renamed from: i, reason: collision with root package name */
    public mx0.i0 f440201i;

    /* renamed from: m, reason: collision with root package name */
    public xx0.r f440202m;

    /* renamed from: n, reason: collision with root package name */
    public final h f440203n;

    /* renamed from: o, reason: collision with root package name */
    public int f440204o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f440205p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f440206q;

    public j(Context context, i15.a aVar) {
        super(context, R.style.n_);
        this.f440198f = context;
        this.f440199g = aVar;
        this.f440203n = new h(this);
        this.f440205p = oh5.h.a(new g(this));
        this.f440206q = oh5.h.a(new f(this));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView;
        if (!isShowing() || (openIMKefuConfirmDialogView = this.f440200h) == null) {
            return;
        }
        openIMKefuConfirmDialogView.b(5);
    }

    @Override // zx0.b
    public void dismissDialog(int i16) {
        try {
            if (isShowing()) {
                super.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View decorView;
        Resources resources;
        DisplayMetrics displayMetrics;
        super.onCreate(bundle);
        m2.j("MicroMsg.OpenIMKefuConfirmDialog", "OpenIMKefuConfirmDialog onCreate", null);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(67108864);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.5f);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setWindowAnimations(R.style.f49605dq);
        }
        Window window5 = getWindow();
        if (window5 != null && (decorView = window5.getDecorView()) != null) {
            Context context = decorView.getContext();
            decorView.setMinimumWidth((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? is4.a.B(decorView.getContext()) : displayMetrics.widthPixels);
            decorView.setPadding(0, 0, 0, 0);
        }
        Window window6 = getWindow();
        if (window6 != null && (attributes = window6.getAttributes()) != null) {
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
        }
        Context context2 = this.f440198f;
        if (context2 == null) {
            context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
        }
        OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView = new OpenIMKefuConfirmDialogView(context2, null);
        this.f440200h = openIMKefuConfirmDialogView;
        openIMKefuConfirmDialogView.f68129i = this;
        openIMKefuConfirmDialogView.setConfirmData(this.f440201i);
        OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView2 = this.f440200h;
        if (openIMKefuConfirmDialogView2 != null) {
            openIMKefuConfirmDialogView2.setOnConfirmDialogOpListener(this.f440202m);
        }
        OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView3 = this.f440200h;
        if (openIMKefuConfirmDialogView3 != null) {
            openIMKefuConfirmDialogView3.setBackgroundListener(this.f440203n);
        }
        OpenIMKefuConfirmDialogView openIMKefuConfirmDialogView4 = this.f440200h;
        kotlin.jvm.internal.o.d(openIMKefuConfirmDialogView4);
        setContentView(openIMKefuConfirmDialogView4, new ViewGroup.LayoutParams(-1, -1));
        setOnShowListener(new i(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022 A[Catch: Exception -> 0x0026, TRY_LEAVE, TryCatch #0 {Exception -> 0x0026, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x001b, B:8:0x0022), top: B:14:0x0002 }] */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void show() {
        /*
            r4 = this;
            java.lang.String r0 = "MicroMsg.OpenIMKefuConfirmDialog"
            android.content.Context r1 = r4.getContext()     // Catch: java.lang.Exception -> L26
            boolean r1 = r1 instanceof android.app.Activity     // Catch: java.lang.Exception -> L26
            if (r1 == 0) goto L22
            android.content.Context r1 = r4.getContext()     // Catch: java.lang.Exception -> L26
            java.lang.String r2 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.o.e(r1, r2)     // Catch: java.lang.Exception -> L26
            android.app.Activity r1 = (android.app.Activity) r1     // Catch: java.lang.Exception -> L26
            boolean r1 = r1.isFinishing()     // Catch: java.lang.Exception -> L26
            if (r1 == 0) goto L22
            java.lang.String r1 = "realShowDialog ui is finishing and ignore"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)     // Catch: java.lang.Exception -> L26
            goto L2f
        L22:
            super.show()     // Catch: java.lang.Exception -> L26
            goto L2f
        L26:
            r1 = move-exception
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "realShowDialog exception"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r3, r2)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yx0.j.show():void");
    }
}
