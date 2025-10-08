package z31;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import wd1.b2;
import wd1.g2;

/* loaded from: classes8.dex */
public final class u implements b2 {

    /* renamed from: d, reason: collision with root package name */
    public final g2 f441349d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f441350e;

    /* renamed from: f, reason: collision with root package name */
    public final int f441351f;

    /* renamed from: g, reason: collision with root package name */
    public final int f441352g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f441353h;

    /* renamed from: i, reason: collision with root package name */
    public final View f441354i;

    /* renamed from: m, reason: collision with root package name */
    public final View f441355m;

    /* renamed from: n, reason: collision with root package name */
    public final View f441356n;

    public u(g2 g2Var, String title, String content, Context context, int i16, int i17, di5.l handler) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f441349d = g2Var;
        this.f441350e = context;
        this.f441351f = i16;
        this.f441352g = i17;
        this.f441353h = handler;
        View viewInflate = View.inflate(context, R.layout.f44158fs, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f441356n = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.kuf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f441354i = viewFindViewById;
        viewFindViewById.setMinimumHeight(i16);
        View viewFindViewById2 = viewInflate.findViewById(R.id.kug);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f441355m = viewFindViewById2;
        viewFindViewById2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        viewFindViewById2.setMinimumHeight(i16);
        viewFindViewById2.setPadding(0, 0, 0, is4.a.f(context, R.dimen.f36677hf));
        viewFindViewById2.addOnLayoutChangeListener(new r(this));
        View viewFindViewById3 = viewInflate.findViewById(R.id.kuh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ((ImageView) viewFindViewById3).setOnClickListener(new s(this));
        View viewFindViewById4 = viewInflate.findViewById(R.id.kuj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ((TextView) viewFindViewById4).setText(title);
        View viewFindViewById5 = viewInflate.findViewById(R.id.kui);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        textView.setText(bd1.d.a(content, false, new t(this)));
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(is4.a.b(context, 28));
        } else {
            textView.setLineSpacing(is4.a.g(context) * 12.5f, 1.0f);
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setLinkTextColor(Color.parseColor("#FF576B95"));
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    @Override // wd1.b2
    public boolean c() {
        return true;
    }

    @Override // android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
    }

    @Override // wd1.b2
    public boolean f() {
        return true;
    }

    @Override // wd1.b2
    public View getContentView() {
        return this.f441356n;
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
    }

    @Override // wd1.b2
    public void onCancel() {
    }

    @Override // wd1.b2
    public void r(int i16) {
    }
}
