package y92;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class d0 extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final aj0.c f432989h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f432990i;

    /* renamed from: m, reason: collision with root package name */
    public CheckBox f432991m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f432992n;

    /* renamed from: o, reason: collision with root package name */
    public View f432993o;

    /* renamed from: p, reason: collision with root package name */
    public int f432994p;

    /* renamed from: q, reason: collision with root package name */
    public s92.a f432995q;

    /* renamed from: r, reason: collision with root package name */
    public int f432996r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, aj0.c statusMonitor) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f432989h = statusMonitor;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.anr;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int k() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        View viewFindViewById = root.findViewById(R.id.eng);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f432990i = (TextView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.enc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f432991m = (CheckBox) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.enf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f432992n = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.ene);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f432993o = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new y(this));
        CheckBox checkBox = this.f432991m;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        checkBox.setOnCheckedChangeListener(new z(this));
        TextView textView = this.f432990i;
        if (textView != null) {
            textView.setOnClickListener(new a0(this));
        } else {
            kotlin.jvm.internal.o.o("okBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public boolean p() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        aj0.c.e(this.f432989h, aj0.b.F3, null, 2, null);
    }
}
