package z31;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.platform.window.activity.r0;
import com.tencent.mm.plugin.appbrand.ui.MaxHeightRecyclerView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import lb1.l0;
import wd1.b2;
import wd1.g2;
import wd1.i2;
import zc1.k0;

/* loaded from: classes6.dex */
public final class p extends Dialog implements b2 {
    public di5.a A;
    public di5.a B;
    public di5.a C;
    public di5.l D;
    public di5.a E;
    public di5.a F;
    public di5.a G;
    public di5.a H;

    /* renamed from: d, reason: collision with root package name */
    public final View f441325d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f441326e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f441327f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f441328g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f441329h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f441330i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f441331m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f441332n;

    /* renamed from: o, reason: collision with root package name */
    public final ViewGroup f441333o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f441334p;

    /* renamed from: q, reason: collision with root package name */
    public final MaxHeightRecyclerView f441335q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f441336r;

    /* renamed from: s, reason: collision with root package name */
    public final ViewGroup f441337s;

    /* renamed from: t, reason: collision with root package name */
    public final CheckBox f441338t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f441339u;

    /* renamed from: v, reason: collision with root package name */
    public final View f441340v;

    /* renamed from: w, reason: collision with root package name */
    public final Button f441341w;

    /* renamed from: x, reason: collision with root package name */
    public l0 f441342x;

    /* renamed from: y, reason: collision with root package name */
    public final r0 f441343y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f441344z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = View.inflate(context, R.layout.f44177gf, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f441325d = viewInflate;
        r0 r0Var = new r0();
        r0Var.y(context);
        this.f441343y = r0Var;
        this.f441344z = new ArrayList();
        View viewFindViewById = viewInflate.findViewById(R.id.lzs);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f441326e = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.lzw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f441327f = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.lzm);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f441328g = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.lzz);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.f441329h = imageView;
        imageView.setOnClickListener(new a(this));
        View viewFindViewById5 = viewInflate.findViewById(R.id.h7u);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f441330i = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.h7w);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f441331m = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.h7v);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f441332n = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.ku8);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f441333o = (ViewGroup) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.ku9);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f441334p = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.lzy);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) viewFindViewById10;
        this.f441335q = maxHeightRecyclerView;
        maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        maxHeightRecyclerView.setItemAnimator(null);
        View viewFindViewById11 = viewInflate.findViewById(R.id.lzr);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById11;
        this.f441336r = textView;
        textView.setOnClickListener(new b(this));
        View viewFindViewById12 = viewInflate.findViewById(R.id.lch);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f441337s = (ViewGroup) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.f41758h81);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        CheckBox checkBox = (CheckBox) viewFindViewById13;
        this.f441338t = checkBox;
        View viewFindViewById14 = viewInflate.findViewById(R.id.mvp);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f441339u = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R.id.b3v);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f441340v = viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.lzn);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        View viewFindViewById17 = viewInflate.findViewById(R.id.lzx);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        Button button = (Button) viewFindViewById17;
        this.f441341w = button;
        button.setOnClickListener(new c(this));
        checkBox.setOnCheckedChangeListener(new d(this));
        ((Button) viewFindViewById16).setOnClickListener(new e(this));
        this.A = f.f441315d;
        this.B = m.f441322d;
        this.C = h.f441317d;
        this.D = i.f441318d;
        this.E = l.f441321d;
        this.F = j.f441319d;
        this.G = g.f441316d;
        this.H = k.f441320d;
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    public final void b(int i16) {
        this.f441335q.setMaxHeight((int) (getContext().getResources().getDimensionPixelSize(R.dimen.f36933om) * ((i16 == 1 || i16 == 3) ? 1.5d : 2.5d)));
    }

    @Override // wd1.b2
    public boolean c() {
        return false;
    }

    public final void d(String str) {
        boolean zK0 = x8.K0(str);
        ViewGroup viewGroup = this.f441337s;
        ViewGroup viewGroup2 = this.f441330i;
        if (zK0) {
            viewGroup2.setVisibility(8);
            viewGroup.setVisibility(8);
        } else {
            viewGroup2.setVisibility(0);
            this.f441332n.setText(str);
            viewGroup.setVisibility(0);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        onCancel();
    }

    public final void e(ArrayList value) {
        kotlin.jvm.internal.o.g(value, "value");
        ArrayList arrayList = this.f441344z;
        arrayList.clear();
        arrayList.addAll(value);
        k0.b(new n(this));
    }

    @Override // wd1.b2
    public boolean f() {
        return true;
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f441325d;
    }

    @Override // wd1.b2
    public int getPosition() {
        return 2;
    }

    @Override // wd1.b2
    public void m() {
    }

    @Override // wd1.b2
    public void n(g2 g2Var) {
        Object systemService = getContext().getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            i2 i2Var = i2.f390674a;
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            i2Var.a(context, this.f441325d, this.f441340v, windowManager.getDefaultDisplay().getRotation(), this.f441343y, false);
            b(windowManager.getDefaultDisplay().getRotation());
        }
    }

    @Override // wd1.b2
    public void onCancel() {
        this.C.invoke();
    }

    @Override // wd1.b2
    public void r(int i16) {
        i2 i2Var = i2.f390674a;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        i2Var.a(context, this.f441325d, this.f441340v, i16, this.f441343y, false);
        b(i16);
    }
}
